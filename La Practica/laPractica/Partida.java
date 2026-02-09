package laPractica;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Partida {

	private int numJugadores;
	private final int maxJugadores;
	private int numPreguntas;
	private ArrayList<Jugador> jugadoresPartida;
	private Path historico;
	private Path ranking;
	private ArrayList<Jugador> jugadoresRanking;

	public Partida(int numJugadores, int numPreguntas) {

		this.numJugadores = numJugadores;
		this.numPreguntas = numPreguntas;
		this.maxJugadores = 4;
		this.jugadoresPartida = new ArrayList<>();
		this.jugadoresRanking = new ArrayList<>();
		this.historico = Path.of("La Practica", "historico.txt");
		this.ranking = Path.of("La Practica", "ranking.txt");
	}

	public int getNumJugadores() {
		return numJugadores;
	}

	public void setNumJugadores(int numJugadores) {
		this.numJugadores = numJugadores;
	}

	public int getMaxJugadores() {
		return maxJugadores;
	}

	public int getNumPreguntas() {
		return numPreguntas;
	}

	public void setNumPreguntas(int numPreguntas) {
		this.numPreguntas = numPreguntas;
	}

	public ArrayList<Jugador> getJugadoresPartida() {
		return jugadoresPartida;
	}

	/**
	 * Metodo para añadir jugadores a la lista de jugadores de la partida actual
	 * 
	 * @param player jugador que se quiere añadir
	 */
	public void addJugadoresPartida(Jugador player) {
		if (jugadoresPartida.size() < 4) {
			jugadoresPartida.add(player);
		} else {

			System.out.println("Maximo Numero de Jugadores Alcanzado");
		}

	}

	/**
	 * Metodo que muestra los jugadores que hay actualmente en la partida
	 */
	public void mostrarJugadoresPartida() {
		System.out.println("Jugadores Registrados en la partida actual: ");
		for (Jugador jugador : jugadoresPartida) {
			System.out.println(jugador.getNombre());
		}
	}

	/**
	 * Metodo que ordena a los jugadores de la lista de jugadores automaticamente
	 * por puntuacion
	 */
	public void ordenarPorPuntuacion() {
		Collections.sort(jugadoresPartida);
	}

	/**
	 * Metodo con el que se sube una nueva linea de la partida al fichero historico
	 */
	public void guardarHistorico() {
		try {
			StringBuilder entrada = new StringBuilder();
			for (Jugador jugador : jugadoresPartida) {
				entrada.append(jugador.getNombre()).append(" ").append(jugador.getPuntuacion()).append(",");
			}
			entrada.deleteCharAt(entrada.length() - 1);
			entrada.append("\n");

			FileWriter writer = new FileWriter(historico.toFile(), true);
			writer.write(entrada.toString());
			writer.close();

		} catch (IOException e) {
			System.err.println("Error al guardar el historial de partida: " + e.getMessage());
		}
	}

	/**
	 * Metodo que muestra el historico actual de partidas
	 */
	public void mostrarHistorico() {
		try {
			List<String> lineas = Files.readAllLines(historico);
			System.out.println("Historial de partidas:");
			for (String linea : lineas) {
				System.out.println(linea);
			}
		} catch (IOException e) {
			System.err.println("Error al mostrar el historial de partida: " + e.getMessage());
		}
	}

	/**
	 * Metodo actualiza el ranking por posicion para que no aparezcan los jugadores
	 * sin ordenar por puntuacion
	 */
	public void actualizarRanking() {
		cargarRanking();
		for (Jugador jugador : jugadoresPartida) {
			if (jugador instanceof Humano) {
				agregarAlRanking(jugador);
			}
		}

		Collections.sort(jugadoresRanking);
		try {
			List<String> lineasRanking = new ArrayList<>();
			for (Jugador jugador : jugadoresRanking) {
				String linea = jugador.getNombre() + ": " + jugador.getPuntuacion();
				lineasRanking.add(linea);
			}
			Files.write(ranking, lineasRanking);

		} catch (IOException e) {
			System.err.println("Error al guardar el ranking en el archivo: " + e.getMessage());
		}
	}

	/**
	 * Metodo que lee todas las lineas de los jugadores que se encuentran en el
	 * ranking
	 */
	private void cargarRanking() {
		jugadoresRanking = new ArrayList<>();
		try {
			List<String> lineasRanking = Files.readAllLines(ranking);
			for (String linea : lineasRanking) {
				String[] partes = linea.split(": ");
				String nombre = partes[0];
				int puntuacion = Integer.parseInt(partes[1]);
				jugadoresRanking.add(new Humano(nombre, puntuacion));
			}
		} catch (IOException e) {
			System.err.println("Error al leer el ranking del archivo: " + e.getMessage());
		}
	}

	/**
	 * Metodo con el que se añade un jugador a la lista del ranking
	 * 
	 * @param jugador es el jugador que va a ser añadido
	 */
	private void agregarAlRanking(Jugador jugador) {
		for (Jugador j : jugadoresRanking) {
			if (j.getNombre().equals(jugador.getNombre())) {

				j.setPuntuacion(j.getPuntuacion() + jugador.getPuntuacion());
				return;
			}
		}

		jugadoresRanking.add(jugador);
	}

	/**
	 * Metodo que muestra el Ranking actual de jugadores
	 */
	public void mostrarRanking() {
		try {
			List<String> lineas = Files.readAllLines(ranking);
			System.out.println("Ranking de Jugadores Actual:");
			for (String linea : lineas) {
				System.out.println(linea);
			}
		} catch (IOException e) {
			System.err.println("Error al mostrar el Ranking: " + e.getMessage());
		}
	}
}
