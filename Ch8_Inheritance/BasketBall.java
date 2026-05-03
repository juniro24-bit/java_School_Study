package Ch8_Inheritance;

public class BasketBall extends Sports{

    public BasketBall() {
        super("gemini", 20, "100만 달러");
        /*
        super()
        this.name="gemini";
        this. ~~~~~~
        ~~~
        printinfo();

        or

        객체 선언해서 할당

         */
        printinfo();
    }
    public void playGame() {
        System.out.println(name+"가 손으로 공을 던집니다.");
    }


}
