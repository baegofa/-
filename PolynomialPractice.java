package chap1;

import java.util.*;

class PolynomialTerm {
	public double coef; // 항의계수
	public int exp; // 항의지수
	public PolynomialTerm(double coef, int exp) { // 생성자
		this.coef= coef;
		this.exp= exp;
	}
	public String toString() {
		return "(" + "coef=" + coef+ ", exp=" + exp+ ')';
	}
}

class Polynomial {
	private final ArrayList<PolynomialTerm> termArray;
	
	Polynomial() {
		termArray = new ArrayList<>();
	}
	
	//Polynomial Base Method
	
	ArrayList<PolynomialTerm> Zero() {
		return termArray;
	}
	
	boolean IsZero(ArrayList<PolynomialTerm> poly) {
		if (poly.isEmpty()) return true;
		return false;
	}
	
	double Coef(ArrayList<PolynomialTerm> poly, int expon) {
		return 0;
	}
}

public class PolynomialPractice {
	public static void main(String[] args) {
		
	}
}
