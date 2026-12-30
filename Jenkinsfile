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
                bat 'mvn clean test'
            }
        }
    }

    post {
        always {
            bat 'mvn allure:report'
            archiveArtifacts(
                artifacts: 'target/allure-results/**,target/allure-report/**',
                allowEmptyArchive: true
            )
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
