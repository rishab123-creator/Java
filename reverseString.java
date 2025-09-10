import java.util.Scanner;
public class reverseString {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string to be reversed:\n");
        String word=sc.nextLine();

        System.out.println("The length of string is:"+word.length());
        String r="";

        for(int i=0;i<word.length();i++){
            char ch= word.charAt(i);

            r= ch+r;
        }

        System.out.println("The reverse of the string is:"+r);

        if(word==r){
            System.out.println(word+" is Plaindrome");
        }
        else{
            System.out.println(word+" is not  Plaindrome");
        }
    }
}
