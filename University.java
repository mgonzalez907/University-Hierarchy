import java.util.*;
import java.io.*;

public class University
{
    private String univName;
    private ArrayList<Advisor> advList;
    private ArrayList<Student> freshmanStudList;
    private ArrayList<Student> sophomoreStudList;
    private ArrayList<Student> juniorStudList;
    private ArrayList<Student> seniorStudList;
    private Scanner keyboard;

    public University()
    {
        univName = "unknown";
        advList = new ArrayList<Advisor>();
        freshmanStudList = new ArrayList<Student>();
        sophomoreStudList = new ArrayList<Student>();
        juniorStudList = new ArrayList<Student>();
        seniorStudList = new ArrayList<Student>();
        keyboard = new Scanner(System.in);
    }

    public University(String name)
    {
        this();
        setUnivName(name);
    }

    public String getUnivName()
    {
        return univName;
    }

    public void setUnivName(String name)
    {
        this.univName = name;
    }

    public void hireAdvisors()
    {
        System.out.printf("Enter the name of the input file with advisor's name and department: \n");
        String fileName = keyboard.nextLine();
        
        File file = new File(fileName);
        if (!file.exists())
        {
            System.out.printf("File %s not found\n", fileName);
            return;
        }
        
        try
        {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine())
            {
                String advisorName = fileScanner.nextLine().trim();
                if (fileScanner.hasNextLine())
                {
                    String department = fileScanner.nextLine().trim();
                    if (!advisorName.isEmpty() && !department.isEmpty())
                    {
                        Advisor advisor = new Advisor(advisorName, department);
                        advList.add(advisor);
                    }
                }
            }
            fileScanner.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.printf("Error reading file %s\n", fileName);
        }
    }

    public void admitStudents()
    {
        System.out.printf("Enter the name of the input file with student's name and year: \n");
        String fileName = keyboard.nextLine();
        
        File file = new File(fileName);
        if (!file.exists())
        {
            System.out.printf("File %s not found\n", fileName);
            return;
        }
        
        try
        {
            Scanner fileScanner = new Scanner(file);
            int advisorIndex = 0;
            
            while (fileScanner.hasNextLine())
            {
                String studentName = fileScanner.nextLine().trim();
                if (fileScanner.hasNextLine())
                {
                    String year = fileScanner.nextLine().trim();
                    
                    if (year.equals("Freshman") || year.equals("Sophomore") || 
                        year.equals("Junior") || year.equals("Senior"))
                    {
                        if (advList.size() > 0)
                        {
                            Advisor currentAdvisor = advList.get(advisorIndex);
                            Student student = new Student(studentName, currentAdvisor, year);
                            currentAdvisor.addStudentToAdvisor(student);
                            
                            if (year.equals("Freshman"))
                            {
                                freshmanStudList.add(student);
                            }
                            else if (year.equals("Sophomore"))
                            {
                                sophomoreStudList.add(student);
                            }
                            else if (year.equals("Junior"))
                            {
                                juniorStudList.add(student);
                            }
                            else if (year.equals("Senior"))
                            {
                                seniorStudList.add(student);
                            }
                            
                            advisorIndex = (advisorIndex + 1) % advList.size();
                        }
                    }
                    else
                    {
                        System.out.printf("%s has an illegal student year: %s Rejected entry\n\n", studentName, year);
                    }
                }
            }
            fileScanner.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.printf("Error: file %s\n", fileName);
        }
    }

    public void printUniversityCommunity()
    {
        System.out.printf("Enter the name of the output file for the University: \n");
        String fileName = keyboard.nextLine();
        
        try
        {
            PrintWriter output = new PrintWriter(fileName);
            
            output.printf("Advisors at %s:\n\n", univName);
            for (int i = 0; i < advList.size(); i++)
            {
                Advisor advisor = advList.get(i);
                output.printf("Advisor: %s\n\n", advisor.toString());
                output.printf("Students advised by %s:\n\n", advisor.getMemberName());
                for (int j = 0; j < advisor.getNumStudentsInAdvisorList(); j++)
                {
                    Student student = advisor.getStudentFromAdvisorList(j);
                    output.printf("  %s\n\n", student.toString());
                }
                output.printf("\n\n");
            }
            
            output.printf("Students by Class at %s:\n\n", univName);
            output.printf("Freshmen:\n\n");
            for (int i = 0; i < freshmanStudList.size(); i++)
            {
                output.printf("  %s\n\n", freshmanStudList.get(i).toString());
            }
            
            output.printf("Sophomores:\n\n");
            for (int i = 0; i < sophomoreStudList.size(); i++)
            {
                output.printf("  %s\n\n", sophomoreStudList.get(i).toString());
            }
            
            output.printf("Juniors:\n\n");
            for (int i = 0; i < juniorStudList.size(); i++)
            {
                output.printf("  %s\n\n", juniorStudList.get(i).toString());
            }
            
            output.printf("Seniors:\n\n");
            for (int i = 0; i < seniorStudList.size(); i++)
            {
                output.printf("  %s\n\n", seniorStudList.get(i).toString());
            }
            
            output.close();
        }
        catch (FileNotFoundException e)
        {
            System.out.printf("Error: file %s\n", fileName);
        }
    }
}