public static void main(String args[]){
      int arr[] = {12, -5, 7, -3, 44, 0, 8};
      for(int num:arr){
        if(num<0){
            continue;
        }
        System.out.println(num);
      }
}