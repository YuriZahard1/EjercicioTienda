package ejercicio_adicional2_trimestre2;

public class Videojuego {
	private int id_numerico;
	private String nombre;
	private Grafico.genero genero;
	private Grafico.plataforma plataforma;
	private int unidades;
	private double precio;

	Videojuego() {

	}

	public Videojuego(int id_num, String nombre, Grafico.genero genero, Grafico.plataforma plataforma, int unidades, double precio) {
		this.id_numerico = id_num;
		this.nombre = nombre;
		this.genero = genero;
		this.plataforma = plataforma;
		this.unidades=unidades;
		this.precio=precio;
	}

	public Grafico.genero getGenero() {
		return genero;
	}

	public Grafico.plataforma getPlataforma() {
		return plataforma;
	}

	int getId_numerico() {
		return id_numerico;
	}

	void setId_numerico(int id_numerico) {
		this.id_numerico = id_numerico;
	}

	String getNombre() {
		return nombre;
	}

	void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getUnidades() {
		return unidades;
	}

	public void setUnidades(int unidades) {
		this.unidades = unidades;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

}
