interface Square {
    int calculate(int n);
}

class Solution {
    public static int square(int n) {
        Square s = x -> x * x;
        return s.calculate(n);
    }
}