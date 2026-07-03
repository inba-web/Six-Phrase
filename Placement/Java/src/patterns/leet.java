package src.patterns;
import java.util.Scanner;
class Solution {
    public int romanToInt(String s) {   
        int I = 1,V=5,X=10,L=50,C=100,D=500,M=1000,value=0;
        for(int i = s.length()-1 ; i>=0 ; i--){
            char lst = s.charAt(i);
            if (s.charAt(i) > s.charAt(i-1)){
                value+= s.charAt(i)-s.charAt(i-1);
            }
            else if(lst == 'I'){
                value+=I;
            }
            else if(lst == 'V'){
                value+=V;
            }
            else if(lst == 'X'){
                value+=X;
            }
            else if(lst == 'L'){
                value+=L;
            }
            else if(lst == 'C'){
                value+=C;
            }
            else if(lst == 'D'){
                value+=D;
            }
            else if(lst == 'M'){
                value+=M;
            }
        }
            return value;
        }

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            String roman = "DXXV";
            Solution rm = new Solution();
            System.out.println(rm.romanToInt(roman));
        }
    }
