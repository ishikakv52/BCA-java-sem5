class Employee{
    int id;
    String name;
    double basic,hra,da,gross;
    Employee(int id,String name,double basic){
        this.id=id;
        this.name=name;
        this.basic=basic;
    }
    void calculate(){
        hra=basic*0.20;
        da=basic*0.10;
        gross=basic+hra+da;
    }
    void display(){
        System.out.println("Name : "+name);
        System.out.println("ID : "+id);
        System.out.println("Basic salary : "+basic);
        System.out.println("HRA salary : "+hra);
        System.out.println("DA : "+da);
        System.out.println("Gross salary : "+gross);
    }
}
public class EmployeePayrollSystem{
    public static void main(String[] args){
        Employee e1=new Employee(1,"Jaat",4500000);
        Employee e2=new Employee(2,"Choudhary",4500001);
        e1.calculate();
        e1.display();
        e2.calculate();
        e2.display();
    }
}