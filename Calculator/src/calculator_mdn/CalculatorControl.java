package calculator_mdn;


import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import calculator_mdn.CalculatorModel;


public class CalculatorControl implements ActionListener{


	private final CalculatorModel modelo;
	private final CalculatorView visao;
	private boolean novoNumero = true;
	
	
	public CalculatorControl(CalculatorModel modelo, CalculatorView visao ) {
		this.modelo = modelo;
		this.visao = visao;
		visao.registrarControlador(this);
	}
	
	@Override
	public void actionPerformed(ActionEvent e) {
		String textoBotao = e.getActionCommand();
		if(textoBotao.matches("[0-9]")) {
			if(visao.lerVisor().equals("0")|| novoNumero) {
				visao.atualizarVisor(textoBotao);
			}else {
				visao.atualizarVisor(visao.lerVisor()+ textoBotao);
			}
			
			novoNumero = false;
			return;
		}
		if(textoBotao.equals(",")) {
			if(!visao.lerVisor().contains(",")) {
				visao.atualizarVisor(visao.lerVisor() + ",");
			}
			return;
		}
		if(textoBotao.equals("C")) {
			modelo.limpar();
			visao.atualizarVisor("0");
			novoNumero = true;
			return;
		}
		if(textoBotao.equals("CE")) {
			visao.atualizarVisor("0");
			novoNumero = true;
			return;
		}
		
		if(textoBotao.equals("<-")) {
			String atual = visao.lerVisor();
			if(atual.length() > 1) {
				visao.atualizarVisor(atual.substring(0, atual.length() - 1));
			} else {
				visao.atualizarVisor("0");
				novoNumero = true;
			}
			return;
		}
		  if (textoBotao.matches("[+\\-x/]")) {
	            double valor = Double.parseDouble(visao.lerVisor().replace(',', '.'));

	            if (!modelo.getOperador().isEmpty() && !novoNumero) {
	                modelo.definirSegundo(valor);
	                double resultado = modelo.calcular();
	                modelo.definirPrimeiroNumero(resultado);
	                visao.atualizarVisor(formatar(resultado));
	            } else {
	                modelo.definirPrimeiroNumero(valor);
	            }

	            modelo.definirOperador(textoBotao);
	            novoNumero = true;
	            return;
	        }

	      
	        if (textoBotao.equals("=")) {
	            double segundo = Double.parseDouble(visao.lerVisor().replace(',', '.'));
	            modelo.definirSegundo(segundo);

	            try {
	                double resultado = modelo.calcular();
	                visao.atualizarVisor(formatar(resultado));
	            } catch (ArithmeticException ex) {
	                visao.atualizarVisor("Erro");
	            }

	            novoNumero = true;
	            modelo.definirOperador("");
	        }
	    }

	    private String formatar(double valor) {
	        if (valor == (int) valor) {
	            return String.valueOf((int) valor);
	        }
	        return String.valueOf(valor).replace('.', ',');
	    }

}
