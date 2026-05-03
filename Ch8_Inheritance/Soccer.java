package Ch8_Inheritance;

public class Soccer extends Sports{

    public Soccer() {
        super("Johnharu",25,"150만 달러");
        printinfo();
    }

    public void playGame() {
        System.out.println(name+"가 발로 공을 찹니다");
    }
}


