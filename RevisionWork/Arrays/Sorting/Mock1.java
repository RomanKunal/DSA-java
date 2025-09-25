package RevisionWork.Arrays.Sorting;
import java.util.*;
public class Mock1 {
    public static void main(String[] args) {
        String str="Hello World from Java";
        System.out.println(reverseWords(str));
        String str1="hellottoo";
        System.out.println(removingDup(str1));

    }
    // reverse words "Hello World" -> "World Hello"
    static String reverseWords(String str){
        String[] words=str.split(" ");
        String res="";
        for(String word:words){
            res=word+" "+res;
        }
        return res.trim();
    }
    static String removingDup(String str){
        HashSet<Character> set=new HashSet<>();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<str.length();i++){
            set.add(str.charAt(i));
        }
        for(char ch:set){
            sb.append(ch);
        }
        return sb.toString();
    }
}
