class Calculator{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b,int c){
        return a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
}
public class MethodOverloading{
    public static void main(String[] args){
        Calculator c=new Calculator();
        System.out.println("Sum of 2 digits(integer) : "+c.add(2,9));
        System.out.println("Sum of 3 digits : "+c.add(2,9,2));
        System.out.println("Sum of 2 digits(double) : "+c.add(2.3,9.9));
    }
}

