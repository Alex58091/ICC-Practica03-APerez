package icc;
/**
 *Representa un mensaje recibido por una contestadora cada mensaje es almacenado y registra si ya fue escuchado
 *@author Alexander Perez Laguna
 *@Version 1.0
 */
public class Mensaje{
    /**
     *Almacena el contenido del mensaje
     */
    private String contenido;
    /**
     *Indica si ya fue escuchado el mensaje ya fue escuchado
     */
    private boolean escuchado;
    /**
     *Constructor de la clase Mensaje
     *
     *Inicia el contenido del mensaje y lo marca como no escuchado
     *
     *@param contenido contenido del mensaje
     */
    public Mensaje(String contenido){
        this.contenido = contenido;
        this.escuchado = false;
    }
    /**
     *Obtiene el contenido del mensaje
     *
     *@return contenido del mensaje
     */
    public String getContenido(){
        return contenido;
    }
    /**
     *Obtiene el estado del mensaje
     *
     *@return true si el mensaje fue escuchado, false en caso contrario
     */
    public boolean getEscuchado(){
        return escuchado;
    }
    /**
     *Modifica el mensaje
     *
     *@param contenido nuevo contenido del mensaje
     */
    public void setContenido(String contenido){
        this.contenido = contenido;
    }
    /**
     *Modifica el estado del mensaje
     *
     *@param escuchando nuevo estado del mensaje
     */
    public void setEscuchado(boolean escuchado){
        this.escuchado = escuchado;
    }
    /**
     *Reproduce el mensaje y lo marca como escuchado
     *
     *@return contenido del mensaje
     */
    public String escuchar(){
        escuchado = true;
        return contenido;
    }
    /**
     *Verifica si el mensaje fue escuchado
     *
     *@return true si fue escuchado, falso en caso contrario
     */
    public boolean fueEscuchado(){
        return escuchado;
    }
}
