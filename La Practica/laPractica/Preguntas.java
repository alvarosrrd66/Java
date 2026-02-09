package laPractica;

public abstract class Preguntas {

	protected static String tipo;

	public Preguntas(String tipo) {
		Preguntas.tipo = tipo;
	}

	public String getTipo() {
		return tipo;
	}

}
