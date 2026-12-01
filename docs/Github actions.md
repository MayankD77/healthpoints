jobs:
Contains all jobs in your workflow
job1/build/test:
Unique job ID (you choose the name)- name: Display name
- runs-on: Machine to execute the job
- steps: Tasks inside the job

job2:
Another independent job- name:
- runs-on:
- needs: Job dependency
- steps:


#In GitHub Actions, an Action Runner is simply the computer or virtual machine that executes the steps written in your GitHub Actions workflow (deploy-publish.yaml).