import java.util.*;
public class DiceGame1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Value 1:");
        int num1 = sc.nextInt();
        System.out.println("Enter Value 2:");
        int num2 = sc.nextInt();
        if((num1>=0&&num1<=6) &&(num2>=0&&num2<=6)){
            if(num1!=num2){
                System.out.println("The points scored is "+(num1+num2));
            }else{
                System.out.println("The points scored is "+2*(num1+num2));
            }
        }else{
            System.out.println("Invalid Input");
        }
    }
}