package Ch8_Inheritance;

public class SuperInheritanceBaseBallPlayer extends SuperPersonInfo{
    private String teamname;

    public void setTeamname(String teamname){
        this.teamname=teamname;
    }

    public void printinfo(){
        super.printinfo();
        System.out.println("teamname = "+teamname);
    }
}