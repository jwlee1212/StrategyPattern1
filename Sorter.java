package strategy;
public class Sorter {
    private SortStrategy strategy;
    private String currentStrategyName;

    public Sorter(SortStrategy strategy) {
        this.setStrategy(strategy);
    }

    public void setStrategy(SortStrategy strategy) {
        this.strategy = strategy;
        this.currentStrategyName = strategy.name(); // 현재 전략 이름을 저장
    }
    
    public void chooseStrategy(User user) {
        this.setStrategy(StrategyFactory.fromUser(user));
    }

    public void sort(int[] numbers) {
        this.strategy.sort(numbers);
    }
    
    public String getCurrentStrategyName() {
        return this.currentStrategyName;
    }
}