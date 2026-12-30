package ch08;

// 첫 달에 1원을 받고 매달 두 배씩 받을 때
// 3년 째 되는 날에는 얼마를 받는가?
public class ForSalaryTest {
    public static void main(String[] args){
        long salary = 1;

        for(int month = 1; month < 36; month++){
            System.out.println(month + "개월차 월급: " + salary + "원");
            salary *= 2;
        }
            System.out.println("3년차 월급: " + salary + "원");
    }
}
