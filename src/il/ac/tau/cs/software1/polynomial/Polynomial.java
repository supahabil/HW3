package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		this.coefficients = new double[1];
		this.coefficients[0] = 0.0;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for(int i = 0; i < coefficients.length; i++)
		{
			this.coefficients[i] = coefficients[i];
		}
	}


	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = this.coefficients.length - 1; i > 0; i--)
		{
			if (this.coefficients[i] != 0.0)
			{
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.getDegree())
		{
			return 0;
		}
		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < this.coefficients.length)
		{
			this.coefficients[n] = c;
		}
		else
		{
			if (c == 0.0)
			{
				return;
			}
			double[] extended = new double[n + 1];
			for(int i = 0; i < this.coefficients.length; i++)
			{
				extended[i] = this.coefficients[i];
			}
			extended[n] = c;
			this.coefficients = extended;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] sum_coefficients = new double[Math.max(this.coefficients.length, polynomial.coefficients.length)];
		for(int i = 0; i < sum_coefficients.length; i++)
		{
			if (this.coefficients.length > i)
			{
				sum_coefficients[i] += this.coefficients[i];
			}
			if (polynomial.coefficients.length > i)
			{
				sum_coefficients[i] += polynomial.coefficients[i];
			}
		}
		return new Polynomial(sum_coefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] multiplied_coefficeints = new double[this.coefficients.length];
		for (int i = 0 ; i < multiplied_coefficeints.length; i++)
		{
			multiplied_coefficeints[i] = this.coefficients[i] * a;
		}
		return new Polynomial(multiplied_coefficeints);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0;
		double power = 1.0;
		for (int i = 0; i < this.coefficients.length; i++)
		{
			sum += this.coefficients[i] * power;
			power *= x;
		}
		return sum;
		
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.coefficients.length == 1)
		{
			return new Polynomial(new double[] {0.0});
		}
		double[] derive_coeff = new double[this.coefficients.length - 1];
		for (int i = 0; i < derive_coeff.length; i++)
		{
			derive_coeff[i] = this.getCoefficient(i + 1) * (i + 1);
		}
		return new Polynomial(derive_coeff);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		if ((this.getFirstDerivation().computePolynomial(x) == 0) && (this.getFirstDerivation().getFirstDerivation().computePolynomial(x) != 0))
		{
			return true;
		}
		return false;
	}
}
