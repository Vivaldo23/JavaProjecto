package comercio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import cliente.Cartao;
import cliente.Cupao;

/**
 * Classe que representa o inventário da empresa, desde os produtos, até aos
 * cartões e cupões. Responsável por armazenar todos esses dados, bem como
 * fornecer métodos de pesquisa que usem os códigos para descobrir os produtos.
 */
public class Inventario {
    
   private  List<ProdutoInfo> produtos;
   private List<Cartao> cartoes;
   private List<Cupao> cupoes;

   //Construtor:
    public Inventario() {
    this.produtos = new ArrayList<>();
    this.cartoes =  new ArrayList<>();
    this.cupoes =  new ArrayList<>();
} 

/* 
    public Inventario(List<ProdutoInfo> produtos,List<Cartao> cartoes,List<Cupao> cupao){
        this.produtos = produtos;
        this.cartoes =  cartoes;
        this.cupao =  cupao;
 } */

 //metodo para listar todos os produtos:
 public List<ProdutoInfo> getProdutos(){
    return produtos;    // retorna  lista de produtos; 
 }

//metodo para listar todos os Cartões:
public List<Cartao> getCartoes(){
    return cartoes; //Retorna uma lista vazia
 }


//Metodo para istar todos os cupões:
public List<Cupao> getCupao(){
    return (cupoes != null) ? cupoes : Collections.emptyList();    // retorna lista de cupao; 
 }

 
public void setProdutos(List<ProdutoInfo> produtos) {
    this.produtos = produtos;
}

public void setCartoes(List<Cartao> cartoes) {
    this.cartoes = cartoes;
}

public void setCupao(List<Cupao> cupoes) {
    this.cupoes.clear();
    this.cupoes.addAll(cupoes);
}

   

//------------------------------------------------------------------------------------------------------------
//Metodo para adicionar Produto 
public void adicionarProduto( ProdutoInfo produto){
   if (produto != null) {
       produtos.add(produto);
   } 
}


public void removeProduto(ProdutoInfo produto){
    //Remove o produto com codigo de barras correspondente;
    produtos.remove(produto);
}

//Metodo para pesquisar produto por codigo de barras:
   public ProdutoInfo pesquisarProdutoPorCodigo(String codigo){
    for(ProdutoInfo produto :produtos){
    if (produto.getCodigoBarras().equals(codigo)) {
        return produto;
    }
}
    throw new IllegalArgumentException("Produto não encontrado.");
 }

//Metodo para adicionar cupao
public void adicionarCupao(Cupao cupao){
    if (cupao != null) {
        cupoes.add(cupao);
    }
}

public void removeCupao(Cupao cupao){
    cupoes.remove(cupao);
}

public List<Cupao> getCupoesEmVigor(){
    List<Cupao> cupoesEmVigor = new ArrayList<>();
    for (Cupao cupao : cupoes) {
        // Verifica se o cupão está em vigor
        if (!cupao.getDataInicio().isAfter(LocalDate.now()) &&
            !cupao.getDataFimValidade().isBefore(LocalDate.now())) {
            cupoesEmVigor.add(cupao); // Adiciona à lista de cupões em vigor
        }
    }
    return cupoesEmVigor; // Retorna a lista de cupões em vigor
}


public List<Cupao> getCupoesProximos(){
    List<Cupao> cupoesProximos = new ArrayList<>();
    for (Cupao cupao : cupoes) {
        // Verifica se o início do cupão é no futuro
        if (cupao.getDataInicio().isAfter(LocalDate.now())) {
            cupoesProximos.add(cupao); // Adiciona à lista de cupões futuros
        }
    }
    return cupoesProximos; // Retorna a lista de cupões futuros
}

//Metodo para adicionar cartao
public void adicionarCartao( Cartao cartao){
    if (cartao != null) {
        cartoes.add(cartao);
    }
    
}

public void removeCartao(Cartao cartao){
    cartoes.remove(cartao);
}


    /**
     * Retorna qual o produto que tem um dado código de barras
     * 
     * @param codigoBarras o código de barras do produto que se pretende
     * @return o produto com o código de barras, ou null caso não exista
     */
    public ProdutoInfo getProduto(String codigoBarras) {
        for (ProdutoInfo produto : produtos) {
            if (produto.getCodigoBarras().equals(codigoBarras)) {
                return produto;
            }
        }
        return null; // Retorna null se o produto não for encontrado

       }

    /**
     * Retorna o cartão com um dado número
     * 
     * @param numero o número do cartão a procurar
     * @return o cartão com o número pedido, ou null caso não exista
     */
    public Cartao getCartao(String numero) {
        for (Cartao cartao : cartoes) {
            if (cartao.getNumeroIdentificacao().equals(numero)) {
                return cartao;
            }
        }
        return null; // Retorna null se o cartão não for encontrado

    }

    /**
     * Retorna o cupão com um dado número
     * 
     * @param numero o número do cupão a procurar
     * @return o cupão com o número pedido, ou null caso não exista
     */
    public Cupao getCupao(String numero) {
        for (Cupao cupao : cupoes) {
            if (cupao.getNumeroId().equals(numero)) {
                return cupao;
            }
        }
        return null; // Retorna null se o cupão não for encontrado

    } 
  }
