package cliente;

import java.awt.event.FocusEvent.Cause;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import comercio.ProdutoInfo;


/**
 * Classe que representa um cartão de fidelização na cadeia de lojas HonESta.
 */
public class Cartao {
   
     private final String numeroCartao;
     private long saldoAcumulado;
     private List<Cupao> cupoesAtribuidos ; // Lista para armazenar cupoes atribuidos;
     private List<Cupao> cupoesAtivos;
     private static final  Long SALDO_INICIAL = (long) 0;
     private boolean ativo ;

     
       

    public Cartao(String numeroCartao) {
        this.numeroCartao = checkNumeroId(numeroCartao);
        this.saldoAcumulado = SALDO_INICIAL;
        this.ativo = false;
        this.cupoesAtribuidos = new ArrayList<>();
        this.cupoesAtivos = new ArrayList<>();

    }


    public String getNumeroIdentificacao() {
        return checkNumeroId(numeroCartao);
    }


    public long getSaldoAcumulado() {
        return saldoAcumulado;
    }


    public List<Cupao> getCupaoAtribuidos() {
        return  cupoesAtribuidos; // retorna uma copia de mapa
    }



    public List<Cupao> getCupaoAtivos() {
        return cupoesAtivos;
    }


    private String checkNumeroId(String numeroId){
        if (numeroId ==  null ||numeroId.isBlank())
        throw new IllegalArgumentException("Número de id não pode ser zero ou vázio");
    return numeroId;
    }

   /* 
    
   @Override
   public String toString() {
       return "Cartao [numeroCartao=" + numeroCartao + ", saldoAcumulado=" + saldoAcumulado + ", cupoes=" + cupoes
               + ", ativo=" + ativo + "]";
   }*/

 
 //------------------------------------------Metodo adicionais----------------------------------------------------------   
//-----------------------------------------------------------------------------------------------------
    public void adicionarCupao(Cupao cupao){
       if (cupao == null ){
          throw new IllegalArgumentException(" O Cupão não pode ser nulo.");
       }
       
      if(!cupoesAtribuidos.contains(cupao) ) {
             cupoesAtribuidos.add(cupao);   // adiciona o cupao ao mapa com chave;
       } else{
        throw new IllegalArgumentException("Cupão já está atribuidos.");
       }         
    }

   public void ativarCupao(){
    this.ativo = true;
   }


     
    /**
     * indica se um cartão está ativo. isto é, pronto a ser usado numa compra.
     * 
     * @return true se está ativo.
     */
    public boolean estaAtivo() {
        return ativo;
    }

   
/** 
    * Ativa os cupões selecionados. Não aceita cupões que não estejam na lista de
    * cupões atribuídos do cliente.
    *
    * @param ativos lista de cupões para ativar
    */

   public void ativar(List<Cupao> ativos) {
       if (ativos == null || ativos.isEmpty()) {
           throw new IllegalArgumentException("A lista de cupões para ativar não pode ser nula ou vazia.");
       }
   
       List<Cupao>cupoesAtivados = new ArrayList<>();
       for (Cupao cupao : ativos) {
           // Verifica se o cupão está na lista de atribuídos
           if (cupoesAtribuidos.contains(cupao)) {
               cupoesAtivados.add(cupao); // Move o cupão para os ativos
              // cupao.setAtivado(true);
               System.out.println("Cupao atibuidos ao cliente foi ativado."+cupao.getNumeroId());
           } else {
               System.out.println("Cupão não atribuidos ao cliente"+cupao.getNumeroId());
           }
       }

       // Verificar se algum cupão foi ativado após a validação
    if (cupoesAtivados.isEmpty()) {
        throw new IllegalArgumentException("Nenhum dos cupões selecionados está atribuído ao cliente.");
    }


        // Mensagem final indicando sucesso na ativação
        System.out.println("Cupões ativados com sucesso: " + cupoesAtivados.size());

   }
/**
     * Usar o cartão numa venda, se este estiver ativo. Se tiver cupões ativos estes
     * devem ser aplicados também. Os cupões usados na venda serão removidos. Os
     * cupões ativos mas não usados na venda, deixam de estar ativos, mas permanecem
     * associados ao cartão. No final do uso o cartão é automaticamente desativado.
     * 
     * @param v a venda onde usar o cartão
     * @throws IllegalStateException se o cartão não estiver ativo
     */
    public void usar(Venda v) {
        // TODO implementar este método
        if (!ativo) {
            throw new IllegalArgumentException("O cartão precisa de estar ativo para ser usado em uma venda.");         
    }

       long totalDesconto = 0;
       // aplica os cupões ativos na venda e remove os usados:
       List<Cupao> cupoesUsados = new ArrayList<>();
       for(Cupao cupao : cupoesAtivos){
        if (v.aplicarCupao(cupao)) {
            totalDesconto += cupao.getDesconto();
           cupoesUsados.add(cupao);// Adidiconar a lista de cupoes usados;
        }    
       }
       //remove os cupoes usados na lista de ativos;
         cupoesAtivos.removeAll(cupoesUsados);
       //Move os cupões não utilizados de ativos de volta  para  atribuidos;
       cupoesAtribuidos.removeAll(cupoesAtivos);
       cupoesAtivos.clear();
        // desative o cartão após o uso:
       ativo = false;
    }

/**
     * Retorna uma lista com os cupões disponíveis. Os cupões disponíveis são
     * aqueles que estão válidos no dia atual.
     * 
     * @return uma lista com os cupões disponíveis
     */
    public   List<Cupao> getCupoesDisponiveis(List<Cupao> todosCupoes) {
        // TODO implementar este método

        if (todosCupoes == null || todosCupoes.isEmpty()) {
        return Collections.emptyList(); // Retorna uma lista vazia se a entrada for nula ou vazia
       }
        LocalDate hoje = LocalDate.now();    //OBtem a data atual
        List<Cupao> cupoesDisponiveis = new ArrayList<>();//Armazena os cupoes válidos;

        for(Cupao cupao : todosCupoes){
            //verifica se o cupao esta dentro do periodo de validade
         if (cupao.getDataInicio().isBefore(hoje) || cupao.getDataInicio().isEqual(hoje)) {
            if (cupao.getDataFimValidade().isAfter(hoje)|| cupao.getDataFimValidade().isEqual(hoje)) {
                cupoesDisponiveis.add(cupao);
            }
           
         }
        }
        return cupoesDisponiveis; // retorna a listas de cupoes disponiveis;
     
    }

/**
     * Retorna uma lista com os cupões que estarão disponíveis no futuro, isto é,
     * cujo início é após o dia de hoje.
     * 
     * @return uma lista com os cupões que estarão disponíveis no futuro
     */
    public List<Cupao> getCupoesFuturos(List<Cupao> todosCupoes) {
        // TODO implementar este método
        LocalDate hoje = LocalDate.now();
         List<Cupao> cupoesFuturas = new ArrayList<>();

         for(Cupao cupao : todosCupoes){
            if (cupao.getDataInicio().isAfter(hoje)) {  // cupoes cujo o inicio  apos de hoje
                cupoesFuturas.add(cupao);        
            }
         }
         return cupoesFuturas; // retorna lista de cupoes futuras
    }


/**
     * Atualiza os cupões, removendo os que já passaram de validade
     */
    public void atualizarCupoes() {
        // TODO implementar este método
        LocalDate hoje = LocalDate.now();

        // Remover cupoes expirados dos atribuidos
        cupoesAtribuidos.removeIf(cupao ->cupao.getDataFimValidade().isBefore(hoje));

        //remover cupoes expirados dos ativos:
        cupoesAtivos.removeIf(cupao -> cupao.getDataFimValidade().isBefore(hoje));

        System.out.println("Cupões vencidos, removido com sucesso.");

        
    }    


    public void adicionarSaldo(Long valor) {
        if (valor > 0) {
            saldoAcumulado += valor;
        }
    }

/**
     * Usar o saldo do cartão. Deve garantir que o gasto não é maior que o saldo.
     * 
     * @param gasto o que retirar do saldo.
     */
    public void reduzirSaldo(long gasto) {
        if (gasto > 0) {                      // Verifica se o valor do gasto é positivo
            if (gasto <= saldoAcumulado) {   // Verifica se o saldo é suficiente para o gasto
                saldoAcumulado -= gasto;      // Reduz o saldo acumulado
            }else{
                throw new IllegalArgumentException("Saldo insuficiente.Gasto maior que o saldo disponível");    
        }
    }
    }

/**
     * Acumular saldo no cartão
     * 
     * @param valor valor a acumular no saldo
     */
    public void acumularSaldo(long valor) {
        if (valor > 0) {
            saldoAcumulado += valor;
            System.out.println("Saldo acumulado com sucesso: " + valor + " cêntimos.");
        }else{
            throw new IllegalArgumentException("O valor a acumular deve ser positivo."); // Exibe mensagem de erro para valores inválidos
        }
    }



public void registarTransacao(long totalVenda) {
        if (totalVenda <= 0) {
            throw new IllegalArgumentException("O valor da venda deve ser maior que zero.");
        }
        // Adiciona o valor da transacao ao historico de Cartão(se houver um sistema de registado)
        List<Long> historicoTransacoes = new ArrayList<>();
        historicoTransacoes.add(totalVenda);

        //atualiza saldo ou benificios de cartão aplicavel:
        reduzirSaldo(totalVenda);
        System.out.println("Transação registada."+precoToString(totalVenda));
}

private String precoToString(long totalVenda) {
 return String.format("%.2f", totalVenda/100.0);
}



public void usarCupao(Cupao cupao) {
  
    if (cupao == null) {
        throw new IllegalArgumentException("O cupão não pode ser nulo.");
    }
    // Verificar se o cupão está ativo
    if (!cupoesAtivos.contains(cupao)) {
        throw new IllegalStateException("O cupão não está na lista de ativos.");
    }

    // Remover o cupão dos ativos
    cupoesAtivos.remove(cupao);
    System.out.println("Cupão com ID " + cupao.getNumeroId() + " foi removido com sucesso.");
 }
}




 

