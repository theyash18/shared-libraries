@Library('Shared') _
pipeline{
    agent {label "built-in"}
    
    stages{
        stage("Hello"){
            steps{
                script{
                    hello()
                }
            }
        }
        stage("Geting Code From GitHub"){
            steps{
                script{
                    git_login("https://github.com/theyash18/django-notes-app.git/","main")
                }
            }
        }
        stage("Build"){
            steps{
                script{
                    docker_build("notes-app","latest")
                }
            }
        }
        
stage('Push Docker Image') {
    steps {
        script{
            docker_push("notes-app","latest","theyashh18")
        }
        }
    }


        stage("Deploy"){
            steps{
                sh "docker compose up -d"
            }
        }
    }
    
}
