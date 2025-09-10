
public class NumberOfOdd {
    public  static void main(String args []){
        int number=0;
        int sum=0;
        for(int i=1;i<=99;i++) {
            if (i % 2 != 0) {
                number++;
                sum += i;
            }
        }
            System.out.println("The number of odd numbers between 1 and 100 is:"+number);
        System.out.println("The sum of all odd numbers between 1 and hundred is:"+sum);

    }
}
