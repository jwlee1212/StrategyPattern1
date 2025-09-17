package strategy;

public class StrategyFactory {
    public static SortStrategy fromUser(User user) {
        if (user.isSubscriber()) {
            return new QuickSort();
        } else {
            return new BubbleSort();
        }
    }
    
}
