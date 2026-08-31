class CalcLogic {
    private static int totalCalculations = 0;
    protected int lastResult = 0;
    public String calculatorName = "MyCalculator";
    public int add(int a, int b) {
        int sum = a + b;
        lastResult = sum;
        totalCalculations++;
        return sum;
    }
    protected int subtract(int a, int b) {
        int diff = a - b;
        lastResult = diff;
        totalCalculations++;
        return diff;
    }
    private void resetCalculator() {
        lastResult = 0;
    }
    public void monthlyReset() {
        resetCalculator();
    }
    public static void showTotalCalculations() {
        System.out.println("Total calculations done: " + totalCalculations);
    }
    public void showLastResult() {
        int lastResult = 999;
        System.out.println(" showLastResult");
        System.out.println("Local lastResult: " + lastResult);
        System.out.println("Instance lastResult (Real): " + this.lastResult);
    }
}

public class calculator {
    public static void main(String[] args) {
        CalcLogic myCalc = new CalcLogic();

        System.out.println("Calculator Name: " + myCalc.calculatorName);

        int sumResult = myCalc.add(10, 5);
        System.out.println("10 + 5 = " + sumResult);

        int subResult = myCalc.subtract(20, 8);
        System.out.println("20 - 8 = " + subResult);

        myCalc.showLastResult();

        myCalc.monthlyReset();
        System.out.println("After reset, lastResult is: " + myCalc.lastResult);

        CalcLogic.showTotalCalculations();
    }
}