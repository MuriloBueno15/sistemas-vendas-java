public class Main {
  public static void main(String[] args) {
    try {
      Produto produto1 = new Produto(1,
          "Teclado Gamer", 150.00, 20, 10);
      produto1.realizarVenda();
      produto1.exibirInformacoes();
    } catch (IllegalArgumentException e) {
      System.out.println(e.getMessage());
    }
    System.out.println("O sistema continua funcionando");
  }
}
