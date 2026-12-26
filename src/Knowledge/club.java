package Knowledge;

import java.util.Scanner;

public class club {
    static void main() {
//      Scanner sc = new Scanner(System.in);
//        System.out.print("Enter n:");
//        int n = sc.nextInt();
          int n =2;
        pip(n);
    }

    private static void day13(int n) {

        int fact =1;
        for(int i=1; i<=n; i++){
            fact *= i;
        }
        System.out.print("factorial :"+ fact);
    }

         static void pip(int n){
            if(n==0) return;
             System.out.print(n +" ");
             pip(n-1);
             System.out.print(n +" ");
             pip(n-1);
             System.out.print(n-1+ " ");

         }
    static void day12(int n){
        int sum =0;
        for(int i=1; i<=n; ){
            System.out.print(i +" ");
            if(i % 2 == 0) sum += i;
            i++;
        }
        System.out.println();
        System.out.print("sum :"+sum);
    }
    static void day11(int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                if ((i + j) % 2 == 0) System.out.print("1 ");
                else System.out.print("0 ");
            }
            System.out.println();
        }
    }

}
