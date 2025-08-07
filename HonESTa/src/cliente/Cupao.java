package cliente;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Classe que representa um cupão emitido pela cadeia de lojas HonESta. Este
 * cupão pode ser associado a um ou mais cartões de fidelização. Cada cupão dá
 * direito a um desconto (em cartão) na compra dos produtos que abrange.
 */
public class Cupao {
   
    private final String numeroId; // Número de identificação (imutável)
    private final long desconto; 
    private final String descricao; 
    private final LocalDate dataFimValidade; // Prazo de validade
    private final LocalDate dataInicioValidade;
    private final List<String> produtosAbrangidos; // Lista de produtos abrangidos pelo cupão
    private boolean ativado;
    


    public Cupao(String numeroId, long desconto, String descricao,long  inicioValidade,long fimValidade, List<String> produtosAbrangidos) {
        this.numeroId =checkNumeroInd(numeroId);
        this.desconto = desconto;
        this.descricao =  descricao;

        //calcula automaticamente as datas de inicio e de expiração do cupão;
        this.dataInicioValidade = LocalDate.now().plusDays(inicioValidade);
        this.dataFimValidade = dataInicioValidade.plusDays(fimValidade);
        this.produtosAbrangidos = new ArrayList<>(produtosAbrangidos);   // iniciliza a lista com os  produto fornecidos;
    }
    

    public String getNumeroId() {
        return numeroId;
    }


    public long getDesconto() {
        return desconto ;
    }


    public String getDescricao() {
        return descricao;
    }


    public LocalDate getDataFimValidade() {
        return dataFimValidade;
    }

    

    public LocalDate getDataInicio() {
        return dataInicioValidade;
    }


    public List<String> getProdutosAbrangidos() {
        return Collections.unmodifiableList(produtosAbrangidos); // retorna uma lista imutavel;
    }

    private String checkNumeroInd(String numeroId){
        if (numeroId ==  null ||numeroId.isBlank())
        throw new IllegalArgumentException("Número de id não pode ser zero ou vázio");
    return numeroId;
    }

    private long checkDesconto(long desconto){
        if (desconto <  0 || desconto > 100) 
            throw new IllegalArgumentException("O desconto deve estar entra 0 e 100");
            return desconto;
    }

    private String checkDescricao(String descricao){
        if (descricao == null || descricao.isBlank()) 
            throw new IllegalArgumentException("A descricção não pode ser nula ou vazia.");
            return descricao;
         
    }
    private LocalDate checkDatavalidade(LocalDate dataValidade){
     if (dataValidade == null || LocalDate.now().isAfter(dataValidade))
     throw new IllegalArgumentException(" Data de validade deve ser uma data Presente  ou data futura.");
     return dataValidade;
    }
    private List<String> checkListaProduto(List<String> produtos){
        if (produtos == null || produtos.isEmpty())
        throw new IllegalArgumentException("Lista de  produtos não pode ser nulos  ou vazio.  "); 
        return produtos;
    }

/* 
    public String toString() {
        return "Cupao [numeroId = " + numeroId + ", desconto = " + desconto + ", descricao = " + descricao + ", dataValidade = "
                + dataFimValidade + ", produtos = " + produtosAbrangidos + "]";
    }
*/
//------------------------------------------------------------------------------------------------------



    /**
     * Indica se o cupão está válido no dia de hoje, isto é, se o dia de hoje está
     * dentro do prazo de utilização.
     * 
     * @return true se está dentro do prazo de utilização
     */

    public boolean estaValido() {
        // verificar se cupao ainda está valido,baseado na dat atual;
        LocalDate hoje = LocalDate.now();                                                                                                           //verifica se data hoje e exatamenre o dia que comeca;  
        // verifica se a data de hj esta dentro de prazo de validade:                                                                              //garante que a validade comecou ante ou extamente hoje 
        return (hoje.isEqual(dataInicioValidade) || hoje.isAfter(dataInicioValidade)) && hoje.isBefore(dataFimValidade.plusDays(1));    //verifica se hoje está antes ou no último dia de validade.
    }


/**
     * Indica se o cupão está válido num dado dia, isto é, se esse dia está dentro
     * do prazo de utilização.
     * 
     * @param data dia em que se pretende verificar se o cupão está válido
     * @return true se a data está dentro do prazo de utilização
     */

    public boolean estaValido(LocalDate data) {      // anaslisa as datas futuros:
        // TODO implementar este método
        // verificar se a data de validadae já passou
        if (dataFimValidade == null) {
            return false;          //caso a validade não esteja definida ,consideramos inválidos;           
        }
        //verifica se a data esta dentro do prazo de validade;
        return !data.isAfter(dataFimValidade);
    }


/**
     * Aplica o cupão de desconto a um cartão e a uma venda. Se a venda contiver
     * algum dos produtos abrangidos pelo cupão, este é dado como tendo sido
     * aplicado. Se for aplicado deve ser removido do cartão.
     * 
     * @param c o cartão a ser usado na venda
     * @param v a venda a ser processada
     * @return true se o cupão foi aplicado na venda
     */

    public boolean aplicar(Cartao c, Venda v) {
 
    // Variável para rastrear se o cupão foi aplicado
    boolean cupaoAplicado = false;

    // Verificar os produtos vendidos na venda
    for (ProdutoVendido produto : v.getProdutoVendidos()) {
        // Verificar se o cupão pode ser aplicado ao produto
        if (this.ehValidoParaProduto(produto)) {
            // Aplicar o desconto no produto e acumular saldo no cartão
            aplicar(c, produto);
            // Marcar que o cupão foi aplicado
            cupaoAplicado = true;
        }
    }

    // Remover o cupão do cartão se ele foi aplicado
    if (cupaoAplicado) {
        c.usarCupao(this); // Remove o cupão do cartão
    }

    // Retornar true se o cupão foi aplicado a algum produto
    return cupaoAplicado;
}
    
    

/**
     * Indica se o produto indicado é abrangido pelo cupão. O produto é abrangido
     * pelo cupão se fizer parte da lista dos produtos e não tiver já sido aplicado
     * ao produto um desconto maior do que o dado pelo cupão.
     * 
     * @param p o produto a testar
     * @return true, se o produto é abrangido pela cupão
     */

    public boolean abrange(ProdutoVendido p) {
        // TODO implementar este método
        if (produtosAbrangidos.contains(p.getProdutoInfo().getCodigoBarras())) { // verifica se o produo esta na lista de cupao
             // verifica se o desconto atual é menor que desconto do cupão
                return  ehValidoParaProduto(p);   // produto abrangido pelo cupão;
        }
        return false;// produto não abrangido pelo cupão;
    }

    

/**
     * Método auxiliar para aplicar o cupão a um produto.
     * 
     * @param c o cartão onde acumular o saldo
     * @param p o produto a ser usado
     */

    private void aplicar(Cartao c, ProdutoVendido p) {
        // TODO implementar este método
        if (this.abrange(p)) {    // verifica se o cupão é válido para o produto
            long descontoAplicado = p.getPrecoVenda() *(this.desconto/ 100); // Calcula o valor de desconto 
            c.acumularSaldo(descontoAplicado); //Acumula descont comi saldo na cartão 
            p.AtualizarDesconto(this.desconto);   // aplica o  desconto ao produto  ;
        }else{
            throw new IllegalStateException("o cupão não válido para  este produto");
        }
    }

//------------------------------------------------------------------------------------------------------
    public boolean ehValidoParaProduto(ProdutoVendido produto) {
        // TODO Auto-generated method stub
        if (produtosAbrangidos.contains(produto.getProdutoInfo().getCodigoBarras())) {        //verifica se produto está na lista de produtos abrangidos pelo cupão;
            if (this.desconto > produto.getDescontoAplicado() ) { // verifica se o desconto atual é menor que desconto do cupão
                return true;   // cupão é valido para o produto;
            }
        }
        return false;//caso contrário não é valido;
    }


    public void setAtivado(boolean ativado) {
       this.ativado = ativado;
    }

    public boolean estaAtivado(){
        return ativado;
    }
    

}

