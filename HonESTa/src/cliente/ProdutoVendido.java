package cliente;

import comercio.ProdutoInfo;

/**
 * Representa um produto vendido numa compra. Atenção, esta classe não contém a
 * informação sobre o produto propriamente dito (para isso usa um ProdutoInfo),
 * mas sim sobre as condições de venda desse produto, nomeadamente o preço usado
 * na altura e o desconto.
 */
public class ProdutoVendido {
    private  final ProdutoInfo produtoInfo;
    private  final long precoVenda;                    // atributos
    private long descontoAplicado;

    public ProdutoVendido(ProdutoInfo produtoInfo, long precoVendido) {   //contrutor
        this.produtoInfo = produtoInfo;
        this.precoVenda = checkPrecoVendido(precoVendido);
        this.descontoAplicado = checkDescontoAplicado(descontoAplicado);
    }

    //gettes e setter:
    public ProdutoInfo getProdutoInfo() {
        return produtoInfo;
    }


    public long getPrecoVenda() {
        return precoVenda;
    }


    public long getDescontoAplicado() {
        return descontoAplicado;
    }

// metodos de validação: 
    private long checkPrecoVendido(long precoVendido){
        if (precoVendido >= 0) {
            return  precoVendido;   
        }else{
            throw new IllegalArgumentException("Preço deve ser um valor positivo.");
        }

    }

    private long checkDescontoAplicado(long descontoAplicado){
        if ( descontoAplicado < 0 || descontoAplicado > 100) 
        throw new IllegalArgumentException("Desconto deve estar entre 0% e 100%");
        return descontoAplicado;
    }

    
// metodo de toString:
/*     @Override
    public String toString() {
        return "ProdutoVendido [produtoInfo = " + produtoInfo + ", precoVendido = " + precoVenda + ", descontoAplicado = "
                + descontoAplicado + "]";
    }
*/

    //Metodos membros:
    public void AtualizarDesconto(long novoDesconto) {
        if (novoDesconto >= 0 &&  novoDesconto <= 100) {  
            this.descontoAplicado = novoDesconto;   
        }else{
            throw new IllegalArgumentException("Desconto deve estar entre 0% e 100%");
        }
       
    }

    public  long calcularPrecoFinal(){
        return this.precoVenda - (1 * (descontoAplicado/100));
    }

}