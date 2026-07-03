import java.util.*;
class Main
{
  static int second_larg_ele(int arr[], int size)
  {
    //Fill your code
    int max = arr[0],smax = arr[1];
    for(int i = 0 ; i<size ; i++){
      if(max<arr[i]){
        max = arr[i];
    }
  }
  for(int i = 1 ; i<size ; i++){
    if(arr[i]!=max && arr[i]>smax){
      smax = arr[i];
    }
  }
  return smax;
}
  public static void main(String[] args)
  {
    int ind,size;
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter Size Of The Array :");
    size = sc.nextInt();
    int[] arr = new int[size];
    for(ind=0; ind<size; ind++)
        System.out.print("Enter Array Element for "+(ind+1)+": ");
      arr[ind]=sc.nextInt();
    System.out.printf("%d",second_larg_ele(arr,size));
  }
}