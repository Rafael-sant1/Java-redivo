package model;

public class Estoque {

    private String nome;
    private float preco;
    private int quantidade;

public Estoque(String nome, float preco, int quantidade) {
    this.nome = nome;
    this.preco = preco;
    this.quantidade = quantidade;
}

public Carro() {
    
}

public void vender() {
    System.out.println("O seu item " + this.nome + " está a caminho...");  
}

public String getnome() {
    return nome;
}

public float getpreco() {
    return preco;
}

public int getquantidade() {
    return quantidade;
}

public void setnome(String nome) {
    this.nome = nome;
}



public void setpreco(float preco) {
    this.preco = preco;
}

public void setquantidade(int quantidade) {
    this.quantidade = quantidade;
}





@Override 
    public String toString() {
        return "Carro{" +
                "nome='" + nome + '\'' +
                ", preco=" + preco +
                ", quantidade =" +quantidade +
                '}';
    }
}

