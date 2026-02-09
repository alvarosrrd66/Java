package laPractica;

import java.util.Scanner;

public class Humano extends Jugador {

	public Humano(String nombre, int puntuacion) {
		super(nombre, puntuacion, eshumano);
		eshumano = true;
	}

	/**
	 * Metodo de los humanos para responder las preguntas de mate
	 * 
	 * @param pregunta es la pregunta de mate que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuesta que el humano ha dado, si no es un entero siempre fallara
	 */
	@Override
	public int responderMate(PreguntasMate pregunta, Scanner teclado) {
		int respuesta = 949857375;
		if (teclado.hasNextInt()) {
			respuesta = teclado.nextInt();

		}
		teclado.nextLine();
		return respuesta;
	}

	/**
	 * Metodo de los humanos para responder las preguntas de lengua
	 * 
	 * @param pregunta es la pregunta de lengua que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuesta que el humano ha dado
	 */
	@Override
	public String responderLengua(PreguntasLengua pregunta, Scanner teclado) {
		String respuesta = teclado.nextLine();

		return respuesta;
	}

	/**
	 * Metodo de los humanos para responder las preguntas de ingles
	 * 
	 * @param pregunta es la pregunta de ingles que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuesta que el humano ha dado, si hay mas de 1 caracter solo coge
	 *         el primero
	 */
	@Override
	public char responderIngles(PreguntasIngles pregunta, Scanner teclado) {
		char respuesta = teclado.next().charAt(0);
		teclado.nextLine();
		return Character.toUpperCase(respuesta);
	}

}
