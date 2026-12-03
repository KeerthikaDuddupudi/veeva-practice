public class NestedBuilder {
    private String name;
    private String branch;
    private int year;
    private int roll;
    private String college;
    private int age;
    private String gender;
    private char section;
    private String department;
    private NestedBuilder(Builder builder){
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
    public static class Builder{
        private String name;
        private String branch;
        private int year;
        private int roll;
        private String college;
        private int age;
        private String gender;
        private char section;
        private String department;
        Builder setName(String name){
            this.name=name;
            return this;

        }
        Builder setBranch(String branch){
            this.branch=branch;
            return this;

        }
        Builder setYear(int year){
            this.year=year;
            return this;

        }
        Builder setRoll(int roll){
            this.roll=roll;
            return this;

        }
        Builder setCollege(String college){
            this.college=college;
            return this;

        }
        Builder setAge(int age){
            this.age=age;
            return this;

        }
        Builder setGender(String gender){
            this.gender=gender;
            return this;

        }
        Builder setSection(char section){
            this.section=section;
            return this;

        }
        Builder setDepartment(String department){
            this.department=department;
            return this;

        }
       NestedBuilder build(){
           return new NestedBuilder(this);
       }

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
