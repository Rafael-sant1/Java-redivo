package util;

public class Validarcoes {
    private Validarcoes(){

    }
    public static boolean nomeValido(String nome){
        return !(nome == null || nome.trim().isEmpty() || nome.matches(".*\\d+.*"));
    }

    public static String mensagemErroNome(String nome){
        if(nome == null ||nome.trim().isEmpty()){
            return "Erro: o nome nao pode ser vazio";
        }else if (nome.matches(".*\\d+.*")){
            return"Erro: o nome nao pode conter numeros";
        }
        return"";
    }

    public static boolean quantidadeValida(int quantidade){
        return quantidade >= 0;
    }
    public static String mensagemErroQuantidade(int quantidade){
        if(quantidade < 0){
            return "Erro: a quantidade de itens nao pode ser negativa";
        }
        return "";
    }
    public static boolean alturaPreco(float preco){
        return preco >= 0;
    }
    public static String mensagemErroPreco(float preco){
        if( preco < 0){
            return "Erro: o preco nao pode ser negativo";
        }
        return"";
    }
}
