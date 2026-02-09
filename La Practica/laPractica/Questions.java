package laPractica;

import java.util.List;

public class Questions {
	private String enunciado;
	private String correcta;
	private List<String> opciones;

	public Questions(String enunciado, String correcta, List<String> opciones) {
		this.enunciado = enunciado;
		this.correcta = correcta;
		this.opciones = opciones;
	}

	public String getEnunciado() {
		return enunciado;
	}

	public void setEnunciado(String enunciado) {
		this.enunciado = enunciado;
	}

	public String getCorrecta() {
		return correcta;
	}

	public void setCorrecta(String correcta) {
		this.correcta = correcta;
	}

	public List<String> getOpciones() {
		return opciones;
	}

	public void setOpciones(List<String> opciones) {
		this.opciones = opciones;
	}

}
