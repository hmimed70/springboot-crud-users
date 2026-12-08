
pipeline {
    agent any

    tools {
        jdk 'JDK17'
        maven 'maven-3.10.2'
    }

    environment {
        COMPOSE_PROJECT_NAME = 'springboot-crud-users'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'backend',
                    url: 'https://github.com/hmimed70/springboot-crud-users.git'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Verify Docker') {
            steps {
                sh 'docker --version'
                sh 'docker compose version'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker compose build springboot-app'
            }
        }

        stage('Deploy') {
            steps {
                sh 'docker compose up -d springboot-app'
            }
        }

        stage('Deployment Status') {
            steps {
                sh 'docker ps'
            }
        }
    }

    post {
        success {
            echo 'Spring Boot application deployed successfully!'
        }
        failure {
            echo 'Deployment failed. Check the Jenkins Console Output.'
        }
    }
}
