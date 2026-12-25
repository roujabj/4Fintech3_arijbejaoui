
pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    options {
        timestamps()
    }

    stages {

        stage('Checkout Git') {
            steps {
                git branch: 'test-sonnarqube',
                    url: 'https://github.com/roujabj/4Fintech3_arijbejaoui.git'
            }
        }

        stage('Verifier les outils') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'docker --version'
            }
        }

        stage('Build Maven et Tests JUnit') {
            steps {
                dir('backend') {
                    sh '''
                        mvn -B clean verify \
                          -Dtest=EntrepriseServiceImplTest,EquipeServiceImplTest,ProjetDetailleServiceImplTest,ProjetServiceImplTest,EntrepriseControllerTest,EquipeControllerTest,ProjetControllerTest
                    '''
                }
            }
        }

        stage('Verifier couverture JaCoCo') {
            steps {
                dir('backend') {
                    sh '''
                        test -f target/site/jacoco/jacoco.xml || {
                            echo "ERREUR : rapport JaCoCo absent"
                            exit 1
                        }
                        echo "Rapport JaCoCo genere"
                    '''
                }
            }
        }

        stage('Analyse SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh '''
                            mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar \
                              -Dsonar.projectKey=appgestiondesprojets-backend \
                              -Dsonar.projectName=AppGestionDesProjets-Backend \
                              -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml
                        '''
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 10, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Verifier Docker') {
            steps {
                sh 'docker info'
            }
        }

        stage('Verifier JAR') {
            steps {
                sh 'ls -lh backend/target/*.jar'
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t roujabj/backend:ci-${BUILD_NUMBER} backend
                    docker build -t roujabj/frontend:ci-${BUILD_NUMBER} frontend
                '''
            }
        }


        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    sh '''
                        set +x
                        set -eu
                        export DOCKER_CONFIG="$(mktemp -d)"
                        trap 'docker logout >/dev/null 2>&1 || true; rm -rf "$DOCKER_CONFIG"' EXIT
                        printf '%s' "$DOCKER_TOKEN" | docker login -u "$DOCKER_USER" --password-stdin
                        docker push roujabj/backend:ci-${BUILD_NUMBER}
                        docker push roujabj/frontend:ci-${BUILD_NUMBER}
                    '''
                }
            }
        }


        stage('Kubernetes Deploy') {
            when {
                expression { return env.JOB_NAME == 'second-cd' }
            }
            steps {
                withCredentials([string(
                    credentialsId: 'kubernetes-token',
                    variable: 'K8S_TOKEN'
                )]) {
                    sh '''
                        set +x
                        set -eu
                        umask 077
                        KUBECONFIG="$(mktemp)"
                        export KUBECONFIG
                        trap 'rm -f "$KUBECONFIG"' EXIT

                        python3 create-kubeconfig.py

                        BACKEND_IMAGE="$(kubectl get deployment/backend -o jsonpath='{.spec.template.spec.containers[0].image}')"
                        FRONTEND_IMAGE="$(kubectl get deployment/frontend -o jsonpath='{.spec.template.spec.containers[0].image}')"

                        rollback() {
                            echo "Echec du deploiement : restauration des images precedentes"
                            kubectl set image deployment/backend "backend=$BACKEND_IMAGE" || true
                            kubectl set image deployment/frontend "frontend=$FRONTEND_IMAGE" || true
                        }
                        trap 'rc=$?; if [ "$rc" -ne 0 ]; then rollback; fi; rm -f "$KUBECONFIG"; exit "$rc"' EXIT

                        kubectl set image deployment/backend backend=roujabj/backend:ci-${BUILD_NUMBER}
                        kubectl rollout status deployment/backend --timeout=180s

                        kubectl set image deployment/frontend frontend=roujabj/frontend:ci-${BUILD_NUMBER}
                        kubectl rollout status deployment/frontend --timeout=180s
                    '''
                }
            }
        }

    }

    post {
        always {
            junit allowEmptyResults: false,
                  testResults: 'backend/target/surefire-reports/*.xml'

            archiveArtifacts artifacts: 'backend/target/site/jacoco/**',
                             allowEmptyArchive: true
        }

        success {
            echo 'BUILD SUCCESS - Tests JUnit et SonarQube termines'
        }

        failure {
            echo 'BUILD FAILURE - Consulter Console Output'
        }
    }
}

