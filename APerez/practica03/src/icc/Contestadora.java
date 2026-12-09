package icc;
import java.util.Scanner;
/**
 *Clase que representa una contestadora telefonica
 *Permite almacenar mensajes, agregarlos, escucharlos y reutilizar los espacios de mensajes escuchados
 *
 *@author Perez Laguna Alexander
 */
public class Contestadora {
    /**
     * Arreglo que almacena los mensajes de la contestadora.
     */
    private Mensaje[] mensajes;
    /**
     * Arreglo que almacena el orden de llegada de cada mensaje.
     */
    private int[] ordenMensajes;
    /**
     * Numero que identifica el orden del siguiente mensaje.
     */
    private int siguienteOrden;
    /**
     * Crea una contestadora con capacidad para 10 mensajes.
     */
    public Contestadora(){
	mensajes = new Mensaje[10];
	ordenMensajes = new int[10];
	siguienteOrden = 1;
    }
    /**
     * Constructor que establece la capacidad de la contestadora
     * @param capacidad cantidad maxima de mensajes
     */
    public Contestadora(int capacidad){
	mensajes = new Mensaje[capacidad];
	ordenMensajes = new int[capacidad];
	siguienteOrden = 1;
    }
    /**
     * Agrega un mensaje en la primera posicion disponible o en la posicion de un mensaje ya escuchado
     * @param nuevo objeto Mensaje que se desea agregar
     */
    public void agregarMensaje(Mensaje nuevo) {
	for (int i = 0; i < mensajes.length; i++){
	    if (mensajes[i] == null || mensajes[i].fueEscuchado()){
		mensajes[i] = nuevo;
		ordenMensajes[i] = siguienteOrden;
		siguienteOrden++;
		return;
	    }
	}
	System.out.println("La Contestadora esta llena!");
    }
    /**
     * Muestra el mensaje mas reciente no escuchado, despues de reproducirlo es marcado como escuchado
     */
    public void escucharMensaje(){
	int posicion = -1;
	int mayorOrden = 0;
	for (int i = 0; i < mensajes.length; i++){
	    if (mensajes[i] != null && !mensajes[i].fueEscuchado()){
		if (ordenMensajes[i] > mayorOrden){
		    mayorOrden = ordenMensajes[i];
		    posicion = i;
		}
	    }
	}
	if (posicion != -1){
	    System.out.println(mensajes[posicion].escuchar());
	} else {
	    System.out.println("No hay mensajes sin escuchar");
	}
    }
    /**
     * Muestra los mensajes no escuchados en el orden recibido, indica la cantidad de mensajes recibidos
     */
    public void escucharMensajes(){
	int contador = 0;
	int ultimoOrden = 0;
	int posicion;
	int menorOrden;
	do {
	    posicion = -1;
	    menorOrden = Integer.MAX_VALUE;
	    for (int i = 0; i < mensajes.length; i++){
		if (mensajes[i] != null && !mensajes[i].fueEscuchado()){
		    if (ordenMensajes[i] > ultimoOrden && ordenMensajes[i] < menorOrden){
			menorOrden = ordenMensajes[i];
			posicion = i;
		    }
		}
	    }
	    if (posicion != -1) {
		contador++;
		System.out.println("Mensaje " + contador + ": " + mensajes[posicion].escuchar());
		ultimoOrden = menorOrden;
	    }
	} while (posicion != -1);
	if (contador == 0){
	    System.out.println("No hay Mensajes");
	} else {
	    System.out.println(contador + " mensaje(s) escuchados");
	}
    }
    /**
     * Metodo principal que permite utilizar la contestadora 
     * @param args argumentos de la linea de comandos
     */
    public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);
	Contestadora contestadora = new Contestadora();
	int opcion;
	String texto;
	do {
	    System.out.println("\nContestadora");
	    System.out.println("1. Agregar mensaje");
	    System.out.println("2. Revisar mensaje reciente");
	    System.out.println("3. Revisar mensajes");
	    System.out.println("4. Salir");
	    System.out.print("Seleccione la opcion --> ");
	    opcion = entrada.nextInt();
	    entrada.nextLine();
	    if (opcion == 1) {
		System.out.print("Introduce Mensaje --> ");
		texto = entrada.nextLine();
		Mensaje nuevo = new Mensaje(texto);
		contestadora.agregarMensaje(nuevo);
	    } else if (opcion == 2) {
		contestadora.escucharMensaje();
	    } else if (opcion == 3) {
		contestadora.escucharMensajes();
	    } else if (opcion == 4) {
		System.out.println("Saliendo de la contestadora...");
	    } else {
		System.out.println("Opcion no valida");
	    }
	} while (opcion != 4);
	entrada.close();
    }
}
