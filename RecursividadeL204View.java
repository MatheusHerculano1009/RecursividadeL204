//4. Faça uma função recursiva que receba um número inteiro positivo ímpar N e retorne o fatorial duplo
//desse número (A entrada deve ser validada fora da função recursiva). O fatorial duplo é definido como o
//produto de todos os números naturais ímpares de 1 até algum número natural ímpar N.

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL204Controller;

public class RecursividadeL204View {

	public static void main(String[] args) {
		
		RecursividadeL204Controller m = new RecursividadeL204Controller();
		int n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro, ímpar e positivo: "));
		while (n < 0 || n % 2 == 0) {
			JOptionPane.showMessageDialog(null, "Este valor não é válido!");
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro, ímpar e positivo: "));
		}
		JOptionPane.showMessageDialog(null, "O fatorial duplo de " +n+ " é igual a " +m.FatDuplo(n));

	}

}
