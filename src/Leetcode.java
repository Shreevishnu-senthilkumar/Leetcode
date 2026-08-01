import java.util.*;
public class Leetcode {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int b=0;
        String a= sc.next();
        for(int i=0;i<a.length();i++){
            if(i<8){
                b+=1;
            }else if(i>=8 && i<16){
                b+=2;
            }else if(i>=16 && i<24){
                b+=3;
            }else{
                b+=4;
            }
        }System.out.println(b);
    }
}

