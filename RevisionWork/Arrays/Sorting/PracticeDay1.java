package RevisionWork.Arrays.Sorting;
import java.util.*;
public class PracticeDay1 {
    public static void main(String[] args) {
//        int[] arr={1,2,3,4,1,2,3};
//        System.out.println(unique(arr));
//        int[] arr1={1,2,3,4,5,3,6};
//        System.out.println(duplicate(arr1));
//        int[] arr2={1,2,3,4,5,6,7};
//        System.out.println(secondlargest(arr2));
//        String str="programming";
//        firstandlast(str);
//        String str="abcde";
//        generateSubstring(str);
        int n=36;
        System.out.println(alldiv(n));


    }
    //Unique element
    static int unique(int[] arr){
        int unique=0;
        for(int n:arr){
            unique^=n;
        }
        return unique;
    }
    //duplicate
    static int duplicate(int[] arr){
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            int element=arr[i];
            if(element==arr[i+1]){
                return element;
            }
        }
        return -1;
    }
    // second largest element
    static int secondlargest(int[] arr){
        int largest=Integer.MIN_VALUE;
        int secondlargest=Integer.MIN_VALUE;
        for(int n:arr){
            if(n>largest){
                secondlargest=largest;
                largest=n;
            }
            else if(n>secondlargest && n!=largest){
                secondlargest=n;
            }
        }
        return secondlargest;
    }
    //print ascii value
    static void printAscii(char ch){
        int ascii=(int)ch;
        System.out.println(ascii);
    }
    // first and last occurence of each character
    static void firstandlast(String str){
        HashMap<Character,int[]> map=new LinkedHashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(!map.containsKey(ch)){
                map.put(ch,new int[]{i,i});
            }
            else{
                map.get(ch)[1]=i;
            }
        }
        for(char ch:map.keySet()){
            System.out.println(ch+" -> "+Arrays.toString(map.get(ch)));
        }

    }
    // remove first last and kth position
    static String removeKth(String str,int k){
        StringBuilder sb=new StringBuilder(str);
        sb.deleteCharAt(0);
        sb.deleteCharAt(sb.length()-1);
        if(k>0 && k<=sb.length()){
            sb.deleteCharAt(k-1);
        }
        return sb.toString();
    }
    // find specific substring in a string
    static boolean findSubstring(String str,String substr){
        return str.contains(substr);
    }
    // generate all possible substring in a string
    static void generateSubstring(String str){
        for(int i=0;i<str.length();i++){
            for(int j=i+1;j<=str.length();j++){
                System.out.println(str.substring(i,j));
            }
        }
    }
    // generate lcm and gcd of a number
    static int gcd(int a,int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }
    static int lcm(int a,int b){
        return (a*b)/gcd(a,b);
    }
    // checking prime number
    static boolean prime(int n){
        if(n<=1) return false;
        for(int i=2;i<=Math.sqrt(n);i++){
            if(n%i==0) return false;
        }
        return true;
    }
    // co prime number
    static boolean coprime(int a,int b){
        return gcd(a,b)==1;
    }
    // find all divisor
    static List<Integer> alldiv(int n) {
        List<Integer> list = new ArrayList<>();
        for(int i = 1; i <= Math.sqrt(n); i++) {
            if(n % i == 0) {
                list.add(i);
                if(i != n / i) {   // avoid duplicate when n is a perfect square
                    list.add(n / i);
                }
            }
        }
        Collections.sort(list);
        return list;
    }

}
