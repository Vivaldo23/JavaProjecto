package comercio;
import java.util.function.LongFunction;



/**
 * Armazena a informação de um produto, como o código de barras, a marca, o
 * modelo e o preço atual.
 */
public class ProdutoInfo {
   private final String codigoBarras;
   private final String  marcas;
   private final String modelo;
   private Long precoAtual;

    
   public ProdutoInfo(String codigoBarras, String marcas, String modelo, Long precoAtual) {
    this.codigoBarras = checkCodigoBarras(codigoBarras);
    this.marcas = checkMarcas(marcas);
    this.modelo = checkModelos(modelo);
    this.precoAtual = checkPrecoAtual(precoAtual);
   }


   public String getCodigoBarras() {
    return codigoBarras;
   }


   public String getMarcas() {
    return marcas;
   }


   public String getModelo() {
    return modelo;
   }

   public Long getPrecoAtual(){
    return precoAtual;
   }
/*  
public String toString() {
    return "ProdutoInfo [codigoBarras = " + codigoBarras + ", marca = " + marcas + ", modelo = " + modelo + ", precoAtual = "
            + precoAtual + "]";
}*/

 public String checkCodigoBarras(String codigoBarras){
    if (codigoBarras ==  null ||codigoBarras.isBlank())
    throw new IllegalArgumentException("Número de id não pode ser zero ou vázio");
return codigoBarras;
 }

 
 public String checkMarcas(String marcas){
    if (marcas ==  null ||marcas.isBlank())
    throw new IllegalArgumentException("Não pode ser zero ou vázio");
return marcas;
 }

 
 public String checkModelos(String modelos){
    if (modelos ==  null ||modelos.isBlank())
    throw new IllegalArgumentException("Não pode ser zero ou vázio");
return modelos;
 }

 public Long checkPrecoAtual(Long precoAtual){
    if (precoAtual < 0 )
    throw new IllegalArgumentException(" O valor não pode ser  zero ou negativo");

return precoAtual;
 }

//--------------------------------------------------------------------------------------------------------------
  //metodoo que faz a alterção do preço:
 public void atualizarPreco(Long novoPreco) {
    if (novoPreco >= 0) {
        this.precoAtual = novoPreco;     
    }else{
        throw new IllegalArgumentException("O preço deve ser maior ou igual a zero.");
    }
   }

   

}
