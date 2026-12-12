import java.util.Scanner;

public class BankApp {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        BankAccount[] accounts = new BankAccount[10];
        int accountCount = 0;
        int menuChoice;
        System.out.println("=============================\n" +
                "        SIMPLE BANK\n" +
                "=============================");
        while (true){
            System.out.println("\n1. Create account\n2. Deposit\n3. Withdraw\n4. Check balance\n5. Transfer\n6. Exit");
            do{
                System.out.print("Choose an option (1-6): ");
                if(scanner.hasNextInt()){
                    menuChoice = scanner.nextInt();
                    if(menuChoice < 1 || menuChoice > 6){
                        System.out.println("Invalid option. Choose 1 to 6.");
                    }
                } else {
                    scanner.next();
                    System.out.println("That's not a number.");
                    menuChoice = 0;
                }

            }while (menuChoice < 1 || menuChoice > 6);

            if(menuChoice == 6){
                System.out.println("Thank you for banking with us. Goodbye.");
                break;
            }
            
            if(menuChoice == 1){
                System.out.println("\n--- Create account ---");
                if(accountCount == accounts.length){
                    System.out.println("No room for more accounts.");
                }else{
                    System.out.print("Account number: ");
                    String number;
                    number = scanner.next();
                    if(findAccount(accounts,accountCount,number) != null){
                        System.out.println("That account number already exists.");
                    }else {
                        scanner.nextLine();
                        System.out.print("Owner name: ");
                        String name;
                        name = scanner.nextLine();
                        accounts[accountCount] = new BankAccount(number, name);
                        accountCount++;
                        System.out.println("Account " + number + " created for " + name + ".");
                    }
                }
            } else if (menuChoice == 2) {
                System.out.println("\n--- Deposit ---");
                System.out.print("Account number: ");
                String number;
                number = scanner.next();
                BankAccount account = findAccount(accounts,accountCount,number);
                if(account == null){
                    System.out.println("Account not found.");
                }else {
                    System.out.print("Deposit amount: ");
                    double amount;
                    amount = readNumber(scanner);
                    if(account.deposit(amount)){
                        System.out.printf("Deposit successful.%nNew balance: %.2f", account.getBalance());
                    }
                }
            } else if (menuChoice == 3) {
                System.out.println("\n--- Withdraw ---");
                System.out.print("Account number: ");
                String number;
                number = scanner.next();
                BankAccount account = findAccount(accounts,accountCount,number);
                if(account == null){
                    System.out.println("Account not found.");
                }else {
                    System.out.print("Withdraw amount: ");
                    double amount;
                    amount = readNumber(scanner);
                    if(account.withdraw(amount)) {
                        System.out.printf("Withdrawal successful.%nNew balance: %.2f", account.getBalance());
                    }
                }
            } else if (menuChoice == 4) {
                System.out.println("\n--- Check balance ---");
                System.out.print("Account number: ");
                String number;
                number = scanner.next();
                BankAccount account = findAccount(accounts,accountCount,number);
                if(account == null){
                    System.out.println("Account not found.");
                }else {
                    System.out.printf("Owner %s%nBalance: %.2f", account.getOwnerName() ,account.getBalance());
                }
            } else if (menuChoice == 5) {
                System.out.println("\n--- Transfer ---");
                System.out.print("Sender account number: ");
                String number;
                number = scanner.next();
                BankAccount from = findAccount(accounts,accountCount,number);
                System.out.print("Receiver account number: ");
                number = scanner.next();
                BankAccount to = findAccount(accounts,accountCount,number);
                if(from == null || to == null){
                    System.out.println("Account not found.");
                }else {
                    System.out.print("Enter the amount: ");
                    double amount;
                    amount = readNumber(scanner);
                    if(from.withdraw(amount)) {
                        to.deposit(amount);
                        System.out.printf("Transferred %.2f%nfrom: %s%nto: %s", amount, from.getAccountNumber(), to.getAccountNumber());
                    } else {
                        System.out.println("Transfer cancelled.");
                    }
                }
            }
        }



        scanner.close();
    }

    public static BankAccount findAccount(BankAccount[] accounts, int accountCount, String number){
        for(int i = 0; i < accountCount; i++){
            if(accounts[i].getAccountNumber().equals(number)){
                return accounts[i];
            }
        }
        return null;
    }



    public static double readNumber (Scanner scanner){
        while (!scanner.hasNextDouble()){
            scanner.next();
            System.out.print("That's not a number, try again: ");
        }
        return scanner.nextDouble();
    }


}
