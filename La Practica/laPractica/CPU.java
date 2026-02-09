package laPractica;

import java.util.Random;
import java.util.Scanner;

public class CPU extends Jugador {

	public CPU(String nombre, int puntuacion) {
		super(nombre, puntuacion, eshumano);
		eshumano = false;
	}

	/**
	 * Metodo de la CPU para responder las preguntas de mate
	 * 
	 * @param pregunta es la pregunta de mate que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuesta de la CPU que es siempre correcta
	 */
	@Override
	public int responderMate(PreguntasMate pregunta, Scanner teclado) {
		int respuesta = pregunta.getRespuesta();
		return respuesta;
	}

	/**
	 * Metodo de la CPU para responder las preguntas de Lengua
	 * 
	 * @param pregunta es la pregunta de Lengua que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuestaCPU de la CPU que es siempre incorrecta
	 */
	@Override
	public String responderLengua(PreguntasLengua pregunta, Scanner teclado) {
		String respuestaCPU = "ifdhvdivfnoeicjqeurfvne";
		return respuestaCPU;
	}

	/**
	 * Metodo de la CPU para responder las preguntas de ingles
	 * 
	 * @param pregunta es la pregunta de ingles que esta actualmente en juego
	 * @param teclado  es para que el humano pueda responder
	 * @return respuesta de la CPU que es siempre al azar
	 */
	@Override
	public char responderIngles(PreguntasIngles pregunta, Scanner teclado) {
		Random rand = new Random();
		int numeroAleatorio = rand.nextInt(4) + 1;
		char respuesta = 0;
		if (numeroAleatorio == 1) {
			respuesta = 'A';
		} else {
			if (numeroAleatorio == 2) {
				respuesta = 'B';
			} else {
				if (numeroAleatorio == 3) {
					respuesta = 'C';
				} else {
					respuesta = 'D';
				}

			}

		}
		return respuesta;
	}

}
