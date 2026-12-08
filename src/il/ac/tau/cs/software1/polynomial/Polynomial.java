package il.ac.tau.cs.software1.polynomial;

import java.util.Arrays;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private int degree;
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {

		this(new double[1]);
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		
		this.coefficients = Arrays.copyOf(coefficients, coefficients.length);
		this.degree = learnDegree(coefficients);
		
	}
	
	private static int learnDegree (double[] arr) {
		for (int i = arr.length - 1; i >= 0; i--) {
			if (arr[i] != 0.0) {return i;}
		}
		return 0;

	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		return this.degree;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n > this.degree) {return 0;}

		return this.coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= this.coefficients.length){
			if (c == 0.0) {
				return;
			}
			this.coefficients = Arrays.copyOf(coefficients, n+1);
		}
		this.coefficients[n] = c;
		this.degree = learnDegree(coefficients);
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int maxDegree = Math.max(this.degree, polynomial.degree);

		double[] arr = new double[maxDegree + 1];

		for (int i = 0; i <= maxDegree; i++) {
			arr[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}

		return new Polynomial(arr);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {

		if (a == 0) {
			return new Polynomial();
		}
		
		double[] arr = Arrays.copyOf(this.coefficients, this.coefficients.length);
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != 0) {arr[i] *= a;} 
		}
		return new Polynomial(arr);

	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double sum = 0.0;
		for (int i = 0; i <= this.degree; i++) {
			sum += (this.coefficients[i]*Math.pow(x, i));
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
		
		if (this.degree == 0) {return new Polynomial();}
		double[] arr = new double[this.degree];

		for (int i = 0; i < this.degree; i++) {
			arr[i] = this.coefficients[i+1] * (i+1);
		}

		return new Polynomial(arr);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		
		Polynomial p1 = this.getFirstDerivation();
		Polynomial p2 = p1.getFirstDerivation();

		if (p1.computePolynomial(x) == 0 && p2.computePolynomial(x) != 0) {return true;}

		return false;
	}
}
