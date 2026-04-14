package eedd.ra4.videojuego.vo;

/**
 *
 * Jugador: Clase de persistencia que representa un Jugador.
 * 
 * @author Isidoro Nevares Martín - IES Virgen de la Paloma
 * @date 03 marzo 2026
 * 
 * 
 */
public class Jugador extends Personaje {
    private static final int Num20 = 20;
	private static final int Num100 = 100;
	public int experiencia;

    public void ganarExperiencia(int puntos) {
        experiencia += puntos;
        if (experiencia > Num100) {
            nivel++;
            experiencia = 0;
        }
    }
    
    public void ataqueEspecial(Personaje objetivo) {
        int danio = nivel * Num20;
        objetivo.vida -= danio;
    }
}
