
class Student{
     String name;
    String branch;
    int year;
    int roll;
    String college;
    int age;
    String gender;
    char section;
    String department;
   Student(Builder builder){
        this.name=builder.name;
        this.branch=builder.branch;
        this.year=builder.year;
        this.roll=builder.roll;
        this.college=builder.college;
        this.age=builder.age;
        this.gender=builder.gender;
        this.section=builder.section;
        this.department=builder.department;
    }
    void display(){
        System.out.println(name);
        System.out.println(branch);
        System.out.println(year);
        System.out.println(roll);
        System.out.println(college);
        System.out.println(age);
        System.out.println(gender);
        System.out.println(section);
        System.out.println(department);
    } 
}