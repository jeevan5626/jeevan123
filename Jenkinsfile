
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
                echo 'Compiling Java Application'
                bat 'javac App.java Calculator.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Running Automated Tests'
                bat 'java Calculator'
            }
        }

        stage('Run Application') {
            steps {
                echo 'Running Java Application'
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
