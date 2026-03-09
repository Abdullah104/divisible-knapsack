public record Item(float profit, int weight) {
    float profitToWeightRatio() {
        return profit / weight;
    }
}
