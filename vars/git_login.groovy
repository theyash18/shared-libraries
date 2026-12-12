def call(String url,String branch){
  echo "This is cloneing the code"
                git url: "${ulr}", branch:"${branch}"
                echo "Code Cloned Successfully"
}
