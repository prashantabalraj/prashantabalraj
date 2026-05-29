/*
Liang, Y.D. (2019). Introduction to Java Programming and Data Structures:
Comprehensive Version (12th ed.). Pearson Education, Inc.

Balraj, P. (2026). CIS 505 Intermediate Java Programming.
Bellevue University.
*/

/*
 * The Student class stores information
 * about a student.
 */
public class Student
{
    // Class variables
    private String firstName;
    private String lastName;
    private String course;
    private String grade;

    /*
     * Default constructor.
     */
    public Student()
    {

    }

    /*
     * Parameterized constructor.
     *
     * @param firstName Student first name.
     * @param lastName Student last name.
     * @param course Course name.
     * @param grade Student grade.
     */
    public Student(String firstName,
                   String lastName,
                   String course,
                   String grade)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.course = course;
        this.grade = grade;
    }

    /*
     * Returns first name.
     *
     * @return firstName
     */
    public String getFirstName()
    {
        return firstName;
    }

    /*
     * Sets first name.
     *
     * @param firstName Student first name.
     */
    public void setFirstName(String firstName)
    {
        this.firstName = firstName;
    }

    /*
     * Returns last name.
     *
     * @return lastName
     */
    public String getLastName()
    {
        return lastName;
    }

    /*
     * Sets last name.
     *
     * @param lastName Student last name.
     */
    public void setLastName(String lastName)
    {
        this.lastName = lastName;
    }

    /*
     * Returns course name.
     *
     * @return course
     */
    public String getCourse()
    {
        return course;
    }

    /*
     * Sets course name.
     *
     * @param course Course name.
     */
    public void setCourse(String course)
    {
        this.course = course;
    }

    /*
     * Returns grade.
     *
     * @return grade
     */
    public String getGrade()
    {
        return grade;
    }

    /*
     * Sets grade.
     *
     * @param grade Student grade.
     */
    public void setGrade(String grade)
    {
        this.grade = grade;
    }

    /*
     * Returns formatted student information.
     *
     * @return Student information.
     */
    @Override
    public String toString()
    {
        return "First Name: " + firstName
                + " | Last Name: " + lastName
                + " | Course: " + course
                + " | Grade: " + grade;
    }
}