import java.util.*;


public class Main {
    
    public static void main(String[] args) {
        
        ArrayList<Student> students = new ArrayList<>();
        
        students.add(new Student(1, "Tamim", "Computer Science"));
        students.add(new Student(2, "Saikat", "Mathematics"));
        students.add(new Student(3, "Pranto", "Physics"));
        students.add(new Student(4, "Rihan", "Chemistry"));
        students.add(new Student(5, "Azizul", "Biology"));
        
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.printf("\nAfter adding  and removing:\n");
        
        students.add( 2 ,new Student(2, "Dayeen", "Mathematics"));
        
        students.remove(new Student(1, "Tamim", "Computer Science"));
        
        for (Student student : students) {
            System.out.println(student);
        }
        
        HashSet<Student> JavaCourseSet = new HashSet<>();
        JavaCourseSet.add(students.get(1));
        JavaCourseSet.add(students.get(0));
        JavaCourseSet.add(students.get(2));
        JavaCourseSet.add(new Student(1, "Tamim", "Computer Science")); // Duplicate, should not be added
        
        JavaCourseSet.add(new Student(6, "New Student", "History")); // New student
        
        System.out.printf("\nHash SET:\n");
        for (Student student : JavaCourseSet) {
            System.out.println("Student in HashSet: " + student);
        }
        
        System.out.printf("\nHash SET Duplicate:\n");
        if (JavaCourseSet.contains(students.get(2))) {
            System.out.println("JavaCourseSet already contains: " + students.get(2));
        } else {
            System.out.println("JavaCourseSet does not contain: " + students.get(2));
        }
        
        System.out.println("If Contains Tamim: " + JavaCourseSet.contains(new Student(1, "Tamim", "Computer Science")));
        
        System.out.printf("\nHash MAP:\n");
        Map<Integer, Student> studentMap = new HashMap<>();
        
        for (Student student : students) {
            studentMap.put(student.getStudentId(), student);
        }
        int searchId = 3;
        if (studentMap.containsKey(searchId)) {
            System.out.println("Found student with ID " + searchId + ": " + studentMap.get(searchId));
        } else {
            System.out.println("Student with ID " + searchId + " not found.");
        }
    }
}
