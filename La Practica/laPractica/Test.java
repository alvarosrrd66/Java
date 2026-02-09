package laPractica;

public class Test {

	public static void main(String[] args) {

		PreguntasMate preguntas = new PreguntasMate();
		System.out.println(preguntas.getExpresion());
		System.out.println(preguntas.getRespuesta());

		PreguntasLengua pregunta = new PreguntasLengua();
		System.out.println(pregunta.getPalabraParcial());

		PreguntasIngles ingles = new PreguntasIngles();
		ingles.mostrarPreguntas();

	}

}
