abstract class turn{
    abstract void turnon();
    abstract void turnoff();
}

class remote extends turn{
    void turnon(){
        System.out.println("Turnning on the TV");
    }

    void turnoff(){
        System.out.println("Turning off the tv");
    }
}

public class Abstract {
    public static void main(String[] args) {
        turn t = new remote();
        t.turnon();
        t.turnoff();
    }
}
