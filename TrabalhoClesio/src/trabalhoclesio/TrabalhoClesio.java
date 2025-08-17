package trabalhoclesio;

import javax.swing.JOptionPane;
import trabalhoclesio.models.Eletronico;
import trabalhoclesio.models.ItemVenda;
import trabalhoclesio.models.Livro;
import trabalhoclesio.models.Venda;

public class TrabalhoClesio {

    public static void main(String[] args) {
        
        //(int idProduto, String nome, float precoUnitario, int quantEstoque, int garantiaMeses, String voltagem)
        
        Livro livro1 = new Livro(1, "Harry Potter e o prisioneiro de Azkaban", (float) 45.90, 100, "J.K. Rowling", 415);
        Livro livro2 = new Livro(2, "A Besta", (float) 79.90, 15, "Hideki Mori", 245);
        Livro livro3 = new Livro(3, "O Inimigo do Mundo", (float) 119.90, 60, "Leonel Caldela", 350);
        Eletronico eletronico1 = new Eletronico(1,"Samsumg Galaxy Mini J1", (float) 499.90, 30, 12, "110v");
        Eletronico eletronico2 = new Eletronico(2,"Xbox 720 S", (float) 3.899, 360, 24, "220v");
        
        Venda venda1 = new Venda (1, "19/04/2025");
        venda1.addItem(new ItemVenda(eletronico2, 5));
        venda1.addItem(new ItemVenda(livro3, 3));
        venda1.addItem(new ItemVenda(eletronico1, 31));
        System.out.println(venda1);
        
        Venda venda2 = new Venda (2, "04/02/2025");
        venda2.addItem(new ItemVenda(livro1, 5));
        venda2.addItem(new ItemVenda(livro2, 3));
        venda2.addItem(new ItemVenda(eletronico1, 10));
        
        System.out.println(venda2);
        
        
    }
    
}
