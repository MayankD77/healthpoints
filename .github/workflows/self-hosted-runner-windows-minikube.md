#
#    # -----------------------------------------
#    # JOB 2: DEPLOY TO MINIKUBE USING HELM
#    # -----------------------------------------
    deploy-job:

      name: Deploy to Minikube

      # Run only after build-and-push succeeds
      needs: build-and-push

      # Your Windows self-hosted runner
      runs-on: [ self-hosted, Windows, X64, minikube ]

      #pwsh means PowerShell 7.
      #This tells GitHub Actions to execute all run: commands in this job using PowerShell.
      defaults:
        run:
          shell: pwsh

      env:
        DOCKERHUB_USERNAME: ${{ secrets.DOCKERHUB_USERNAME }}

      steps:

        # STEP 1: Download repository files
        # Needed because the Helm chart is inside this repository
        - name: Checkout source code
          uses: actions/checkout@v4

        # STEP 2: Verify Minikube and Kubernetes connection
        - name: Verify Minikube connection
          run: |
            $ErrorActionPreference = "Stop"

            $context = kubectl config current-context

            Write-Host "Current Kubernetes context: $context"

            if ($context -ne "minikube") {
              throw "Wrong Kubernetes context. Expected minikube."
            }

            kubectl get nodes

        # STEP 3: Validate Helm chart
        - name: Validate Helm chart
          run: |
            helm lint ./helm/healthpoints

        # STEP 4: Deploy application using Helm
        #- First healthpoints = Helm release name.
        #- ./helm/healthpoints = Location of your Helm chart.
        #A Helm release is an installed instance of a Helm chart.
        - name: Deploy HealthPoints using Helm
          run: |
            $ErrorActionPreference = "Stop"

            $imageRepository = "$env:DOCKERHUB_USERNAME/healthpoints"

            helm upgrade --install healthpoints ./helm/healthpoints `
              --namespace eas-hp-01 `
              --create-namespace `
              --set "image.repository=$imageRepository" `
              --set-string "image.tag=$env:GITHUB_SHA" `
              --wait `
              --timeout 180s

        # STEP 5: Verify Kubernetes deployment
        - name: Verify deployment
          run: |
            kubectl rollout status deployment/healthpoints `
              --namespace eas-hp-01 `
              --timeout=180s

            Write-Host "Deployment status:"
            kubectl get deployments -n eas-hp-01 

            Write-Host "Pod status:"
            kubectl get pods -n eas-hp-01 

            Write-Host "Service status:"
            kubectl get services -n eas-hp-01 
