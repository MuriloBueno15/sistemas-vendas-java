public class CalculadoraDesconto {
  public double calcularDesconto(double valorBruto) {
    if (valorBruto < 500) {
      return 0;
    } else if (valorBruto >= 500 && valorBruto < 1000) {
      return valorBruto * 0.10;
    } else {
      return valorBruto * 0.15;
    }
  }
}
