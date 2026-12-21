
pipeline {
    agent any

    stages {
        stage('Build') {
            steps {
                echo 'Compiling Java Files'
                bat 'dir /b'
                bat 'javac App.java Calculator.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Running Calculator Tests'
                bat 'java Calculator'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running App'
                bat 'java App'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline completed successfully'
        }
        failure {
            echo 'CI Pipeline failed'
        }
    }
}
