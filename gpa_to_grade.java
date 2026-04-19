import java.util.Scanner;
public class gpa_to_grade
{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in); 
        System.out.println("Enter Gpa");
        double GPA= sc.nextDouble();
        while(GPA<0 || GPA>4.0){
            System.out.println("Invalid GPA range, Enter again: ");
            GPA = sc.nextDouble();
        }
        double percentage=GPA*25;
        System.out.println("The percentage is: " + percentage);
    }
}