public class continue1 {
    public static void main(String[] args) {
        for (int i = 1 ; i<=100 ; i++){
            if((i==20)||(i==50)||(i==80)){
                continue;
            }
            else{
                System.out.println(i);  
            }
        }
    }
}
