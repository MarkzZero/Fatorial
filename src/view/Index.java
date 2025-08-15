package view;
import javax.swing.JOptionPane;

import controller.indexController;
public class Index {

	public static void main(String[] args) {
		indexController index =  new indexController(); 
		int n = Integer.parseInt(JOptionPane.showInputDialog("Insira a base: ")); 
		int exp = Integer.parseInt(JOptionPane.showInputDialog("Insira o expoente: "));
		
		while(n > 12 || exp > 12) {
			n = Integer.parseInt(JOptionPane.showInputDialog("Base inválida! Insira novamente: ")); 
			exp = Integer.parseInt(JOptionPane.showInputDialog("Expoente inválido! Insira novamente: "));
		}
		
		
		System.out.println(index.fatorial(n, exp));
	}

}
