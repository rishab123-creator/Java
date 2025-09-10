/*final*/ class dog{
    void bark(){
        System.out.println("This dog barks");
    }
//Overloading
    void bark(String name){
        System.out.println(name+" barks");
    }
}

class labra extends dog{
//    //Overriding
//    void bark(){
//        System.out.println("Labra barks");
//    }

}

public class practice {
    public static void main(String args[]) {

        dog obj = new dog();
        obj.bark("Lily");
        obj.bark();
//        main(20);
//        main("Rishab");
//    }
//
//    public static void main(int a){
//        System.out.println("Main method"+a);
//    }
//    //Overloading the main methody
//    public static void main(String a){
//        System.out.println("Main method"+a);
    }
}


