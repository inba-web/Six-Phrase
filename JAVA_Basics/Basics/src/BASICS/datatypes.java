class datatypes{
    public static void main(String[]args){
        // primitive data types
        
        int n = 1;

        for(int i = 1 ; i<=5 ; i++){
            for(int j = 1 ; j<=i ; j++){
                System.out.print(n+" ");
                n+=1;
                break;
            }
            System.out.println();
        }        
    }
}