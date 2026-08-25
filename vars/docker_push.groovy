def call(String credId, String imageName){
  withCredentials([usernamePassword(
                    credentialsId: "${credId}",
                    usernameVariable: "dockerHubUser",
                    passwordVariable: "dockerHubPass"
                )]) {
    
                sh "docker login -u ${env.dockerHubUser} -p ${env.dockerHubPass}"
                sh "docker tag "${imageName}" ${env.dockerHubUser}/"${imageName}"two-tier-flask-app"
                sh "docker push ${env.dockerHubUser}/"${imageName}":latest"
                }
}
