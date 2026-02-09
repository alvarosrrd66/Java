package laPractica;

import java.util.Collections;
import java.util.Random;
import java.util.Scanner;

public class Juego {

	public static void main(String[] args) {
		System.out.println("*************************BIENVENIDO A SABER ES PODER*************************");
		Scanner teclado = new Scanner(System.in);
		int numJugadores;
		while (true) {
			System.out.print("Introduce el número de jugadores que van a jugar (Máximo 4): ");
			if (teclado.hasNextInt()) {
				numJugadores = teclado.nextInt();
				teclado.nextLine();

				if (numJugadores >= 1 && numJugadores <= 4) {
					break;
				} else {
					System.out.println("Por favor, introduce un número válido.");
				}
			} else {
				System.out.println("Por favor, introduce un número válido.");
				teclado.nextLine();
			}
		}

		Partida partida = new Partida(numJugadores, 0);

		int bots;
		while (true) {
			System.out.print("¿Cuantos Bots van a jugar? (0 - " + numJugadores + "): ");
			if (teclado.hasNextInt()) {
				bots = teclado.nextInt();
				teclado.nextLine();

				if (bots >= 0 && bots <= numJugadores) {
					break;
				} else {
					System.out.println("Por favor, introduce un número válido.");
				}
			} else {
				System.out.println("Por favor, introduce un número válido.");
				teclado.nextLine();
			}
		}
		if (bots > 0) {
			for (int j = 0; j < bots; j++) {
				CPU bot = new CPU("CPU" + (j + 1), 0);
				partida.addJugadoresPartida(bot);
				Logger.logJugadorAñadido(bot.getNombre());
			}
			System.out.println(bots + " Bots Añadidos a la Partida!");
			System.out.println();

		}

		String nombreJugador = null;

		if (bots != partida.getNumJugadores()) {
			for (int i = 0; i < partida.getNumJugadores() - bots; i++) {
				boolean nombreValido = false;

				do {
					System.out.print("Introduce el nombre del Jugador " + (i + 1) + ": ");
					nombreJugador = teclado.nextLine().trim();

					final String nombreJugadorFinal = nombreJugador;

					boolean nombreRepetido = partida.getJugadoresPartida().stream()
							.anyMatch(jugador -> jugador.getNombre().equalsIgnoreCase(nombreJugadorFinal));
					boolean contieneEspacios = nombreJugadorFinal.contains(" ");

					if (!nombreRepetido && !contieneEspacios) {
						nombreValido = true;
					} else {
						if (nombreRepetido) {
							System.out.println("El nombre ingresado ya está en uso. Introduce otro nombre.");
						}
						if (contieneEspacios) {
							System.out.println("El nombre no puede contener espacios. Introduce otro nombre.");
						}
					}
				} while (!nombreValido);

				Humano jug = new Humano(nombreJugador, 0);
				partida.addJugadoresPartida(jug);
				System.out.println("El jugador de nombre " + jug.getNombre() + " ha sido registrado!");
				System.out.println();
				Logger.logJugadorAñadido(jug.getNombre());
			}
		}

		int opcion = 0;
		do {
			menuPrincipal();
			if (teclado.hasNextInt()) {
				opcion = teclado.nextInt();
				switch (opcion) {
				case 1:
					opcionUno(teclado, partida);
					partida.actualizarRanking();
					partida.guardarHistorico();
					break;
				case 2:
					partida.mostrarRanking();
					break;
				case 3:
					partida.mostrarHistorico();
					break;
				case 4:
					opcion4(teclado, partida);

					break;
				case 5:
					System.out.println("Gracias Por Jugar! Hasta Pronto!!");
					break;

				default:
					System.out.println("Numero o Caracteres INVALIDOS, intentalo de nuevo");
					break;
				}
			} else {
				System.out.println("Introduce un numero valido Porfavor");
				teclado.nextLine();
			}

		} while (opcion != 5);

	}

	/**
	 * Metodo en el que se hace la gestion de los jugadores cuando pulsas 4 en el
	 * primer Switch
	 * 
	 * @param partida es la partida actual que almacena las listas de jugadores
	 * @param teclado se usa para volver a responder a este menu
	 * 
	 */
	public static void opcion4(Scanner teclado, Partida partida) {
		int opcionjugadores = 0;
		int cpunumero = 4;
		do {
			cpunumero++;
			System.out.println();
			System.out.println("1. Ver Jugadores: Muestra una lista de jugadores Registrados");
			System.out.println("2. Añadir Jugador: Permite añadir al sistema a un nuevo jugador");
			System.out.println("3. Eliminar Jugador: Permite eliminar a un jugador (o CPU) del sistema");
			System.out.println("4. Añadir CPU: Permite añadir al sistema una nueva CPU");
			System.out.println("5. Volver: vuelve al Menu principal");
			System.out.print("Que accion deseas hacer?: ");
			if (teclado.hasNextInt()) {
				opcionjugadores = teclado.nextInt();
			} else {
				opcionjugadores = 9;
			}

			teclado.nextLine();
			switch (opcionjugadores) {
			case 1:
				partida.mostrarJugadoresPartida();
				break;
			case 2:

				anyadirJugadorPartida4(teclado, partida);

				break;
			case 3:
				eliminarJugadorPartida4(teclado, partida);

				break;
			case 4:

				anyadirBot4(partida, cpunumero);
				break;
			case 5:

				break;

			default:
				System.out.println("Introduce un numero valido");
				teclado.nextLine();
				break;
			}
		} while (opcionjugadores != 5);
	}

	/**
	 * Metodo que sirve para añadir bots a la partida
	 * 
	 * @param partida   es la partida actual que almacena las listas de jugadores
	 * @param cpunumero es el numero que se le pone a la CPU en el nombre para que
	 *                  no se repita con ninguna ya existente
	 * 
	 */
	public static void anyadirBot4(Partida partida, int cpunumero) {
		if (partida.getJugadoresPartida().size() < 4) {
			CPU botanyadido = new CPU("CPU" + cpunumero, 0);
			partida.addJugadoresPartida(botanyadido);
			Logger.logJugadorAñadido(botanyadido.getNombre());
			System.out.println("Se ha añadido la: " + botanyadido.getNombre());
		} else {
			System.out.println("Numero maximo de Jugadores alcanzado, prueba a eliminar a 1");
		}
	}

	/**
	 * Metodo que sirve para eliminar jugadores de la partida
	 * 
	 * @param partida es la partida actual que almacena las listas de jugadores
	 * @param teclado sirve para que el jugador pueda escribir el nombre de la
	 *                persona que quiere eliminar
	 * 
	 */
	public static void eliminarJugadorPartida4(Scanner teclado, Partida partida) {
		System.out.println("Introduce el nombre del jugador que intentas borrar: ");
		String jugadorBorrado = teclado.nextLine();

		boolean jugadorEncontrado = false;

		for (int i = partida.getJugadoresPartida().size() - 1; i >= 0; i--) {
			Jugador jugador = partida.getJugadoresPartida().get(i);
			if (jugador.getNombre().equalsIgnoreCase(jugadorBorrado)) {

				partida.getJugadoresPartida().remove(i);
				jugadorEncontrado = true;
				break;
			}
		}

		if (jugadorEncontrado) {
			System.out.println("El jugador ha sido eliminado con éxito");
			Logger.logJugadorEliminado(jugadorBorrado);
		} else {
			System.out.println("No se ha encontrado el jugador y ninguno ha sido eliminado");
		}
	}

	/**
	 * Metodo que sirve para añadir jugadores a la partida
	 * 
	 * @param partida es la partida actual que almacena las listas de jugadores
	 * @param teclado sirve para que el jugador pueda escribir el nombre de la
	 *                persona que quiere añadir
	 * 
	 */
	public static void anyadirJugadorPartida4(Scanner teclado, Partida partida) {
		boolean hayCPU = false;
		Jugador jugadorCPU = null;

		for (Jugador jugador : partida.getJugadoresPartida()) {
			if (jugador instanceof CPU) {
				hayCPU = true;
				jugadorCPU = jugador;
				break;
			}
		}

		if (partida.getJugadoresPartida().size() == 4 && hayCPU) {

			partida.getJugadoresPartida().remove(jugadorCPU);

			System.out.print("Introduce el nombre del Jugador que deseas añadir: ");
			String nombreJugadorNuevo = teclado.nextLine().trim();

			boolean nombreRepetido = partida.getJugadoresPartida().stream()
					.anyMatch(jugador -> jugador.getNombre().equalsIgnoreCase(nombreJugadorNuevo));
			boolean contieneEspacios = nombreJugadorNuevo.contains(" ");

			if (nombreRepetido) {
				System.out.println("El nombre ingresado ya está en uso. Introduce otro nombre.");
			} else if (contieneEspacios) {
				System.out.println("El nombre no puede contener espacios. Introduce otro nombre.");
			} else {

				Humano jugadorNuevo = new Humano(nombreJugadorNuevo, 0);
				partida.addJugadoresPartida(jugadorNuevo);
				System.out.println("El jugador de nombre " + jugadorNuevo.getNombre() + " ha sido registrado!");
			}
		} else if (partida.getJugadoresPartida().size() < 4) {

			System.out.print("Introduce el nombre del Jugador que deseas añadir: ");
			String nombreJugadorNuevo = teclado.nextLine().trim();

			boolean nombreRepetido = partida.getJugadoresPartida().stream()
					.anyMatch(jugador -> jugador.getNombre().equalsIgnoreCase(nombreJugadorNuevo));
			boolean contieneEspacios = nombreJugadorNuevo.contains(" ");

			if (nombreRepetido) {
				System.out.println("El nombre ingresado ya está en uso. Introduce otro nombre.");
			} else if (contieneEspacios) {
				System.out.println("El nombre no puede contener espacios. Introduce otro nombre.");
			} else {

				Humano jugadorNuevo = new Humano(nombreJugadorNuevo, 0);
				partida.addJugadoresPartida(jugadorNuevo);
				Logger.logJugadorAñadido(jugadorNuevo.getNombre());
				System.out.println("El jugador de nombre " + jugadorNuevo.getNombre() + " ha sido registrado!");
			}
		} else {
			System.out.println("No se puede agregar un nuevo jugador. La partida ya tiene el máximo de jugadores.");
		}
	}

	/**
	 * Metodo que imprime el menu principal del juego
	 * 
	 */
	public static void menuPrincipal() {
		System.out.println("************************* MENU PRINCIPAL *************************");
		System.out.println("1. Jugar Partida: Permite jugar una nueva partida");
		System.out.println("2. Ranking: Muestra el ranking de los mejores jugadores");
		System.out.println("3. Historico: Muestra el historico de partidas");
		System.out.println("4. Jugadores: Accede a un submenu de gestion de jugadores");
		System.out.println("5. Salir: Termina el programa");
		System.out.print("Introduce el numero de una de las opciones: ");
	}

	/**
	 * Metodo al que llamamos cuando el jugador pulsa 1 en el primer Switch
	 * 
	 * @param partida es la partida actual que almacena las listas de jugadores
	 * @param teclado sirve para que el jugador pueda elegir el tamaño de la partida
	 * 
	 */
	public static void opcionUno(Scanner teclado, Partida partida) {
		System.out.println("Elige el tamaño de tu partida:");
		System.out.println();
		System.out.println("1. Partida Rapida: 3 Rondas de Preguntas");
		System.out.println("2. Partida Corta: 5 Rondas de Preguntas");
		System.out.println("3. Partida Normal: 10 Rondas de Preguntas");
		System.out.println("4. Partida Larga: 20 Rondas de Preguntas");
		System.out.println("Otra tecla: Vuelve al Menu principal");
		System.out.print("Elige que quieres hacer: ");
		int opPartida;
		if (teclado.hasNextInt()) {
			opPartida = teclado.nextInt();
		} else {
			opPartida = 9;
		}

		teclado.nextLine();
		switch (opPartida) {
		case 1:
			partida.setNumPreguntas(3);

			partidaIniciada(teclado, partida);

			break;
		case 2:
			partida.setNumPreguntas(5);
			partidaIniciada(teclado, partida);
			break;
		case 3:
			partida.setNumPreguntas(10);
			partidaIniciada(teclado, partida);
			break;
		case 4:
			partida.setNumPreguntas(20);
			partidaIniciada(teclado, partida);
			break;

		default:
			System.out.println("Regresando al menu principal");
			break;
		}
	}

	/**
	 * Metodo que inicia la partida
	 * 
	 * @param partida es la partida actual que almacena las listas de jugadores
	 * @param teclado sirve para que el jugador pueda escribir las respuestas a las
	 *                preguntas
	 * 
	 */
	public static void partidaIniciada(Scanner teclado, Partida partida) {
		int contadorhumano = 0;
		int bots = 0;
		for (Jugador jug : partida.getJugadoresPartida()) {
			jug.setPuntuacion(0);
			if (jug instanceof Humano) {
				contadorhumano = contadorhumano + 1;
			} else {
				bots = bots + 1;
			}

		}
		Logger.logInicioPartida(contadorhumano, bots);
		Collections.shuffle(partida.getJugadoresPartida());
		System.out.println("INICIO DE LA PARTIDA");
		for (int i = 0; i < partida.getNumPreguntas(); i++) {
			System.out.println("RONDA " + (i + 1));
			for (Jugador player : partida.getJugadoresPartida()) {
				System.out.println();
				System.out.println("Turno de " + player.getNombre());
				Random rand = new Random();
				int aleatorio = rand.nextInt(3) + 1;
				if (aleatorio == 1) {
					preguntasMateJugar(teclado, player);

				} else {
					if (aleatorio == 2) {
						preguntasLenguaJugar(teclado, player);
					} else {
						preguntasInglesJugar(teclado, player);
					}

				}
			}

		}
		System.out.println("FIN DE LA PARTIDA");
		System.out.println("RESULTADO DE LA PARTIDA:");
		partida.ordenarPorPuntuacion();
		Logger.logFinPartida(partida.getNumJugadores(), partida.getJugadoresPartida().get(0).getNombre());
		int posicion = 1;
		for (Jugador player : partida.getJugadoresPartida()) {

			System.out.println(posicion + "º) " + player.getNombre() + "----> " + player.getPuntuacion());
			posicion++;
		}

	}

	/**
	 * Metodo que muestra la pregunta en ingles que corresponda
	 * 
	 * @param player  es el jugador al que le toca responder las preguntas
	 * @param teclado sirve para que el jugador pueda escribir las respuestas a las
	 *                preguntas
	 * 
	 */
	public static void preguntasInglesJugar(Scanner teclado, Jugador player) {
		PreguntasIngles preguntaingles = new PreguntasIngles();
		System.out.println("Pregunta de " + preguntaingles.getTipo());
		preguntaingles.mostrarPreguntas();
		System.out.print("Introduce la letra de la respuesta correcta: ");
		char respuestaingles = player.responderIngles(preguntaingles, teclado);
		if (respuestaingles == preguntaingles.comprobarRespuesta()) {
			System.out.println("Respuesta Correcta!!!");
			player.setPuntuacion(player.getPuntuacion() + 1);
		} else {
			System.out.println("ERROR, Respuesta Incorrecta, La solucion era: " + preguntaingles.comprobarRespuesta()
					+ ") " + preguntaingles.getCorrecta());
		}
	}

	/**
	 * Metodo que muestra la pregunta de lengua que corresponda
	 * 
	 * @param player  es el jugador al que le toca responder las preguntas
	 * @param teclado sirve para que el jugador pueda escribir las respuestas a las
	 *                preguntas
	 * 
	 */
	public static void preguntasLenguaJugar(Scanner teclado, Jugador player) {
		PreguntasLengua preguntalengua = new PreguntasLengua();
		System.out.println("Pregunta de " + preguntalengua.getTipo());
		System.out.println("Adivina la palabra oculta: " + preguntalengua.getPalabraParcial());
		System.out.print("Cual crees que es la palabra oculta: ");
		String respuestalengua = player.responderLengua(preguntalengua, teclado);
		if (preguntalengua.getPalabra().equalsIgnoreCase(respuestalengua)) {
			System.out.println("Respuesta Correcta!!!");
			player.setPuntuacion(player.getPuntuacion() + 1);
		} else {
			System.out.println("ERROR, Respuesta Incorrecta, La solucion era: " + preguntalengua.getPalabra());
		}
	}

	/**
	 * Metodo que muestra la pregunta de mate que corresponda
	 * 
	 * @param player  es el jugador al que le toca responder las preguntas
	 * @param teclado sirve para que el jugador pueda escribir las respuestas a las
	 *                preguntas
	 * 
	 */
	public static void preguntasMateJugar(Scanner teclado, Jugador player) {
		PreguntasMate preguntamate = new PreguntasMate();
		System.out.println("Pregunta de " + preguntamate.getTipo());
		System.out.println(preguntamate.getExpresion());
		System.out.print("Cual crees que es el resultado de la operacion?: ");

		int respuestamate = player.responderMate(preguntamate, teclado);
		if (respuestamate == preguntamate.getRespuesta()) {
			System.out.println("Respuesta Correcta!!!");
			player.setPuntuacion(player.getPuntuacion() + 1);
		} else {
			System.out.println("ERROR, Respuesta Incorrecta, La solucion era: " + preguntamate.getRespuesta());
		}
	}

}
