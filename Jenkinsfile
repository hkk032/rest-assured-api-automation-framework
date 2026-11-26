pipeline {
    agent any

    stages {
        stage('API automation tests') {
            steps {
                withCredentials([file(credentialsId: 'api-framework-config', variable: 'API_CONFIG_FILE')]) {
                    bat 'copy /Y "%API_CONFIG_FILE%" "src\\test\\resources\\config.properties" >NUL'
                    bat 'mvn -B -ntp clean test'
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/surefire-reports/**', allowEmptyArchive: true
            bat 'if exist "src\\test\\resources\\config.properties" del /Q "src\\test\\resources\\config.properties"'
        }
    }
}
