package calculator_mdn;

import javax.swing.SwingUtilities;


public class Main {

	public static void main(String[] args) {
		SwingUtilities.invokeLater(() -> {
			CalculatorModel modelo = new CalculatorModel();
			CalculatorView visao = new CalculatorView();
			new CalculatorControl(modelo, visao);
			visao.setVisible(true);
		});

	}

}
