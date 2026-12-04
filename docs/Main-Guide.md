- This project cotnains Kafka, Springboot Rest API, postgresql, docker, 
- Kubernetes and Helm charts.
- Add redis, api gw and load balancer in it next.

# Application flow context:

             Create Springboot App
                       |
                  Setup Kafka
                       |
               Create Docker file 
                       |
       Create yaml deployment file for ci/cd 
       which builds and deploys image to docker
       hub image registry and add helm deployment as well
       with steps below.
                       |
       Create helm chart deployment for k8s 
       container & pull image from docker hub
                       |
       Access the App/API from K8s ingress ip

## Github actions automate to push images to docker hub after build

Create Docker Hub access token
GitHub Actions needs permission to push images to Docker Hub.

Instead of storing your actual Docker Hub password, we'll use an access token.
1. Open Docker Hub.
2. Go to Account Settings.
3. Open Personal access tokens.
4. Generate a new token.
5. Give it a descriptive name: github-actions.
6. Select Read & Write permissions.
7. Generate and copy the token.
   Important
   Copy the token now and store it securely. Don't commit it to GitHub or put it inside your Dockerfile.
   Step 4. Configure GitHub Secrets
   Now we need to tell GitHub where to find your Docker Hub credentials securely.

Open your GitHub project repository.

Navigate to:

Settings → Secrets and variables → Actions → New repository secret

Create these two secrets:
Secret 1
Required

Name
DOCKERHUB_USERNAME


Value: Your Docker Hub username


Secret 2
Required

Name
DOCKERHUB_TOKEN


Value: The access token generated in Step 3


These credentials will be accessed by GitHub Actions without exposing them in your source code.

![img.png](img.png)