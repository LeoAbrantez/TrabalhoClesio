/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabalhoclesio.models;


public class Produto {
    protected int idProduto;
    protected String nome;
    protected float precoUnitario;
    protected int quantEstoque;
    
    public Produto(int idProduto, String nome, float precoUnitario, int quantEstoque){
        this.idProduto = idProduto;
        this.nome = nome;
        this.precoUnitario = precoUnitario;
        this.quantEstoque = quantEstoque;
    }

    public int getIdProduto() {
        return idProduto;
    }

    public void setIdProduto(int idProduto) {
        this.idProduto = idProduto;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(float precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public int getQuantEstoque() {
        return quantEstoque;
    }

    public void setQuantEstoque(int quantEstoque) {
        this.quantEstoque = quantEstoque;
    }
    
    public float calcularValorEstoque (){       
        float total = 0;
        total = precoUnitario * quantEstoque;
        return total;
    }
     public boolean atualizarEstoque (int quant){
         
         if (quantEstoque >= quant){
             quantEstoque -= quant;
             return true;
         } else {
             return false;
         }  
     }
     
     public float precoComDesconto (){
         //precoUnitario * 0.95 tava dando erro, pois 0.95 é um valor double e precoUnitario é float.
         //então convertemos toda a conta para (float).
         return (float) (precoUnitario * 0.95);
     }

    @Override
    public String toString() {
        return "Produto{" + "idProduto=" + idProduto + 
                ", nome=" + nome + ", precoUnitario=" + precoUnitario + 
                ", quantEstoque=" + quantEstoque + '}';
    }
     
    
}
