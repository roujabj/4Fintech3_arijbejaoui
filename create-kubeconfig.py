import os
import sys
import yaml

token_path = "/etc/jenkins/kubernetes/jenkins-deployer.token"
try:
    with open(token_path, encoding="utf-8") as token_file:
        token = token_file.read().strip()
except OSError as exc:
    sys.exit(f"ERREUR : lecture du token Kubernetes impossible : {exc}")

if not token:
    sys.exit("ERREUR : token Kubernetes vide")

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
