def call(String ImageName, String ImageTag) {
    sh "docker build -t ${ImageName}:${ImageTag} ."
    sh "docker tag ${ImageName}:${ImageTag} theyashh18/${ImageName}:${ImageTag}"
}
