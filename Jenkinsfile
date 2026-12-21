
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java Files'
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
                echo 'Running App.java'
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
