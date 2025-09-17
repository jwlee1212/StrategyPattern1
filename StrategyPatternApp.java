package strategy;

import java.util.Arrays;

class User {
    private String name;
    private boolean subscriber;

    public User(String name, boolean subscriber) {
        this.name = name;
        this.subscriber = subscriber;
    }

    public String getName() {
        return name;
    }

    public boolean isSubscriber() {
        return subscriber;
    }
}



public class StrategyPatternApp {
    public static void main(String[] args) {
       
        User regularUser = new User("일반 사용자", false);
        User subscriberUser = new User("구독자", true);

        Sorter sorter = new Sorter(new BubbleSort());
        
        System.out.println("=== 일반 사용자 정렬 테스트 ===");
        sorter.chooseStrategy(regularUser);
        int[] data1 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("정렬 전: " + Arrays.toString(data1));
        System.out.println("사용 전략: " + sorter.getCurrentStrategyName());
        sorter.sort(data1);
        System.out.println("정렬 후: " + Arrays.toString(data1));
        System.out.println();
        
        System.out.println("=== 구독자 사용자 정렬 테스트 ===");
        sorter.chooseStrategy(subscriberUser);
        int[] data2 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("정렬 전: " + Arrays.toString(data2));
        System.out.println("사용 전략: " + sorter.getCurrentStrategyName());
        sorter.sort(data2);
        System.out.println("정렬 후: " + Arrays.toString(data2));
    }
}
