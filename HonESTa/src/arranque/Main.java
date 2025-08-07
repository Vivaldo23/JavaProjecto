package arranque;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JList;
import javax.swing.SwingUtilities;

import cliente.Cartao;
import cliente.Cupao;
import cliente.ProdutoVendido;
import comercio.Inventario;
import comercio.ProdutoInfo;
import menu.JanelaCartao;
import menu.JanelaCompra;

public class Main {

    public static void main(String[] args) {

        // criar o inventário e restantes elementos necessário à aplicação
        Inventario inventario = new Inventario();
        criarProdutos(inventario);
        criarCartoes(inventario);
        criarCupoes(inventario);
        

       
        // criar e apresentar as janelas da aplicação
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JanelaCompra jc = new JanelaCompra("Loja HonESta de Castelo Branco", inventario);
                jc.setLocation(20, 20);
                jc.setVisible(true);
               

                 Collection<Cartao> cartoes = inventario.getCartoes();
                 Collection<Cartao> cartoesCupoes = new ArrayList<>();
                 
                
                 // Adiciona os cupoes em vigor na lista de atribuidos
                 for(Cartao card : cartoes){
                    for(Cupao cupao :inventario.getCupoesEmVigor()){
                        if ( cupao.estaValido() && LocalDate.now().equals(cupao.getDataInicio())) { // associar os cupoes que estao ativos no dia hoje
                       card.adicionarCupao(cupao);
                       card.ativar(Collections.singletonList(cupao));
                       System.out.println("Cupão ativado para hoje: "+cupao.getDescricao());
                        }
                    }
                    cartoesCupoes.add(card);
                 }
               
               
                 // Adiciona os cupoes futuros em lista de cupoes proximos
                 for(Cartao card : cartoes){
                    for(Cupao cupao :inventario.getCupoesProximos()){
                       //System.out.println("teste"+cup.getDescricao());
                       card.adicionarCupao(cupao);
                    }
                    cartoesCupoes.add(card);
                 }
 
                 //cria a janela do cartao e passando a colecao de cartao;
                JanelaCartao jcard = new JanelaCartao(cartoes);
                jcard.setLocation(20 + jc.getWidth() + 20, 20);
                jcard.setVisible(true);
   
            }
        });
    }
    /**
     * Cria os produtos e adiciona-os ao inventário
     * 
     * @param inventario onde colocoar os produtos
     */
    
    private static void criarProdutos(Inventario inventario) {
        // TODO implementar este método
        // Lista para armazenar os produtos
        List<ProdutoInfo> produtos = new ArrayList<>();
     

            ProdutoInfo produto1 = new ProdutoInfo("123-001", "EST", "BarraMix maçã canela", 89L);
            ProdutoInfo produto2 = new ProdutoInfo("123-002", "EST", "CeriCrisp", 149L);
            ProdutoInfo produto3 = new ProdutoInfo("123-003", "EST", "Sumix Limonada", 149L);
            ProdutoInfo produto4 = new ProdutoInfo("123-004", "EST", "Chocolate com amêndoas", 149L);
            ProdutoInfo produto5 = new ProdutoInfo("123-005", "EST", "Arroz Agulha", 109L);
            ProdutoInfo produto6 = new ProdutoInfo("123-006", "EST", "Arroz Carolina", 119L);
            ProdutoInfo produto7 = new ProdutoInfo("123-007", "EST", "Arroz Basmati", 169L);
            ProdutoInfo produto8 = new ProdutoInfo("222-001", "AlbiCereal", "Arroz Agulha", 169L);
            ProdutoInfo produto9 = new ProdutoInfo("222-002", "AlbiCereal", "Arroz Carolina", 179L);
            ProdutoInfo produto10= new ProdutoInfo("222-003", "AlbiCereal", "Céu Estrelado", 219L);
            ProdutoInfo produto11 = new ProdutoInfo("222-004", "AlbiCereal", "Aveia crunch", 249L);
            ProdutoInfo produto12 = new ProdutoInfo("222-005", "AlbiCereal", "Massa esparguete", 99L);
            ProdutoInfo produto13 = new ProdutoInfo("222-006", "AlbiCereal", "Massa macarronete", 109L);
            ProdutoInfo produto14 = new ProdutoInfo("301-001", "DoceVida", "Chocolate de Leite", 149L);
            ProdutoInfo produto15 = new ProdutoInfo("301-002", "DoceVida", "Chocolate com avelã", 169L);
            ProdutoInfo produto16 = new ProdutoInfo("301-003", "DoceVida", "Chocolate negro 70%", 189L);
            ProdutoInfo produto17= new ProdutoInfo("404-001", "Refrescante", "Sumo de maçã", 139L);
            ProdutoInfo produto18 = new ProdutoInfo("404-002", "Refrescante", "Sumo de laranja", 139L);
            ProdutoInfo produto19 = new ProdutoInfo("404-003", "Refrescante", "Sumo de ananás", 139L);
            ProdutoInfo produto20 = new ProdutoInfo("404-004", "Refrescante", "Sumo de goiaba", 200L);
            ProdutoInfo produto21 = new ProdutoInfo("404-405", "Refrescante", "Umo Limonada", 139L);
        
            // Adicionar os produto  na lista
            produtos.add(produto1);
            produtos.add(produto2);
            produtos.add(produto3);
            produtos.add(produto4);
            produtos.add(produto5);
            produtos.add(produto6);
            produtos.add(produto7);
            produtos.add(produto8);
            produtos.add(produto9);
            produtos.add(produto10);
            produtos.add(produto11);
            produtos.add(produto12);
            produtos.add(produto13);
            produtos.add(produto14);
            produtos.add(produto15);
            produtos.add(produto16);
            produtos.add(produto17);
            produtos.add(produto18);
            produtos.add(produto19);
            produtos.add(produto20);
            produtos.add(produto21);
        
            // Adicionar a lista ao inventário
            
            inventario.setProdutos(produtos);
            System.out.println("Produtos criados e adicionados ao inventário com sucesso.");
        
    }


    /**
     * Cria e configura os cupões e adiciona-os ao inventário
     * 
     * @param inventario onde colocar os cupões
     *  
     */
    private static void criarCupoes(Inventario inventario) {
    List<Cupao> cupoes = new ArrayList<>();

    Cupao cupao1 = new Cupao("1001", 50l, "em refrigerantes", 0L, 7L, Arrays.asList("123-003", "404-001"));
    Cupao cupao2 = new Cupao("1002", 25L, "em refrigerantes", 0L, 7L, Arrays.asList("123-004", "301-001"));
    Cupao cupao3 = new Cupao("1003", 25L, "em refrigerantes", 0L, 7L, Arrays.asList("222-005", "222-006"));
   //Cupao cupao4 = new Cupao("1004", 25L, "em refrigerantes", 0L, 7L, Arrays.asList("123-005", "123-006"));
    //Cupao cupao5 = new Cupao("1005", 15L, "em refrigerantes", 0L, 7L, Arrays.asList("123-001", "123-002")); 
    //Cupao cupao6 = new  Cupao("1006", 25L, "em cereais", 8L, 15L, Arrays.asList("123-002", "222-003"));
    Cupao cupao7 = new Cupao("1007", 25L, "em Achocolatados", 16L, 23L, Arrays.asList("123-008", "222-004"));
    
    // Adicionar cupões à lista
    cupoes.add(cupao1);
    cupoes.add(cupao2);
    cupoes.add(cupao3);
    //cupoes.add(cupao4);
    //cupoes.add(cupao5);
    //cupoes.add(cupao6);
    cupoes.add(cupao7);
    
       //adicionar cupoes no inventario:
         inventario.adicionarCupao(cupao1);
         inventario.adicionarCupao(cupao2);
         inventario.adicionarCupao(cupao3);
       //inventario.adicionarCupao(cupao4);
        //inventario.adicionarCupao(cupao5);
         //inventario.adicionarCupao(cupao6); 
         inventario.adicionarCupao(cupao7);
             
        inventario.setCupao(cupoes);
        System.out.println("Cupões adicionados com sucesso ao inventário.");
    }


    /**
     * Cria e configura os cartões e adiciona-os ao inventário
     * 
     * @param inventario onde colocoar os cartões
     * @return 
     */
    private static void criarCartoes(Inventario inventario) {
    // Lista para armazenar os cartões
    List<Cartao> cartoes = new ArrayList<>();

    // Criar e adicionar cartões à lista
    Cartao cartao1 = new Cartao("10101");
    Cartao cartao2 = new Cartao("20202");
    Cartao cartao3 = new Cartao("30303");
    
    cartoes.add(cartao1);
    cartoes.add(cartao2);
    cartoes.add(cartao3);

    //aadicionar saldo nos cartoes:
     cartao2.adicionarSaldo(250l);
     cartao3.adicionarSaldo(58l);

    // Adicionar os cartões ao inventário
    inventario.setCartoes(cartoes);
    System.out.println("Cartões criados e adicionados ao inventário com sucesso.");
  
    }    

}
