import java.util.Scanner;
class input{

    public static int add(int a,int b){
        return a+b;

    }
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("enter the number");
        int num1=sc.nextInt();
        System.out.println("enter the number");
        int num2=sc.nextInt();


        System.out.println(add(num1,num2));
        
    }
}