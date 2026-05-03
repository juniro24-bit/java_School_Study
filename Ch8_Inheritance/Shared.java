package Ch8_Inheritance;

public class Shared {
    public static void main(String [] args){

        StaticCount sc1 = new StaticCount();
        System.out.println("sc1.number = "+sc1.number);

        sc1.number++;//3에서 4로 저장
        System.out.println("sc1.number = "+sc1.number);

        StaticCount sc2=new StaticCount();//이전에 저장된 4로 출력
        System.out.println("sc2.number = "+sc2.number);

        sc2.number++;//4에서 5
        System.out.println("sc2.number = "+sc2.number);


    }
}
