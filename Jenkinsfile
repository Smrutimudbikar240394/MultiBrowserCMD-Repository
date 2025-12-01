pipeline {
    agent any

    stages {

        stage('Fetching code from Git') {
            steps {
                git 'https://github.com/Smrutimudbikar240394/MultiBrowserCMD-Repository.git'
            }
        }

        stage('Execute Tests on Chrome') {
            steps {
                bat 'mvn clean test -Dmaven.test.failure.ignore=true -Dbrowser=chrome'
            }
            post {
                always {
                    emailext(
                        attachLog: true,
                        attachmentsPattern: 'target/surefire-reports/*.html',
                        body: '''Hi team,

Here is the execution report from the Chrome browser pipeline stage.
PFA for detailed reports.

$PROJECT_NAME - Build # $BUILD_NUMBER - $BUILD_STATUS

Check console output at: $BUILD_URL

Thanks & Regards,
Smruti
''',
                        subject: '$PROJECT_NAME - Build # $BUILD_NUMBER - Chrome Execution: $BUILD_STATUS',
                        to: 'smrutimudbikar123@gmail.com, smrutimudbikar1@gmail.com'
                    )
                }
            }
        }

        stage('Execute Tests on Firefox') {
            steps {
                bat 'mvn clean test -Dmaven.test.failure.ignore=true -Dbrowser=firefox'
            }
            post {
                always {
                    emailext(
                        attachLog: true,
                        attachmentsPattern: 'target/surefire-reports/*.html',
                        body: '''Hi team,

Here is the execution report from the Firefox browser pipeline stage.
PFA for detailed reports.

$PROJECT_NAME - Build # $BUILD_NUMBER - $BUILD_STATUS

Check console output at: $BUILD_URL

Thanks & Regards,
Smruti
''',
                        subject: '$PROJECT_NAME - Build # $BUILD_NUMBER - Firefox Execution: $BUILD_STATUS',
                        to: 'smrutimudbikar123@gmail.com, smrutimudbikar1@gmail.com'
                    )
                }
            }
        }

        stage('Execute Tests on Edge') {
            steps {
                bat 'mvn clean test -Dmaven.test.failure.ignore=true -Dbrowser=edge'
            }
            post {
                always {
                    emailext(
                        attachLog: true,
                        attachmentsPattern: 'target/surefire-reports/*.html',
                        body: '''Hi team,

Here is the execution report from the Edge browser pipeline stage.
PFA for detailed reports.

$PROJECT_NAME - Build # $BUILD_NUMBER - $BUILD_STATUS

Check console output at: $BUILD_URL

Thanks & Regards,
Smruti
''',
                        subject: '$PROJECT_NAME - Build # $BUILD_NUMBER - Edge Execution: $BUILD_STATUS',
                        to: 'smrutimudbikar123@gmail.com, smrutimudbikar1@gmail.com'
                    )
                }
            }
        }
    }
}
