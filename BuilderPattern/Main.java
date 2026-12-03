class Main{
    public static void main(String[] args){
        NestedBuilder s=new NestedBuilder.Builder()
        //Student s =new Builder()//Builder object is created
        .setName("Keerthika")//the above object is passed to setName 
        .setAge(18)//same object
        .setBranch("AIML")
        .setRoll(111)
        .build();//used to create student object 
        s.display();
    }
}