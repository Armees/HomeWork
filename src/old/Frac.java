package old;

public class Frac {
    int numerator;
    int denominator;

    public Frac(int numerator, int denominator) {
        this.numerator = numerator;
        this.denominator = denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    public Frac sum(Frac a) {
        return new Frac(numerator * a.denominator + denominator * a.numerator, denominator * a.denominator);
    }

    public Frac sum(int a) {
        return new Frac(numerator + a * denominator, denominator);
    }

    public Frac mult(int a) {
        return new Frac(numerator * a, denominator);
    }
    public Frac mult(Frac a) {
        return new Frac(numerator * a.numerator, denominator * a.denominator);
    }

    public Frac div(int a) {
        return new Frac(numerator, denominator * a);
    }

    public Frac inv() {
        return new Frac(denominator, numerator);
    }

    public boolean isDenumeratorZero(){
        return denominator == 0;
    }

    public boolean isShorten(){
        return gcd(Math.abs(numerator), Math.abs(denominator)) > 1;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public Frac doShort(){
        int c=gcd(Math.abs(numerator), Math.abs(denominator));
        return new Frac(numerator/c, denominator/c);
    }

    public boolean isEqual(Frac a){
        return numerator==a.numerator && denominator==a.denominator;
    }

    public int compareTo(Frac a){
        if( (double)numerator/denominator>(double)a.numerator/a.denominator) return 1;
        if( (double)numerator/denominator<(double)a.numerator/a.denominator) return -1;
        return 0;
    }
}
