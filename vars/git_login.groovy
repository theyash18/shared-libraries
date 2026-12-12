def call(String url,String branch){
  echo "This is cloneing the code"
                git url: "${url}", branch:"${branch}"
                echo "Code Cloned Successfully"
}
