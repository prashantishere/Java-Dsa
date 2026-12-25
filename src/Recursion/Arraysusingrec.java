package Recursion;

public class Arraysusingrec {
    static void main() {
        int[] arr = {4,45,65,3,45,3,2,876,6,46,65,49,0};
        //recprint(arr, 0);
        int ele=0;
        System.out.println(exists(arr,ele,0));
    }

    static void recprint(int[] arr, int idx){
        int n = arr.length;
        if(idx == n) return;
        System.out.print(arr[idx] +" ");
        recprint(arr, idx+1);
    }

    static boolean exists(int[] arr, int ele, int idx){


        if(idx == arr.length) return false;

        if(arr[idx] == ele) return true;
        return exists(arr,ele, idx+1 );

   }
}


