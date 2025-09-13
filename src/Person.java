import java.util.Calendar;

public class Person {

    private String firstName;
    private String lastName;
    private String ID;
    private String title;
    private String fullName;
    private String formalName;
    private int YOB;



    public Person(String firstName, String lastName, String ID, String title, int YOB)
    {
        this.firstName = firstName;
        this.lastName = lastName;
        this.ID = ID;
        this.title = title;
        this.YOB = YOB;
        this.fullName = firstName + " " + lastName;
        this.formalName = title + " " + firstName;


        setFirstName(firstName);
        setLastName(lastName);
        if (ID == null || !ID.matches("\\d+"))
            throw new IllegalArgumentException("ID is invalid, must be a sequence of digits.");
        this.ID = ID;
        setTitle(title);
        setYOB(YOB);

    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.trim().isEmpty())
            throw new IllegalArgumentException("First name required.");
        this.firstName = firstName.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty())
            throw new IllegalArgumentException("Last name required.");
        this.lastName = lastName.trim();
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty())
            throw new IllegalArgumentException("Title required.");
        this.title = title.trim();
    }

    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty())
            throw new IllegalArgumentException("Full name required.");
        this.fullName = fullName.trim();
    }

    public String getFormalName() {
        return formalName;
    }
    public void setFormalName(String formalName) {
        if (formalName == null || formalName.trim().isEmpty())
            throw new IllegalArgumentException("Formal name required.");
        this.formalName = formalName.trim();
    }

    public int getYOB() {
        return YOB;
    }

    public void setYOB(int YOB) {
        if (YOB < 1940 || YOB > 2010)
            throw new IllegalArgumentException("YOB must be between 1940 and 2010.");
        this.YOB = YOB;
    }
    /** @return "firstName lastName" */
    public String fullName() { return firstName + " " + lastName; }

    /** @return "title fullName" */
    public String formalName() { return title + " " + fullName(); }

    /** @return current-year age as String */
    public int getAge() {
        int year = Calendar.getInstance().get(Calendar.YEAR);
        return year - YOB;
    }

    /** @return age for a specified year as String */
    public int getAge(int year) {
        return year - YOB;
    }


    /** @return CVS line: firstName,lastName,ID,title,YOB */
    public String toCSV() {
        return String.join(",", csv(firstName), csv(lastName), csv(ID), csv(title), String.valueOf(YOB));
    }

    public static Person fromCSV(String line) {
        String[] p = line.split(", ((?=(?:[^\\\"]*\\\"[^\\\"]*\\\")*[^\\\"]*$))", -1);
        if (p.length != 5) throw new IllegalArgumentException("Invalid CSV format. Must have 5 fields.");
        return new Person(unq(p[0]), unq(p[1]), unq(p[2]), unq(p[3]), Integer.parseInt(unq(p[4])));
    }

    /** @return compact JSON string */
    public String toJSON() {
        return "{" + "\"firstName\":\"" + json(firstName) + "\"," + "\"lastName\":\"" + json(lastName) + "\"," + "\"ID\":\"" + json(ID) + "\"," + "\"title\":\"" + json(title)
                + "\"," + "\"YOB\":" + YOB + "}";
    }

    /** @return compact XML string */
    public String toXML() {
        return "<Person>" + "<firstName>" + xml(firstName) + "</firstName>"
                + "<lastName>" + xml(lastName) + "</lastName>"
                + "<ID>" + xml(ID) + "</ID>"
                + "<title>" + xml(title) + "</title>"
                + "<YOB>" + YOB + "</YOB>" + "</Person>";

    }

    private static String csv(String s){ return (s.contains(",")||s.contains("\"")) ? "\""+s.replace("\"","\"\"")+"\"" : s; }
    private static String unq(String s){ s=s.trim(); return s.startsWith("\"")&&s.endsWith("\"") ? s.substring(1,s.length()-1).replace("\"\"","\"") : s; }
    private static String json(String s){ return s.replace("\\","\\\\").replace("\"","\\\""); }
    private static String xml(String s){ return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;"); }

    }

