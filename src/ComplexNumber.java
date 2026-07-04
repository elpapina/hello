public class ComplexNumber {
    public double re;
    public double im;

    public ComplexNumber(double re, double im) {
        this.re = re;
        this.im = im;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null) return false;
        if (getClass() != o.getClass()) return false;

        ComplexNumber other = (ComplexNumber) o;
        return Double.compare(re, other.re) == 0
                && Double.compare(im, other.im) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(re, im);
    }
}