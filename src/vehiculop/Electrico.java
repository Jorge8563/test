/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculop;

/**
 *
 * @author yorch
 */
public class Electrico extends VehiculoP {
    double Autonomia;
    double Preciofinal;
    public Electrico() {
        this.Autonomia=0;
    }

    public Electrico(double Autonomia) {
        this.Autonomia =0;
        this.Preciofinal=0;
    }

    public Electrico(String Placa, String Marca, String Modelo, double Precio,String nit,String Propietario,double Autonomia ) {
        super(Placa, Marca, Modelo, Precio,nit,Propietario);
        this.Autonomia = Autonomia;
        this.Preciofinal= Preciofinal;
    }

    public double getAutonomia() {
        return Autonomia;
    }

    public void setAutonomia(double Autonomia) {
        this.Autonomia = Autonomia;
    }

    public double getPreciofinal() {
        return Preciofinal;
    }

    public void setPreciofinal(double Preciofinal) {
        this.Preciofinal = Preciofinal;
    }

    public double descuento(){
         
     if( Autonomia<50){
       return this.Precio = Precio-(Precio*3/100);
     }else if ( Autonomia>=50){
         return this.Preciofinal = Precio-(Precio*7/100);
          }else{
       return Preciofinal=Precio;
     }
  }
     
public String toFileString(){
    return super.toFileString() + "," + Autonomia+""+Preciofinal;
}
}

    

