package laPractica;

import java.util.Random;

public class PreguntasMate extends Preguntas {

	private String expresion;
	private int respuesta;

	public PreguntasMate() {
		super(tipo);
		tipo = "Mate";
		generarExpresion();
		calcularRespuesta();
	}

	public String getExpresion() {
		return expresion;
	}

	public int getRespuesta() {
		return respuesta;
	}

	/**
	 * Metodo que genera una expresion matematica de numeros y operadores
	 */
	private void generarExpresion() {
		Random random = new Random();
		int numOperandos = random.nextInt(5) + 4;

		StringBuilder builder = new StringBuilder();
		for (int i = 0; i < numOperandos; i++) {
			if (i > 0) {

				char[] operadores = { '+', '-', '*' };
				builder.append(' ').append(operadores[random.nextInt(3)]).append(' ');
			}

			builder.append(random.nextInt(11) + 2);
		}
		expresion = builder.toString();
	}

	/**
	 * Metodo que calcula la respuesta para la expresion del metodo anterior
	 */
	private void calcularRespuesta() {

		String[] partes = expresion.split(" ");

		char operador = '+';
		int resultado = 0;

		for (String parte : partes) {
			if (parte.equals("+") || parte.equals("-") || parte.equals("*")) {
				operador = parte.charAt(0);
			} else {
				int numero = Integer.parseInt(parte);
				switch (operador) {
				case '+':
					resultado += numero;
					break;
				case '-':
					resultado -= numero;
					break;
				case '*':
					resultado *= numero;
					break;
				}
			}
		}

		respuesta = resultado;
	}
}