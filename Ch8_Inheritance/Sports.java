package Ch8_Inheritance;

abstract class Sports {// 상황: 농구 선수와 축구 선수의 인적사항을 출력해야 하는데,
    //이름, 나이, 연봉은 공통 변수로 부모 클래스로 상속받아 사용하고, 운동의 경우만 상황에 맞게
    //수정해서 사용 할 예정 그래서 추상 클래스와 추상 메서드를 선언함
    String name;
    int age;
    String money;

    public Sports(String name,int age,String money){
        this.name=name;
        this.age=age;
        this.money=money;
    }

    public void printinfo(){
        System.out.println("name = "+name);
        System.out.println("age = "+age);
        System.out.println("money = "+money);
    }

    abstract void playGame();//헤더만 있는 추상 메서드
}
