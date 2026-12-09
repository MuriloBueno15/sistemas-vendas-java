public class Produto {

  private int id;
  private String nome;
  private double preco;
  private int estoque;
  private int quantidade;


  public Produto(int id, String nome, double preco, int estoque, int quantidade) {
    this.id = id;
    setNome(nome);
    setPreco(preco);
    setEstoque(estoque);
    setQuantidade(quantidade);
  }

  public String getNome() {
    return nome;
  }

  public double getPreco() {
    return preco;
  }

  public int getEstoque() {
    return estoque;
  }

  public int getQuantidade() {
    return quantidade;
  }

  public void setNome(String nome) {
    if (nome == null || nome.isBlank()) {
      throw new IllegalArgumentException("Nome inválido");
    }
    this.nome = nome;
  }

  public void setPreco(double preco) {
    if (preco < 0) {
      throw new IllegalArgumentException("Preço inválido");
    }
    this.preco = preco;
  }

  public void setEstoque(int estoque) {
    if (estoque < 0) {
      throw new IllegalArgumentException("Estoque inválido");
    }
    this.estoque = estoque;
  }

  public void setQuantidade(int quantidade) {
    if (quantidade > estoque || quantidade <= 0) {
      throw new IllegalArgumentException("Quantidade de venda inválido");
    }
    this.quantidade = quantidade;
  }

  public double calcularValorBruto() {
    return preco * quantidade;
  }

  public double calcularDesconto() {

    CalculadoraDesconto calculadora = new CalculadoraDesconto();
    return calculadora.calcularDesconto(calcularValorBruto());
  }

  public double calcularValorFinal() {
    return calcularValorBruto() - calcularDesconto();
  }

  public void realizarVenda() {
    if (quantidade > estoque || quantidade<=0) {
      throw new IllegalArgumentException("Venda Inválida");
    } else {
      estoque -= quantidade;

      System.out.println("Venda realizada com sucesso!");

    }

  }
  public void exibirInformacoes(){
    System.out.println("ID: " + id);
    System.out.println("Nome: " + nome);
    System.out.println("Preço:R$ " + preco);
    System.out.println("Quantidade: " + quantidade);
    System.out.println("Valor Bruto:R$ " + calcularValorBruto());
    System.out.println("Desconto:R$ " + calcularDesconto());
    System.out.println("Total:R$ " + calcularValorFinal());
    System.out.println("Estoque atual: " + estoque);

  }
}



