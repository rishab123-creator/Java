package pp2;
import Pp.Acceseemodifiers;

public class acessmodifiers2   {
    public void show(){
        Acceseemodifiers obj=new Acceseemodifiers();

//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);
        System.out.println(obj.d);

    }
    public static void main(String [] args){
        acessmodifiers2 obj1=new acessmodifiers2();
        obj1.show();
    }
}
