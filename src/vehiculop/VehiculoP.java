/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package vehiculop;

/**
 *
 * @author yorch
 */
public class VehiculoP {
 String Placa;
String Marca;
String Modelo;
double Precio;
String nit;
String Propietario;
 
    public VehiculoP() {
        this.Placa="";  
        this.Marca="";
        this.Modelo="";
        this.Precio=0;
        this.nit="";
        this.Propietario="";
    }

    public VehiculoP(String Placa, String Marca, String Modelo, double Precio, String nit, String Propietario) {
        this.Placa = Placa;
        this.Marca = Marca;
        this.Modelo = Modelo;
        this.Precio = Precio;
        this.nit = nit;
        this.Propietario = Propietario;
    }

    public String getPlaca() {
        return Placa;
    }

    public void setPlaca(String Placa) {
        this.Placa = Placa;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public String getModelo() {
        return Modelo;
    }

    public void setModelo(String Modelo) {
        this.Modelo = Modelo;
    }

    public double getPrecio() {
        return Precio;
    }

    public void setPrecio(double Precio) {
        this.Precio = Precio;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getPropietario() {
        return Propietario;
    }

    public void setPropietario(String Propietario) {
        this.Propietario = Propietario;
    }

   
 public void arracnar(){
     System.out.println("El vehiculo"+this.Placa+"arranco");
 }
 public String toFileString(){
    return Placa + "," + Marca + "," + Modelo + "," + Precio + "," + nit + "," + Propietario;
}
} 


 