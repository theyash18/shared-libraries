def  call(String ImageName, String ImageTag, String DockerHUbUsername){
  withCredentials([
    usernamePassword(
      credentialsId: 'DockerHubCred',
      usernameVariable: 'DOCKER_USER',
      passwordVariable: 'DOCKER_PASS'
    )
  ]){
    sh 'echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin'
}
    sh "docker push ${DockerHubUsername}/${ImageName}:${ImageTag}"
}
