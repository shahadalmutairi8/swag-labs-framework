pipeline {

    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
        skipDefaultCheckout(true)
        buildDiscarder(logRotator(numToKeepStr: '15'))
    }

    parameters {

        choice(
            name: 'SUITE',
            choices: [
                'testng.xml',
                'testng-smoke.xml',
                'testng-parallel.xml'
            ],
            description: 'Select the TestNG suite'
        )

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'edge'],
            description: 'Select the browser'
        )

        booleanParam(
            name: 'HEADLESS',
            defaultValue: true,
            description: 'Run browser in headless mode'
        )
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
                bat 'mvn clean test-compile'
            }
        }

        stage('Test') {
            steps {
                bat "mvn test -DsuiteXmlFile=${params.SUITE} -Dbrowser=${params.BROWSER} -Dheadless=${params.HEADLESS}"
            }
        }

        stage('Report') {
            steps {
                echo 'Allure results will be published in the post section.'
            }
        }
    }

    post {

        always {

            echo 'Publishing test results.'

            junit(
                testResults: 'target/surefire-reports/TEST-*.xml',
                allowEmptyResults: false
            )

            archiveArtifacts(
                artifacts: 'target/allure-results/**',
                allowEmptyArchive: true
            )

            allure([
                includeProperties: false,
                reportBuildPolicy: 'ALWAYS',
                results: [
                    [path: 'target/allure-results']
                ]
            ])
        }

        success {
            echo 'Pipeline completed successfully.'
        }

        unstable {
            echo 'Some automated tests failed. Check Allure report.'
        }

        failure {
            echo 'Pipeline failed. Check console output.'
        }

        cleanup {
            echo 'Pipeline execution finished.'
        }
    }
}
