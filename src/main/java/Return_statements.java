public class Return_statements {
    public static void main(String[] args) {
        //break statements
        System.out.println("break statements");
         for(int i=1; i<=5; i++){
             if(i==3){
                 break;
             }
             System.out.println(i);
         }

         //Continue statements
        System.out.println("Continue statements");
        for (int i=1; i<=5; i++){
            if(i==3){
                System.out.println("Continue statement is executed, so 3 is skipped");
                continue;
            }
            System.out.println(i);
        }
    }
}
