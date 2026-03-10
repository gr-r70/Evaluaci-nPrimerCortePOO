/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

public class NotaModelo {
    private String nombre;
    private int codigo;
    private double software;
    private double hardware;
    private double matematica;
    
    public NotaModelo (String nombre, int codigo,  double software, double hardware, double matematica){
        this.nombre= nombre;
        this.codigo= codigo;
        this.software= software;
        this.hardware= hardware;
        this.matematica= matematica;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public double getSoftware() {
        return software;
    }

    public void setSoftware(double software) {
        this.software = software;
    }

    public double getHardware() {
        return hardware;
    }

    public void setHardware(double hardware) {
        this.hardware = hardware;
    }
    
    public double getMatematica() {
        return matematica;
    }

    
    
    public void setMatematica(double matematica) {
        this.matematica = matematica;
    }
    public double calcularDesarrollo(){
        return (software + hardware)/2 ;
    }
    
    public double calculo(){
        double desarrollo= calcularDesarrollo();
        return (desarrollo*0.55)+(matematica*0.45);
    }
    
    public String obtenerResultado() {
        if (calculo() >= 3.5) {
            return "SI APRUEBA";
        } else {
            return "NO APRUEBA";
        }
    }
    
    @Override
    public String toString() {
        double desarrollo= calcularDesarrollo();
        double calcular= calculo();
        return "Nombre: " + nombre +"\n" + "Código: " + codigo +"\n"+"Nota Desarrollo: "+ desarrollo +"\n" + "Nota Matemáticas: "+ matematica +"\n"+ "Definitiva: "+ String.format("%.2f",calcular);
    }
    
    public boolean validar() {
        return  software >= 0.0 && software<=5.0 && hardware>=0.0 && hardware<= 5.0 && matematica >= 0.0 && matematica <= 5.0 && codigo >= 21000;
    }

}
