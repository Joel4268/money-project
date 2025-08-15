pipeline {
    agent any
    tools {
        jdk 'jdk-21'   // Nom de votre JDK dans Jenkins
        maven 'Maven'  // Nom de votre Maven dans Jenkins
    }
    stages {
        stage('Build & Test') {
            steps {
                sh 'mvn clean test'
            }
            post {
                always {
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }
    }
}