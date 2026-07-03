// Function Overloading
public class funoverloading {
    void sam(int x,int y){
        System.out.println(x+y);
    }

    void sam(double x,double y){
        System.out.println(x+y);
    }
    void sam(int x,double y){
        System.out.println(x+y);
    }

    public static void main(String[] args) {
    funoverloading obj = new funoverloading();
    obj.sam(5,6);    
    }
}


 // Function Overriding 
