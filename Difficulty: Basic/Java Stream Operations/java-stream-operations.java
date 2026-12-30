
class Solution {
    public double streamAverage(int[] arr) {
        return Arrays.stream(arr).average().getAsDouble();
    }

    public int streamMin(int[] arr) {
        return Arrays.stream(arr).min().getAsInt();
    }

    public int streamMax(int[] arr) {
        return Arrays.stream(arr).max().getAsInt();
    }

    public int streamSum(int[] arr) {
        return Arrays.stream(arr).sum();
    }

    public int streamFilter(int[] arr) {
        return Arrays.stream(arr)
                .filter(x -> x % 2 != 0)
                .max()
                .orElse(-1);
    }
}