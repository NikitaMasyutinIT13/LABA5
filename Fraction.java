public class Fraction {
  private int numerator;
  private int denominator;

  public int getNumerator(){
    return numerator;
  }
  public int getDenominator(){
    return denominator;
  }
  public void setNumerator(int numeratror){
    this.numerator = numeratror;
  }
  public void setDenominator(int denominator){
    if (denominator ==0){
      throw new IllegalArgumentException("Знаменатель не может быть нулем");

    }
    if (denominator < 0){
      this.denominator = - denominator;
      this.numerator = -this.numerator;
    }
    else {
      this.denominator = denominator;
    }
  }
  public Fraction(int numerator, int denominator){
    setDenominator(denominator);
    this.numerator = numerator;

  }
  public double getDecimalValue(){
    return (double) numerator / denominator;
  }

  @Override
  public boolean equals(Object obj){
    if (this == obj)
      return true;
    if (obj == null || getClass() != obj.getClass())
      return false;
    Fraction fraction = (Fraction) obj;
    return numerator == fraction.numerator && denominator == fraction.denominator;
  }
  @Override
  public String toString(){
    return numerator + "/" + denominator;
  }

}
