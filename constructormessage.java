class SimpleObject{
    int a;
    char ch;
    String s;
    double d;
    SimpleObject(){

        System.out.println("This is the constructor message");
        System.out.println(a);
        System.out.println(ch);
        System.out.println(s);
        System.out.println(d);
    }
}



public class constructormessage {
    public static void main(String [] args){
        SimpleObject obj=new SimpleObject();

    }
}
