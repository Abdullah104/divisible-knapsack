void main() {
    final int maxWeight = 15;

    var items = new Item[]{
            new Item(10, 2),
            new Item(5, 3),
            new Item(15, 5),
            new Item(7, 7),
            new Item(6, 1),
            new Item(18, 4),
            new Item(3, 1)};

    var sortedItems = Arrays.stream(items)
            .sorted((o1, o2) -> (int) Math.ceil(o2.profitToWeightRatio() - o1.profitToWeightRatio())).toList();

    var knapsack = new ArrayList<Item>();

    var remainingWeight = maxWeight;
    float accumulatedProfit = 0;
    for (var item : sortedItems) {
        if (item.weight() <= remainingWeight) {
            knapsack.add(item);
            remainingWeight -= item.weight();
        } else {
            knapsack.add(new Item(item.profit() * ((float) remainingWeight / item.weight()), remainingWeight));
            remainingWeight = 0;
        }

        accumulatedProfit += knapsack.getLast().profit();

        if (remainingWeight <= 0) break;
    }

    IO.println(knapsack);
    IO.println(remainingWeight);
    IO.println(accumulatedProfit);
}