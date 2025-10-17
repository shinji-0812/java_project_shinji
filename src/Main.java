import java.util.Scanner;
import java.util.ArrayList;


class data{
    int id = 1;
    boolean access = true;
    
    static ArrayList<String[]> user_data = new ArrayList<>();

    static {
        user_data.add(new String[]{"admin", "adminpass"});
    }

    static boolean add_account(String username) {
        for (String[] user : user_data) {
            if (user[0].equals(username)) {
                return false; 
            }
        }
        return true; 
    }

    static void create_account(String username, String password, boolean grant){
        if(grant){
            user_data.add(new String[]{username, password});
            System.out.println("Successfully created account!");
            
        }
        else if(!grant){
            System.out.println("user name already exist!");
        }
    }

    static void login_account(String username, String password){
        boolean login = false;
        int log_in_choices;
        Scanner scan = new Scanner(System.in);
        for(String[] user : user_data){
            if(user[0].equals(username) && user[1].equals(password)){
                login = true;
                break;
            }
        }
        if(login){
            do{
                System.out.println("Succesfully Log-In...........");
                System.out.println("Welcome " + username + " project!");
                System.out.println("[1] - log-out");
                System.out.print("Choose: ");

                while (!scan.hasNextInt()) {
                System.out.print("Enter a number: ");
                scan.next();
            }
                log_in_choices = scan.nextInt();
                scan.nextLine();



                if(log_in_choices != 1){
                    System.out.println("Invalid!!!......");
                }

            }while(log_in_choices != 1);
        }
        else if(!login){
            System.out.println("Invalid username or password!!!!");
        }


    }


}




public class Main{
    public static void main(String[] args){
        String username, password;
        boolean create;
        int system_choice;
        Scanner scan = new Scanner(System.in);

        do{
            System.out.println("================================[Welcome]=====================================");
            System.out.println("[1] - Create Account");
            System.out.println("[2] - Log-in Account");
            System.out.println("[3] - Exit");
            System.out.print("Choose: ");
             while (!scan.hasNextInt()) {
                System.out.print("Enter a number: ");
                scan.next();
            }

            system_choice = scan.nextInt();
            scan.nextLine();

            switch (system_choice) {
                case 1:{
                    System.out.println("================================[Create Account]=====================================");
                    System.out.print("Username: ");
                    username = scan.nextLine();                    
                    System.out.print("PASSWORD: ");
                    password = scan.nextLine();
                    create = data.add_account(username);
                    data.create_account(username, password, create);
                    break;
                }
                case 2:{
                    System.out.println("================================[Log-in Account]=====================================");
                    System.out.print("Username: ");
                    username = scan.nextLine();
                    System.out.print("PASSWORD: ");
                    password = scan.nextLine();
                    data.login_account(username, password);
                    break;
                }
                case 3:{
                    System.out.println("Exiting................");
                    break;
                }
                default:{
                    System.out.println("Invalid choices!!!");
                    break;
                }
            
            }


        }while(system_choice != 3);

        




    }
}

/*
System.out.println("ACCOUT CREATION!");
        System.out.print("Username: ");
        username = scan.nextLine();
        System.out.print("PASSWORD: ");
        password = scan.nextLine();

        create = data.add(username);
        data.create_account(username, password, create);
 */