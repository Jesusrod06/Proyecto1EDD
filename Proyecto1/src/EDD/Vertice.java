/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EDD;

/**
 *
 * @author jesus rodriguez
 */
public class Vertice {
    private String NombreUsuario;
    private Lista listaAdyacencia;

    public Vertice(String NombreUsuario) {
        this.NombreUsuario = NombreUsuario;
        this.listaAdyacencia = new Lista();
    }

    /**
     * @return the NombreUsuario
     */
    public String getNombreUsuario() {
        return NombreUsuario;
    }

    /**
     * @param NombreUsuario the NombreUsuario to set
     */
    public void setNombreUsuario(String NombreUsuario) {
        this.NombreUsuario = NombreUsuario;
    }

    /**
     * @return the listaAdyacencia
     */
    public Lista getListaAdyacencia() {
        return listaAdyacencia;
    }

    /**
     * @param listaAdyacencia the listaAdyacencia to set
     */
    public void setListaAdyacencia(Lista listaAdyacencia) {
        this.listaAdyacencia = listaAdyacencia;
    }
    public boolean buscarAdy(String nombre){
        
    }
    
    public void addadyacente(String nombre){
        Vertice vertice = new vertice(nombre);
        
    }
            
}
