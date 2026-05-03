package Ch8_Inheritance;

public class Family {
    public static void main(String []args) {
        Father daddy = new Father();
        daddy.play();
        daddy.study();

        daddy=new John();
        daddy.play();
        daddy.study();

        daddy=new Grace();
        daddy.play();
        daddy.study();

        daddy=new Moon();
        daddy.play();
        daddy.study();
    }
}
