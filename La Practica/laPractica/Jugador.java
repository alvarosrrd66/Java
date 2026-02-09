package laPractica;

import java.util.Scanner;

public abstract class Jugador implements Comparable<Jugador> {

	private String nombre;
	private int puntuacion;
	protected static boolean eshumano;

	public Jugador(String nombre, int puntuacion, boolean eshumano) {
		this.nombre = nombre;
		this.puntuacion = puntuacion;

	}

	public boolean isEshumano() {
		return eshumano;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getPuntuacion() {
		return puntuacion;
	}

	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}

	/**
	 * Metodo que se utiliza para comparar un jugador con otro y ordenarlo por
	 * puntuacion
	 * 
	 * @param otroJugador es el jugador al que le toca responder las preguntas
	 * 
	 * 
	 */
	@Override
	public int compareTo(Jugador otroJugador) {
		return Integer.compare(otroJugador.getPuntuacion(), this.puntuacion);
	}

	/**
	 * Metodo que usan los jugadores para responder las preguntas de mate
	 * 
	 * @param pregunta es la pregunta que toca responder al jugador
	 * @param teclado  para que el jugador pueda responder
	 * 
	 */
	public abstract int responderMate(PreguntasMate pregunta, Scanner teclado);

	/**
	 * Metodo que usan los jugadores para responder las preguntas de lengua
	 * 
	 * @param pregunta es la pregunta que toca responder al jugador
	 * @param teclado  para que el jugador pueda responder
	 * 
	 */
	public abstract String responderLengua(PreguntasLengua pregunta, Scanner teclado);

	/**
	 * Metodo que usan los jugadores para responder las preguntas de ingles
	 * 
	 * @param pregunta es la pregunta que toca responder al jugador
	 * @param teclado  para que el jugador pueda responder
	 * 
	 */
	public abstract char responderIngles(PreguntasIngles pregunta, Scanner teclado);
}
