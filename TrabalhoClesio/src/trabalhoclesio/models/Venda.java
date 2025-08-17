
package trabalhoclesio.models;

import java.util.ArrayList;

public class Venda {
    private int idVenda;
    private String data;
    private ArrayList <ItemVenda> listaItens;
    private String status;
    
    public Venda (int idVenda, String data){
        this.idVenda = idVenda;
        this.data = data;
        this.status = "Pendente";
        this.listaItens  = new ArrayList<>();
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public void addItem(ItemVenda item){
        if (item.getProduto().atualizarEstoque(item.getQuant())){
            listaItens.add(item);
        }else {
            System.out.println("Estoque insuficiente.");
        }
    }
    
    public void removeItem (){
        if (!listaItens.isEmpty()){
            listaItens.remove(listaItens.size()-1);
        } else {
            System.out.println("Erro. Não existem itens.");
        }
    }
    
    public float calcularTotalVenda(){
        float total = 0;
        for(ItemVenda item : listaItens){
            total += item.calcularTotalItem();
        }
        return total;
    }
    
    public float calcularTotalVendaComDesc(){
        float total = 0;
        for(ItemVenda item : listaItens){
            total += item.calcularTotalItemComDesc();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Venda{" + "idVenda=" + idVenda + ", data=" + data + ", listaItens=" + listaItens + ", status=" + status +
                ", total=" + calcularTotalVenda() + ", total com desconto=" + calcularTotalVendaComDesc() + '}';
    }
    
    
    
}
