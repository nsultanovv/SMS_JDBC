public class Student {
    private int id;
    private String name;
    private int age;
    private String faculty;
    private String phone;

    public Student(String name, int age, String faculty, String phone) {
        this.name = name;
        this.age = age;
        this.faculty = faculty;
        this.phone = phone;
    }

    public Student(int id, String name, int age, String faculty, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.faculty = faculty;
        this.phone = phone;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getFaculty() { return faculty; }
    public String getPhone() { return phone; }
}