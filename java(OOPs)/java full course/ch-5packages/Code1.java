package calc;
class Calculator
{
    public double calculate(int a ,int b)
    {
        return (a+b);
    }
}
class Sinclaculator
{
    public double calculate(int a,int b)
    {
        double x = Math.sin(a+b);
        return x;
    }
}
class Hycalculator
{
    public double calculate(int a, int b)
    {
        double y = Math.sin(a+b);
        return y;
    }
}
class Code1
{
    public static void main (String[] arr)
    {
        Calculator p = new Calculator();
        Sinclaculator q = new Sinclaculator();
        Hycalculator r = new Hycalculator();
        int a = 2;
        int b = 3;
        double w = p.calculate(a,b);
        double s = q.calculate(a,b);
        double t = r.calculate(a,b);
        System.out.println("problem 1 "+w+" problem 2 "+s+"problem 3 "+t);

    }
}