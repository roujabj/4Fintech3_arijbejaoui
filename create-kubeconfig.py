import os
import sys
import yaml

token = os.environ.get("K8S_TOKEN")
if not token:
    sys.exit("ERREUR : K8S_TOKEN absent")

config = {
    "apiVersion": "v1",
    "kind": "Config",
    "clusters": [{
        "name": "minikube",
        "cluster": {
            "server": "https://192.168.49.2:8443",
            "certificate-authority": "/etc/jenkins/kubernetes/ca.crt"
        }
    }],
    "users": [{
        "name": "jenkins-deployer",
        "user": {"token": token}
    }],
    "contexts": [{
        "name": "jenkins-deploy",
        "context": {
            "cluster": "minikube",
            "user": "jenkins-deployer",
            "namespace": "devops"
        }
    }],
    "current-context": "jenkins-deploy"
}

with open(os.environ["KUBECONFIG"], "w") as f:
    yaml.safe_dump(config, f)
