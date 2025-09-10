abstract class JuiceMachine{
    abstract void makejuice();
        }


class OrangeJuice extends JuiceMachine{//extend so that ot use the juicemachine func's
    void makejuice(){//overriding the func
        System.out.println("Making orange juice");
    }
}

class MangoJuice extends JuiceMachine{
    void makejuice(){//Overriding the func
        System.out.println("Making mango juice");
    }
}


public class shop {

    public static void main(String [] args){
        JuiceMachine jm;// making a general reference as we cannot create objects of abstract class
        jm=new OrangeJuice();
        jm.makejuice();

        jm= new MangoJuice();
        jm.makejuice();
    }
}
