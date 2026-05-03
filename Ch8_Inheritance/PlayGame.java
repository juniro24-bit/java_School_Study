package Ch8_Inheritance;

abstract class PlayGame {
    public static void main(String[] args){

        BasketBall gemini=new BasketBall();
        gemini.playGame();
        Soccer johnharu=new Soccer();
        johnharu.playGame();

    }
}
