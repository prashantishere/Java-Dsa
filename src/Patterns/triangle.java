
package Patterns;

import java.util.Scanner;

public class triangle {

    static void invtriangle() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter n:");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            for (int j = n; j >= i; j--) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }

    static void expertchl() {
        int n=5;
        for(int i= 0; i<n; i++){
            for(int j=0; j<i;j++){
                System.out.print(" ");
            }
            for(int j=0; j<n-i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void hollowrec() {

        int m =5;
        int n=5;
        for(int i=1;i<=m; i++){
            for(int j=1;j<=n;j++){
                if(i==1 || j == 1 || i == m || j == n ){
                    System.out.print("* ");
                }
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

    static void star(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i == j) System.out.print("* ");
                else if(i+j == 6) System.out.print("* ");
                else System.out.print("   ");
            }
            System.out.println();
        }
    }
  static void diamond(int n ){
        int mid = (n+1)/2;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                if(i == mid || j== mid ){
                    System.out.print("* ");
                }
                 else System.out.print("  ");
            }
            System.out.println();
        }
  }

//    static void pras(){
//        //int ans[2];
//        int n=grid.length;
//        int k=0;
//        int helper[]= new int[n*n];
//        for(int i=0;i<grid.lenght; i++){
//            for(int j=0; j<grid[0].length; j++){
//
//                helper[k]=grid[i][j];
//                k++;
//            }
//        }
//        for(int ele : helper){
//            System.out.print(ele);
//    }
   // }
    public static void main(String[] args) {
         int a =5;
        // invtriangle();
        // expertchl();
        //hollowrec();
        //star(a);
        //diamond(a);
        //pras();
    }
}
