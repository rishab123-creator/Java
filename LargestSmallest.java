import java.util.Scanner;
public class LargestSmallest {
    static public void main(String args []){
        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n;
        n=obj.nextInt();
        int [] arr=new int[n];
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;

        System.out.println("Enter the elements of array:");
        for(int i=0;i<arr.length;i++){
            arr[i]=obj.nextInt();

            if(arr[i]>max){
                max=arr[i];
            }

            if(arr[i]<min){
                min=arr[i];
            }
        }

        System.out.println("The smallest value is:"+min);
        System.out.println("The largest value is:"+max);


    }
}
