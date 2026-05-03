package Ch8_Inheritance;

public class SuperPersonInfo {
    String name;
    int age;

    public void setName(String name){
        this.name=name;
    }
    public void setAge(int age){
        this.age=age;
    }

    public void printinfo(){
        System.out.println("name = "+name);
        System.out.println("age = "+age);
    }
}