class Builder{
    String name;
    String branch;
    int year;
    int roll;
    String college;
    int age;
    String gender;
    char section;
    String department;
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
    Student build(){
        return new Student(this);
    }

}