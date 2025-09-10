import java.util.Scanner;
public class greatest {
    public static void main(String args[]){
        Scanner obj=new Scanner(System.in);
        System.out.println("Enter first number");
        int a;
        a= obj.nextInt();
        System.out.println("Enter Second number");
        int b;
        b= obj.nextInt();
        System.out.println("Enter Third number");
        int c;
        c= obj.nextInt();

        if(a>b && a> c){
            System.out.println("The greatest is :"+a);
        }
        else if(b>a && b> c){
            System.out.println("The greatest is :"+b);
        }
        else{
            System.out.println("The greatest is :"+c);
        }

    }
}
