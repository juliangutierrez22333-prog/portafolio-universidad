package Biblioteca;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author marti
 */
public class Usuario {
    private String nombre;
    private String idUsuario;
    

    public Usuario(String nombre, String idUsuario) {
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        
    }

    public String getNombre() { return nombre; }
    public String getidUsuario() { return idUsuario; }
    
}
