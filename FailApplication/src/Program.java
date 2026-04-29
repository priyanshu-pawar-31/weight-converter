import java.util.Scanner;
public class Program {

    public static void main(String[] args){

//        weight conversion program

//       1 variables declaration.
//       2 welcome message.
//       3 prompt for user choice.
//       4 option 1 convert kgs to pound.
//       5 option 2 convert pounds to kgs.
//       6 else print not a valid choice.

        Scanner scanner = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;

        System.out.print("Weight conversion program ");
        System.out.print("\n1: option convert Kgs to Pounds :");
        System.out.print("\n2: option convert Pounds to Kgs :");

        System.out.print("\nChoice :");
        choice = scanner.nextInt();

       if(choice == 1) {

           System.out.println("Enter the weight in kgs!");
           weight = scanner.nextDouble();
           newWeight = weight * 2.20462;

           System.out.println(newWeight+"Kgs");
       }
           else if (choice == 2){


           System.out.println("Enter the weight in Pounds!");
           weight = scanner.nextDouble();
           newWeight = weight * 0.453592;

           System.out.println(newWeight+"Kgs");

           }

           else{

               System.out.print("invalid choice!");

       }



        scanner.close();


    }
}
