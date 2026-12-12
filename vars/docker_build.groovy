dnf call(String ImageName, Staring ImageTag, String){
  sh "docker build -t "${ImageName}":"${ImageTag}" ."
}
