import java.util.*;
public class Practice {


    /*
    //Average of three numbers

    public static void avg(int a,int b,int c){
        int Average=(a+b+c)/3;
        System.out.println("The average of the given numbers is : " + Average);
    }
    public static void main(String args[]){
        avg(3,3,3);
    }*/

    /*
    //question 2: check if number is even
    public static boolean isEven(int n){
        if(n%2==0){
            return true;
        }
        return false;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n=sc.nextInt();
        System.out.println(isEven(5));
    } */


    /*
    //Question 3: check if the number is palindrome
    public static void palindrome(int n){
        int myNum=n;
        int reverse=0;
        int lastDigit=0;
        while(n>0){
            lastDigit=n%10;
            reverse=(reverse*10)+lastDigit;
            n=n/10;
        }
        if(myNum==reverse){
            System.out.println("The given number is palindrome");
        }
        else{
            System.out.println("the number is not palindrome");
        }
    }
    public static void main(String args[]){
        palindrome(123);
    }*/

    /*
    // Question 4: check the different inbuilt functions
    public static void main(String args[]){
        System.out.println(Math.min(4,5));
        System.out.println(Math.max(4,5));
        System.out.println(Math.avg(4,5));
        System.out.println(Math.pow(4,5));
        System.out.println(Math.sqrt(25));
        System.out.println(Math.abs(4));
    }*/


    //Question 5: sum of the digits in an integer
    public static void main(String args[]){
        int n=12345;
        int myNum=n;
        int sum=0;
        int lastDigit=0;
        while(n>0){
            lastDigit=n%10;
            sum+=lastDigit;
            n/=10;
        }
        System.out.println("the sum of digits in " + myNum + " is : " + sum);
    }
}
