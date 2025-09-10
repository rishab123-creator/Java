class pp{
    private int empno;
    private String empName;
    private int empbasic;

    pp(int empno,String empName,int empbasic){
        this.empno=empno;
        this.empName=empName;
        this.empbasic=empbasic;
    }

    public int getEmpno(){
        return empno;
    }
    public int getEmpbasic(){
        return empbasic;
    }

    public String getEmpName(){
        return empName;
    }

}

public class Employee {
    public static void main(String[] args) {
        pp obj = new pp(100, "rishab", 500000);

        System.out.println("Empno. is "+obj.getEmpno());
        System.out.println("Empname. is "+obj.getEmpName());
        System.out.println("Empbasic  is "+obj.getEmpbasic());
    }
}
