pipeline {
    agent any

    tools {
        jdk 'JDK17'      // configure under Manage Jenkins > Tools
        maven 'Maven3'   // configure under Manage Jenkins > Tools
    }

    parameters {
        choice(name: 'PLATFORM', choices: ['android', 'ios'], description: 'Target platform')
        string(name: 'TAGS', defaultValue: '@smoke', description: 'Cucumber tags to run')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '15'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Start Appium') {
            steps {
                // Assumes appium is installed on the agent; starts it in the background.
                sh 'appium --log target/appium.log &'
                sleep time: 10, unit: 'SECONDS'
            }
        }

        stage('Run Tests') {
            steps {
                sh "mvn clean test -Dplatform=${params.PLATFORM} -Dcucumber.filter.tags='${params.TAGS}'"
            }
        }
    }

    post {
        always {
            // Publish Allure report (requires the Allure Jenkins plugin)
            allure includeProperties: false, jdk: '', results: [[path: 'target/allure-results']]

            // Archive the Cucumber HTML + JSON
            archiveArtifacts artifacts: 'target/cucumber-report/**', allowEmptyArchive: true

            // Stop any Appium we started
            sh 'pkill -f appium || true'
        }
    }
}
