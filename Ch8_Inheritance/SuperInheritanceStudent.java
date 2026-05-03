package Ch8_Inheritance;

public class SuperInheritanceStudent extends SuperPersonInfo {
    private String schoolName;

    public void setSchoolName(String schoolName){
        this.schoolName=schoolName;
    }
    public void printinfo(){
        super.printinfo();
        System.out.println("schoolname = "+schoolName);
    }
}