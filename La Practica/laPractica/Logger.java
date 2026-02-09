package laPractica;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Logger {

	private static final Path LOG_PATH = Path.of("La Practica", "salida.log");
	private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("dd/MM/yyyy");
	private static final SimpleDateFormat TIME_FORMAT = new SimpleDateFormat("HH:mm:ss");
	private static final SimpleDateFormat FILE_DATE_FORMAT = new SimpleDateFormat("yyyyMMdd");

	/**
	 * Metodo con el que se añaden al salida.log las lineas de texto añadiendo fecha
	 * y hora
	 * 
	 * @param message es el mensaje de texto que debe escribir el log
	 * 
	 * 
	 */
	public static void log(String message) {
		try {
			File logFile = LOG_PATH.toFile();
			if (!logFile.exists()) {
				logFile.getParentFile().mkdirs();
				logFile.createNewFile();
			} else if (shouldRotateLog(logFile)) {
				rotateLog(logFile);
			}

			try (FileWriter writer = new FileWriter(logFile, true)) {
				String date = DATE_FORMAT.format(new Date());
				String time = TIME_FORMAT.format(new Date());
				writer.write("[" + date + "][" + time + "]: " + message + System.lineSeparator());
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Metodo que se usa en el metodo log anterior para saber si se debe crear un
	 * nuevo fichero o no es necesario
	 * 
	 * @param logFile el fichero de salida.log actual
	 * @return false cuando no es necesario cambiarlo
	 * @return !lastDate.equals(currentDate) cuando si es necesario cambiarlo
	 * @throws IOException cuando da error
	 */
	private static boolean shouldRotateLog(File logFile) throws IOException {
		String lastLine = getLastLine(logFile);
		if (lastLine == null || lastLine.isEmpty()) {
			return false;
		}
		String lastDate = lastLine.substring(1, 11);
		String currentDate = DATE_FORMAT.format(new Date());
		return !lastDate.equals(currentDate);
	}

	/**
	 * Metodo que se usa en el metodo log para rotar el fichero log al del dia
	 * actual
	 * 
	 * @param logFile el fichero de salida.log actual
	 * 
	 * @throws IOException cuando da error
	 */
	private static void rotateLog(File logFile) throws IOException {
		String newFileName = "salida_" + FILE_DATE_FORMAT.format(new Date()) + ".log";
		Path newFilePath = logFile.toPath().resolveSibling(newFileName);
		Files.move(logFile.toPath(), newFilePath);
		logFile.createNewFile();
	}

	/**
	 * Metodo para obtener la ultima linea del fichero salida.log
	 * 
	 * @param file para leer todas las lineas del fichero
	 * 
	 * @throws IOException cuando da error
	 * @return lines.isEmpty() ? "" : lines.get(lines.size() - 1) La última línea
	 *         del archivo, o una cadena vacía si el archivo está vacío.
	 */
	private static String getLastLine(File file) throws IOException {
		List<String> lines = Files.readAllLines(file.toPath());
		return lines.isEmpty() ? "" : lines.get(lines.size() - 1);
	}

	/**
	 * Metodo que se llama en el main para añadir un jugador al log
	 * 
	 * @param nombreJugador es el nombre del jugador que se ha añadido
	 * 
	 * 
	 */
	public static void logJugadorAñadido(String nombreJugador) {
		log("Jugador añadido " + nombreJugador);
	}

	/**
	 * Metodo que se llama en el main para eliminar un jugador y que se registre en
	 * el log
	 * 
	 * @param nombreJugador es el nombre del jugador eliminado
	 * 
	 * 
	 */
	public static void logJugadorEliminado(String nombreJugador) {
		log("Jugador eliminado " + nombreJugador);
	}

	/**
	 * Metodo que se llama para escribir en el log el arranque de una partida
	 * 
	 * @param jugadoresHumanos la cantidad de humanos que hay en la partida
	 * @param jugadoresCPU     la cantidad de bots que hay en la partida
	 * 
	 */
	public static void logInicioPartida(int jugadoresHumanos, int jugadoresCPU) {
		log("Inicio de partida con " + jugadoresHumanos + " jugadores humanos, " + jugadoresCPU + " jugadores de CPU");
	}

	/**
	 * Metodo que se llama para escribir en el log el final y el ganador de una
	 * partida
	 * 
	 * @param jugadores     la cantidad de humanos que hay en la partida
	 * @param nombreGanador el nombre del ganador de la partida
	 * 
	 */
	public static void logFinPartida(int jugadores, String nombreGanador) {

		log("Fin de partida con " + jugadores + " jugadores. Ganador ha sido " + nombreGanador);

	}

}