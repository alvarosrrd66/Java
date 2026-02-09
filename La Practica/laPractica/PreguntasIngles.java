package laPractica;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PreguntasIngles extends Preguntas {

	private String question;
	private String correcta;
	private List<String> opciones;

	public PreguntasIngles() {

		super("tipo");
		tipo = "Ingles";
		this.question = "";
		this.correcta = "";
		this.opciones = new ArrayList<>();
	}

	public String getCorrecta() {
		return correcta;
	}

	/**
	 * Metodo que muestra una nueva pregunta al usuario y guarda sus valores en las
	 * variables
	 */
	public void mostrarPreguntas() {
		Path ingles = Path.of("La Practica", "ingles.txt");
		try {
			List<String> lineas = Files.readAllLines(ingles);
			Random aleatorio = new Random();
			int tamañolineas = aleatorio.nextInt(lineas.size() / 5);
			question = lineas.get(tamañolineas * 5);
			correcta = lineas.get(tamañolineas * 5 + 1);
			opciones.addAll(lineas.subList(tamañolineas * 5 + 2, (tamañolineas + 1) * 5));
			opciones.add(correcta);

			Collections.shuffle(opciones);
			System.out.println(question);
			char letra = 'A';
			for (String respuesta : opciones) {

				System.out.println(letra + ") " + respuesta);
				letra++;
			}
		} catch (

		IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * Metodo que se encarga de comprobar cual es la respuesta correcta una vez
	 * estan desordenadas
	 */
	public char comprobarRespuesta() {
		char opcion = 'A';
		char opcionCorrecta = '0';
		for (String respuestas : opciones) {
			if (respuestas == correcta) {
				opcionCorrecta = opcion;

			}
			opcion++;
		}
		return opcionCorrecta;
	}
}
