package Day1.Java.DynamicProgramming.FibonacciSeries;

class FibonacciSeriesTopDownApproach {
    public static void main(String args[]) {
        System.out.println(fibonacciSeriesTopDownApproach(4));
    }

    static int fibonacciSeriesTopDownApproach(int num) {
        if (num <= 1)
            return num;
        else
            return fibonacciSeriesTopDownApproach(num - 1) + fibonacciSeriesTopDownApproach(num - 2);
    }
}