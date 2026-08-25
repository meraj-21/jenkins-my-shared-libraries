def call(String buildStatus, String bodyMessage) {
    emailext (
        to: 'meraj11ahmed@gmail.com',
        subject: "Build ${buildStatus}",
        body: "${bodyMessage}"
    )
}
