package calculator_mdn;

public class CalculatorModel {

	
	private double primeiroNumero;
	private double segundoNumero;
	private String operadorAtual;
	public CalculatorModel() {
		primeiroNumero = 0;
		segundoNumero = 0;
		operadorAtual = "";
	}
	public void definirPrimeiroNumero(double valor) {
		primeiroNumero = valor;
	}
	public void definirSegundo(double valor) {
		segundoNumero = valor;
	}
	
	public void definirOperador(String op) {
		operadorAtual = op;
	}
	public String getOperador() {
	    return operadorAtual;
	}
	public void limpar() {
		primeiroNumero = 0;
		segundoNumero = 0;
		operadorAtual = "";
	}
	public double calcular() throws ArithmeticException {
		double resultado = 0;
		switch(operadorAtual) {
		case "+":
		 resultado = primeiroNumero + segundoNumero;
		 break;
		case "-":
			resultado = primeiroNumero - segundoNumero;
			break;
		case "x":
			resultado = primeiroNumero * segundoNumero;
			break;
		case "/" :
			if(segundoNumero == 0) {
				throw new ArithmeticException("Divisao por zero");
			}
			resultado = primeiroNumero / segundoNumero;
			break;
			default: 
				resultado = segundoNumero;
			
		}
		return resultado;
	}
}

