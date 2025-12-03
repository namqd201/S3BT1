import java.util.Scanner;

public class bt1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Name: ");
        String name = input.nextLine();
        System.out.print("Enter Product Name: ");
        String pName = input.nextLine();
        System.out.print("Enter Price: ");
        double price = input.nextDouble();
        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();
        System.out.print("You are member?");
        boolean member = input.nextBoolean();
        if (member) {
            System.out.println("Total price: "+ (price*quantity*0.9+price*quantity*0.9*0.08));
        } else{
            System.out.println("Total price: "+ (price*quantity+price*quantity*0.08));
        }
    }
}
