import java.util.Scanner;
public class MinMaxArray{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of Array : ");
        int n=sc.nextInt();
        int[] a=new int[n];
        for(int i=0;i<n;i++){
            System.out.print("Enter element at index "+i+" : ");
            a[i]=sc.nextInt();
        }
        int min=a[0];
        int max=a[0];
        for(int i=0;i<n;i++){
            if(a[i]>max){
                max=a[i];
            }
            if(a[i]<min){
                min=a[i];
            }
        }
        System.out.println("Maximum : "+max);
        System.out.println("Minimum : "+min);
    }
}