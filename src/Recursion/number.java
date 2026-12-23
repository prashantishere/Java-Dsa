package Recursion;

public class number {
     static void numlist(int n){
        if(n==0) return;
         System.out.println(n);
         numlist(n-1);
         if(n != 1) System.out.println(n);
    }

    static int squaret(int a, int b ){
         if(b==0) return 1;
         return a*squaret(a,b-1);
    }

    static int pow(int a, int b){
         if(b==0) return 1;
         int call = pow(a ,b/2);
         if(b%2 == 0) return call * call;
         else return a*call*call;
    }

    static void reverse(int n, int r ){
         if(n==0) {
             System.out.println(r);
             return;
         }
             reverse(n/10, r*10 + n%10);

    }

    public static void main(String[] args) {
       int e=2, f = 3;
       int a =8743;
       //numlist(a);
        //System.out.print(squaret(a,b));
        //System.out.print(pow(e,f));
        reverse(a,0);
    }
}
