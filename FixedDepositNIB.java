import java.util.Scanner;
public class FixedDepositNIB
{
public static void main(String[] args) {
    double Principal;
    int Ar;
    double Mr;
    int Years;
    double AmountAfterMaturity;
    double FeeRate= 0.005;
    double Fee;
    double FinalAmount;
    int Months;
    int m=1;
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter principal");
    Principal = sc.nextDouble();
    while(Principal<1000){
        System.out.println("minimum value is 1000, Enter again");
        Principal = sc.nextDouble();
    }
    System.out.println("Enter Annual rate");
    Ar = sc.nextInt();
    System.out.println("Enter Years");
    Years = sc.nextInt();
    while(Years>5){
        System.out.println("Maximum value is 5, Enter again: ");
        Years = sc.nextInt();
    }
    Mr=Ar/12;
    Months= Years*12;
    AmountAfterMaturity=Principal;
    while (m<=Months){
        double Interest= AmountAfterMaturity*Mr/100;
        AmountAfterMaturity+=Interest;
        Fee=FeeRate*AmountAfterMaturity;
        AmountAfterMaturity-=Fee;
        System.out.println("Amount after month " + m + " = " + AmountAfterMaturity);
        m++;
    }
    FinalAmount= Principal + AmountAfterMaturity;
    System.out.println("Total Amount customer recieves is: " + FinalAmount);
    
}
}