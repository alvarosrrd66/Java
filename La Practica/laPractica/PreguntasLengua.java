package laPractica;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PreguntasLengua extends Preguntas {

	private String palabra;
	private String palabraParcial;

	public PreguntasLengua() {
		super(tipo);
		tipo = "Lengua";
		try {
			elegirPalabraAleatoria();
			ocultarLetras();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	public String getPalabra() {
		return palabra;
	}

	public String getPalabraParcial() {
		return palabraParcial;
	}

	/**
	 * Metodo que elige una palabra al azar del diccionario.txt
	 * 
	 * @throws IOException cuando da error
	 */
	public void elegirPalabraAleatoria() throws IOException {
		Path diccionario = Path.of("La Practica", "diccionario.txt");
		List<String> palabras = Files.readAllLines(diccionario);

		Random random = new Random();
		palabra = palabras.get(random.nextInt(palabras.size()));
	}

	/**
	 * Metodo con el que se ocultan las letras correspondientes de la palabra al
	 * azar
	 */
	private void ocultarLetras() {
		int letrasOcultas = palabra.length() / 3;

		StringBuilder builder = new StringBuilder(palabra);

		List<Integer> indicesOcultar = generateIndicesOcultar(palabra.length(), letrasOcultas);

		for (int indice : indicesOcultar) {
			builder.setCharAt(indice, '*');
		}

		palabraParcial = builder.toString();
	}

	/**
	 * Metodo que genera una lista de índices aleatorios para ocultar letras en una
	 * palabra.
	 *
	 * @param longitudPalabra La longitud de la palabra original.
	 * @param letrasOcultas   El numero de letras que se desea ocultar.
	 * @return indices una lista de indices aleatorios para ocultar letras en la
	 *         palabra.
	 */
	private List<Integer> generateIndicesOcultar(int longitudPalabra, int letrasOcultas) {
		List<Integer> indices = new ArrayList<>();
		for (int i = 0; i < letrasOcultas; i++) {
			int indice = (int) (Math.random() * longitudPalabra);
			if (!indices.contains(indice)) {
				indices.add(indice);
			} else {
				i--;
			}
		}
		Collections.sort(indices);
		return indices;

	}
}
