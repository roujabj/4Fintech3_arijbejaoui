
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
                expression { return false }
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

                        kubectl config set-cluster minikube                           --server=https://192.168.49.2:8443                           --certificate-authority=/etc/jenkins/kubernetes/ca.crt                           --embed-certs=true >/dev/null

                        python3 -c 'import os, pathlib, json; p=pathlib.Path(os.environ["KUBECONFIG"]); p.write_text(p.read_text() + chr(10) + "users:" + chr(10) + "- name: jenkins-deployer" + chr(10) + "  user:" + chr(10) + "    token: " + json.dumps(os.environ["K8S_TOKEN"]) + chr(10))'

                        kubectl config set-context jenkins-deploy                           --cluster=minikube                           --user=jenkins-deployer                           --namespace=devops >/dev/null

                        kubectl config use-context jenkins-deploy >/dev/null

                        kubectl set image deployment/backend                           backend=roujabj/backend:ci-${BUILD_NUMBER}
                        kubectl rollout status deployment/backend --timeout=180s

                        kubectl set image deployment/frontend                           frontend=roujabj/frontend:ci-${BUILD_NUMBER}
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

