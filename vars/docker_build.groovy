dnf call(String ImageName,Staring ImageTag){
  sh "docker build -t "${ImageName}":"${ImageTag}" ."
}
