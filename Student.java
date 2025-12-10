public class Student extends UniversityMember
{
    private Advisor advisor;
    private String year;
    private int studentNumber;
    private static int IDNUMBER = 1000;

    public Student()
    {
        super();
        setStudentNumber();
    }

    public Student(String name, Advisor advisor, String year)
    {
        super(name);
        this.advisor = advisor;
        setYear(year);
        setStudentNumber();
    }

    public Advisor getAdvisor()
    {
        return advisor;
    }

    public String getYear()
    {
        return year;
    }

    public int getStudentNumber()
    {
        return studentNumber;
    }

    public void setAdvisor(Advisor advisor)
    {
        this.advisor = advisor;
    }

    public void setYear(String year)
    {
        this.year = year;
    }

    public void setStudentNumber()
    {
        this.studentNumber = IDNUMBER;
        IDNUMBER++;
    }

    public String toString()
    {
        return super.toString() + " Year: " + year + " Student Number: " + studentNumber + " Advisor: " + advisor.getMemberName();
    }

    public boolean equals(Object obj)
    {
        if (!super.equals(obj)) return false;
        
        Student other = (Student) obj;
        return year.equals(other.year) && studentNumber == other.studentNumber;
    }
}