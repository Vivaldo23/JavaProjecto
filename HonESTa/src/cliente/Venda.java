package cliente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;


/**
 * Classe responsável por armazenar os produtos vendidos numa venda. Tem a data
 * em que foi realizada, os produtos e os cupões aplicados.
 */
public class Venda {

    private  final LocalDate dataVenda;
    private  final List<ProdutoVendido> produtoVendidos;
    private  final List<Cupao> cupaoAplicados ;

 
    public Venda(List<ProdutoVendido> produtoVendidos, List<Cupao> cupaoAplicados) {
        this.dataVenda = LocalDate.now();   // define a data de venda;
        this.produtoVendidos = produtoVendidos; // defini lista de produtos
        this.cupaoAplicados = cupaoAplicados;// defini os cupões da venda 
    }


    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public List<ProdutoVendido> getProdutoVendidos() {
        return produtoVendidos;
    }
    public List<Cupao> getCupaoAplicados() {
        return cupaoAplicados;
    }

    private List<ProdutoVendido> checkListaProdutos(List<ProdutoVendido> produto){
        if (produto == null || produto.isEmpty())
        throw new IllegalArgumentException("Lista de  produtos não pode ser nulos  ou vazio.  "); 
        return produto;
    }

    private List<Cupao> checkListCupaoAplicado(List<Cupao> cupaoAplicados){
        if (cupaoAplicados == null || cupaoAplicados.isEmpty())
        throw new IllegalArgumentException("Lista de  cupao  não pode ser nulos  ou vazio.  "); 
        return cupaoAplicados;
    }
 /* 
    @Override
    public String toString() {
        return "Venda [dataVenda = " + dataVenda + ", produtoVendidos = " + produtoVendidos + ", cupaoAplicados = "
                + cupaoAplicados  + "\n Total:  € "+String.format("%.2f", calcularTotalVendas()) + "]";
    }*/

 // Metodo para aplicar cupao caso seja válido para os produtos vendidos
    public void aplicarCupao(Cupao cupao,ProdutoVendido produto ){
       if (produtoVendidos.contains(produto)) { // verifica se produto esta na lista de produtos vendidos
      this.cupaoAplicados.add(cupao); //adiciona cupao a lista de cupao aplicados.
       }
    }

 // Metodo para adicionar produtos vendidos na lista :
    public void adicionarProduto(ProdutoVendido produto){
        this.produtoVendidos.add(produto);
    }

    public long calcularTotalVendas() {
        long total = 0;
        for(ProdutoVendido p : produtoVendidos ){
            total += p.calcularPrecoFinal(); // soma o preco Final de cada produto ao total;
        }
        return total;  // Retornal total de vendas;
    }


    public boolean aplicarCupao(Cupao cupao) {
        if (cupao == null) {
            return false;      // nenhum cupao para aplicar 
        }
            for(ProdutoVendido produto : produtoVendidos ){                                  // verificar se o cupao é aplicavel aos produtos da venda
                if (cupao.getProdutosAbrangidos().contains(produto)) {
                    System.out.println("Cupão aplicado : "+ cupao.getNumeroId());
                    return true; // cupão aplicado com sucesso 
                }
            }                           
          System.out.println("Cupão não aplicável.");
          return false; // cupao nao pode ser aplicado;
      
    }

    public long usarSaldo(long saldoAcumulado) {
        // TODO Auto-generated method stub
        if (saldoAcumulado <= 0) {
            System.out.println("Saldo Insuficiente para uso.");
            return 0;
        }

        //defini o valor a ser usado:
        long valorParaUsar = 100;

        //verifica se o saldo acumulado é suficiente para  o valor pretendido;
        if (saldoAcumulado >= valorParaUsar) {
            saldoAcumulado -= valorParaUsar;
        System.out.println("Saldo usado : "+valorParaUsar);
        }else{
            // caso o saldo seja menor  do que o valor a ser usado;
            System.out.println("Saldo usado: "+saldoAcumulado);
            valorParaUsar = saldoAcumulado;
            saldoAcumulado = 0;
        }
        //exibe o saldo restante ápos operação
        System.out.println("Saldo restante : "+saldoAcumulado);
        return saldoAcumulado;    
    }
    
    public List<ProdutoVendido> getProduto() {
     return produtoVendidos ;  // Retorna um array de produtos vendidos;
    }
}
