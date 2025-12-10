import java.util.ArrayList;

public class Advisor extends UniversityMember
{
    private String department;
    private ArrayList<Student> advStudentList;

    public Advisor()
    {
        super();
        advStudentList = new ArrayList<Student>();
    }

    public Advisor(String name, String department)
    {
        super(name);
        setDepartment(department);
        advStudentList = new ArrayList<Student>();
    }

    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    public void addStudentToAdvisor(Student student)
    {
        advStudentList.add(student);
    }

    public Student getStudentFromAdvisorList(int index)
    {
        if (index < 0 || index >= advStudentList.size())
        {
            return null;
        }
        return advStudentList.get(index);
    }

    public int getNumStudentsInAdvisorList()
    {
        return advStudentList.size();
    }

    public String toString()
    {
        return super.toString() + " Department: " + department + " Number of Students: " + advStudentList.size();
    }

    public boolean equals(Object obj)
    {
        if (!super.equals(obj)) return false;
        
        Advisor other = (Advisor) obj;
        return department.equals(other.department);
    }
}