public class Student {
    String name;
    int age;
   
    public  Student(String name,int age){
        this.name = name;
        this.age= age;
    }
    public void printInfo(){
            System.out.println("Name:" +name+ "Age:" +age);
        }
    public static void main(String[] args){
         Student s = new Student("Alice", 20);
         s.printInfo();
    }
    
}
        
