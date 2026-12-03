import transaction.Account;
import reports.TransactionReport;

public class Package {
    public static void main(String[] args) {

        
        Account a = new Account(101, 5000);

        System.out.println("INITIAL ACCOUNT DETAILS");
        a.display();

      
        System.out.println("\nDEPOSIT");
        a.deposit(2000);

        
        System.out.println("\nWITHDRAWAL");
        a.withdraw(1500);

        
        TransactionReport report = new TransactionReport();
        report.generateReport(a);
    }
}