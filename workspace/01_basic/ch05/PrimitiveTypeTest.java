package ch05;

public class PrimitiveTypeTest {
    public static void main(String[] args){
        int age;  // 1. 변수 선언
        age = 25;  // 2. 변수에 값 할당
        System.out.println(age);  // 콘솔에ㅔ 지정한 값 출력하고 줄바꿈
        age = 30;  // 변수에 값 재할당
        System.out.println(age);  // 콘솔에ㅔ 지정한 값 출력하고 줄바꿈

        int score = 100;  // 3. 변수 선언과 동시에 값 할당
        System.out.println(score);  // 콘솔에ㅔ 지정한 값 출력하고 줄바꿈

        byte b = 127;
        System.out.println(b);

        short s = 10000;
        System.out.println(s);

        int num = 1000000000;
        System.out.println(num);

        long bigNum = 10000000000L;
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        pi = 3.14;
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(pi * 5 * 5);
        // 반지름이 4인 원의 넓이를 계산해서 출력
        System.out.println(pi * 4 * 4);

        float shortPi = 3.14F;
        System.out.println(shortPi);

        boolean isGood = true;
        System.out.println(isGood);

        boolean inMan = false;
        System.out.println(inMan);

        char grade = 'A';
        System.out.println(grade);

        // 문자열 : 두 글자 이상의 문자열을 저장
        // 큰따움표에 문자를 묶어서 표현
        String firstName = "멋쟁이";
        String lastName = "사자처럼";
        System.out.println(firstName);
        System.out.println(lastName);
        System.out.println(firstName + " " + lastName); //문자에서의 연산자는 문자 결합

        // final : 상수 선언
        final double PI = 3.1415926535;
        // 반지름이 5인 원의 넓이를 계산해서 출력
        System.out.println(PI * 5 * 5);
        // 반지름이 4인 원의 넓이를 계산해서 출력
        //PI = 3.14; // 상수는 재할당 X
        System.out.println(PI * 4 * 4);

    }

}
