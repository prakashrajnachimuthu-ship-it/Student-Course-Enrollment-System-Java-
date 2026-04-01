// Student Class class Student {     private int id;     private String name;     private ArrayList<Course> courses;     public Student(int id, String name) {          this.id = id;         this.name = 
name;         courses = new 
ArrayList<>();     }  
    public int getId() { return id; }     public String getName() { return name; }     public void enrollCourse(Course course) {         courses.add(course);  
    }  
    public void displayCourses() {  
        System.out.println("Courses of " + name + ":");         for (Course c : courses) {  
            System.out.println(c.getCourseName());  
        }  
    }  
}  
// Course Class class Course {     private int id;     private String name;     private int capacity;     private ArrayList<Student> students;     public Course(int id, String name, int capacity) {          this.id = id;         this.name = name;         this.capacity = capacity;         students = new 
ArrayList<>();  
    }  
    public String getCourseName() { return name; }     public boolean addStudent(Student s) {         if (students.size() < capacity) {             students.add(s);             return true;  
        }          return false;  
    }  
    public void displayStudents() {  
        System.out.println("Students in " + name + ":");         for (Student s : students) {  
            System.out.println(s.getName());  
        }  
    }  
}  
// Enrollment System class EnrollmentSystem {     private 
HashMap<Integer, Student> students = new HashMap<>();     private HashMap<Integer, Course> courses = new HashMap<>();     public void addStudent(Student s) {         students.put(s.getId(), s);  
    }  
    public void addCourse(int id, Course c) {         courses.put(id, c);  
    }      public void enroll(int sid, int cid) 
{         Student s = students.get(sid);         
Course c = courses.get(cid);         if 
(s != null && c != null) {             if 
(c.addStudent(s)) {  
                s.enrollCourse(c);  
                System.out.println("Enrollment Successful");  
            } else {  
                System.out.println("Course Full");  
            }  
        } else {  
            System.out.println("Invalid ID");  
        }  
    }  }  public class Main {     public static void main(String[] args) {  
        EnrollmentSystem system = new EnrollmentSystem();  
        Student s1 = new Student(1, "Alice");  
        Student s2 = new Student(2, "Bob");  
        Course c1 = new Course(101, "Java", 2);         Course c2 = new Course(102, "DSA", 1);         system.addStudent(s1);         system.addStudent(s2);         system.addCourse(101, c1);         system.addCourse(102, c2);         system.enroll(1, 101);         system.enroll(2, 101);         system.enroll(2, 102); // may fail         s1.displayCourses();         c1.displayStudents();  
    }  
}  
  
