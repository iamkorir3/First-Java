import  java.util.Scanner;

public class HelloWorld {

      public static void main(String[] args) {
        // System.out.println("milk\b \n Eggs\nbread");
        // Scan();
        UserInput();
    }


public static void display(String[] args){
    System.out.println("hi");

}

public static void Scan() {
    Scanner a =  new Scanner(System.in);
    String b = a.next();
    System.out.println(b);
    
}

public static void UserInput() {
     System.out.println("what is your name?");
 Scanner scanner= new Scanner(System.in);
 String userInput = scanner.next();
 System.out.println(userInput + " is a nice name.");
}
  

}
