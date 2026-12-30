
pipeline {
    agent {
        label 'windows-visible'
    }
    stages {

        stage('Welcome') {
            steps {
                echo 'Welcome to Jenkins Pipeline!'
            }
        }

        stage('Check Environment') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('HostelHub Automation') {
            steps {
                bat '''
                    cd /d "D:\\Development\\hostelhub_Automation"
                    mvn clean test
                '''
            }
        }
    }

    post {
        always {
            echo 'Pipeline execution completed.'
        }

        success {
            echo 'Automation execution successful!'
        }

        failure {
            echo 'Automation execution failed!'
        }
    }
}
