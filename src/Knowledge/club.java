package Knowledge;

import java.util.Scanner;

public class club {
    static void main() {
//      Scanner sc = new Scanner(System.in);
//        System.out.print("Enter n:");
//        int n = sc.nextInt();
          int n =5;
        day12(n);
    }

    static void day12(int n){
        int sum =0;
        for(int i=1; i<=n; ){
            System.out.print(i +" ");
            sum += i;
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
