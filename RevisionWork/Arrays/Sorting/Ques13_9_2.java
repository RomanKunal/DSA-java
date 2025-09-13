package RevisionWork.Arrays.Sorting;
import java.util.*;
public class Ques13_9_2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        for(int num:arr){
            char ch=(char) num;
            System.out.print(num+" -> "+ch);
        }
        System.out.println();
    }
}
