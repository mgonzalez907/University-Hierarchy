import java.util.Scanner;

public class CreateNewUniversity
{
    public static void main(String[] args)
    {
        Scanner keyboard = new Scanner(System.in);
        
        System.out.printf("Please enter the University Name: \n");
        String univName = keyboard.nextLine();
        
        University university = new University(univName);
        
        university.hireAdvisors();
        university.admitStudents();
        university.printUniversityCommunity();
        
        keyboard.close();
    }
}