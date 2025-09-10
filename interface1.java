//interface vehicle{
//    void start();
//    void stop();
//
//}

interface myinterface{
    public static final  int  x=10;

}

//class car implements vehicle{
//    public void start(){
//        System.out.println("Start the car");
//    }
//    public void stop(){
//        System.out.println("Stop the car");
//    }
//}


 class  interface1 implements myinterface {
    public static void main(String[] args) {
//        myinterface i= new interface1();
       System.out.println(myinterface.x);
//       i.x=20;


    }
}
