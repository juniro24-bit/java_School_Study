package Ch8_Inheritance;

public class SuperInheritanceTeacher extends SuperPersonInfo{
    private String subject;

    public void setSubject(String subject){
        this.subject=subject;
    }

    public void printinfo(){
        super.printinfo();
        System.out.println("subject = "+subject);
    }
}