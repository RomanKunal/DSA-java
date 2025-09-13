package RevisionWork.Arrays.Sorting;

public class Mock1 {
    public static void main(String[] args) {
        String str="Hello World from Java";
        System.out.println(reverseWords(str));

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
}
