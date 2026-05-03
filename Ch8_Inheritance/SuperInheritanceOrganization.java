package Ch8_Inheritance;

public class SuperInheritanceOrganization {
    public static void main(String[] args) {
        SuperInheritanceStudent gemini = new SuperInheritanceStudent();
        gemini.setName("지니");
        gemini.setAge(10);
        gemini.setSchoolName("대학");
        gemini.printinfo();

        SuperInheritanceTeacher neo = new SuperInheritanceTeacher();
        neo.setName("네오");
        neo.setAge(20);
        neo.setSubject("ccna");
        neo.printinfo();

        SuperInheritanceBaseBallPlayer yul = new SuperInheritanceBaseBallPlayer();
        yul.setName("선동열");
        yul.setAge(46);
        yul.setTeamname("삼성라이온즈");
        yul.printinfo();

    }
}