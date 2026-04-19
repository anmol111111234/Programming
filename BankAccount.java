
public class BankAccount
{
    int AccountNumber;
    String Holdername;
    double Balance;
    BankAccount (int A, String h, double b){
        AccountNumber=A;
        Holdername=h;
        Balance=b;
    }
    void Deposit(double Amount){
        Balance= Balance + Amount;
    }
    void Withdrawal(double Amount){
        Balance = Balance - Amount;
    }
    void CurrentBalance(){
        System.out.println("Current Balance of " + Holdername+ "  is " + Balance);
    }
    public static void main(String[] args){
        BankAccount B1= new BankAccount( 1, "Anmol Adhikari", 90000000.99);
        BankAccount B2= new BankAccount( 2, "Anmol KC", 900.89);
        B1.Deposit(900000);
        B2.Withdrawal(899);
        B1.CurrentBalance();
        B2.CurrentBalance();
    }
}