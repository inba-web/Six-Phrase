import java.math.BigInteger;
public class strmulti {

    static int multi(int num1,int num2){
    return num1*num2;
}
    public String multiply(String num1, String num2) {
        BigInteger nums1 = new BigInteger(num1);
        BigInteger nums2 = new BigInteger(num2);
        BigInteger result = multi(nums1,nums2);
        String str = String.valueOf(result);
        return str;
    }
}
