class Employee{
    int id;
    String name;
    void display(){
        System.out.println("Name : "+name);
        System.out.println("ID : "+id);
    }
}
class Manager extends Employee{
    String department;
    void show(){
        display();
        System.out.println("Department : "+department);
    }
}
class Developer extends Employee{
    String language;
    void show(){
        display();
        System.out.println("Language : "+language);
    }
}
public class HierarchicalInheritance{
    public static void main(String[] args){
        Manager m=new Manager();
        m.name="Ishika";
        m.id=1;
        m.department="CS/IT";

        Developer d=new Developer();
        d.name="Jaat";
        d.id=2;
        d.language="Python";

        System.out.println("--- Manager ---");
        m.show();
        System.out.println("--- Developer ---");
        d.show();
    }
}