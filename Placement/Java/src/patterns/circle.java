package src.patterns;

public class circle {
          public static void main(String[] args) {
            int radius =5;
            double thickness=0.9;
            double  distance=0;
            int n=9;
            for(int i=-radius;i<=radius;i++){
                for(int j=-radius;j<=radius;j++){
                distance =Math.sqrt(i*i+j*j);
                //Sysytem.out.print(" ");
                if(distance>=radius-thickness && distance<=radius+thickness){
                    System.out.print("*  ");
                }
                else{
                    System.out.print("   ");
                }
            }
            System.out.println();
          }}
        }