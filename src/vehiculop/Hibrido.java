/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculop;

/**
 *
 * @author yorch
 */

    public class Hibrido extends VehiculoP {
    double Aelectrica;
    String Tgestion;
    double Preciofinal;
    
 
    public Hibrido(double Aelectrica) {
        this.Aelectrica =0;
        this.Tgestion="";
        this.Preciofinal=0;
    }

    public Hibrido(String Placa, String Marca, String Modelo, double Precio,String nit,String Propietario,double Aelectrica, String Tgestion) {
        super(Placa, Marca, Modelo, Precio,nit,Propietario);
        this.Aelectrica = Aelectrica;
        this.Tgestion= Tgestion;
        this.Preciofinal= Preciofinal;
    }

    public double getAelectrica() {
        return Aelectrica;
    }

    public void setAelectrica(double Aelectrica) {
        this.Aelectrica = Aelectrica;
    }

    public String getTgestion() {
        return Tgestion;
    }

    public void setTgestion(String Tgestion) {
        this.Tgestion = Tgestion;
    }


    public double des(){
         if( Aelectrica<50){
      return this.Preciofinal = Precio+(Precio*4/100);
     }else if( Aelectrica>=50){
          return this.Precio = Precio-(Precio*5/100);
              }else{
       return Preciofinal=Precio;
     }
    }
   public String toFileString(){
    return super.toFileString() + "," + Aelectrica +","+Tgestion+""+Preciofinal;
   }
}
 
