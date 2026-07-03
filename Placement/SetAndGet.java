public class SetAndGet {
    private int x;

    public int SetAndGet1(int a){
        x=a;
        return a;
    }
}

class second{
    public static void main(String[] args){
        SetAndGet obj = new SetAndGet();
        int GettingX = obj.SetAndGet1(5);

        System.out.println(GettingX);
    }
}