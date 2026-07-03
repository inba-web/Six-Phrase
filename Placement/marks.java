import java.util.Scanner;
public class marks {
    
    public static void main(String[] args){
        int m1,m2,m3,m4,m5,avg,total;
        Scanner mark = new Scanner(System.in);
        System.out.print("Enter Your Tamil Mark :");
        m1 = mark.nextInt();
        
        System.out.print("Enter Your English Mark :");
        m2 = mark.nextInt();
        
        System.out.print("Enter Your Maths Mark :");
        m3 = mark.nextInt();
        
        System.out.print("Enter Your Science Mark :");
        m4 = mark.nextInt();
        
        System.out.print("Enter Your Computer Science Mark :");
        m5 = mark.nextInt();
        
        total = m1+m2+m3+m4+m5;
        avg = ((m1+m2+m3+m4+m5)/5);
        
        if(avg>90 && avg<=100){
            System.out.println("------You are Grade A------");
        }
        else if(avg>=80 && avg<=90){
            System.out.println("------You are Grade B-----");
        }
        else if(avg<80 && avg>=70){
            System.out.println("------You are Grade C------");
        }
        else if(avg<70 && avg>=50){
            System.out.println("------Your are Grade D------");
        }
        
        System.out.println("---Your Tamil Mark is : ---" +m1);
        System.out.println("---Your English Mark is : ---" +m2);
        System.out.println("---Your Maths Mark is : ---" +m3);
        System.out.println("---Your Science Mark is ---: " +m4);
        System.out.println("---Your Computer Science Mark is :--- " +m5);
        
        System.out.println("---Your Average Mark is : ---" +avg);
        System.out.println("---Your Total Mark is : ---" +total);
        
        
        if(m1>=35 && m2>=35 && m3>=35 && m4>=35 && m5>=35){
            System.out.println("------------You are Pass-------------");
        }
        
        else{
            System.out.println("--------------You are Fail------------");
        }
        
    }
}

