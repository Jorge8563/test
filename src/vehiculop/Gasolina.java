/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculop;

/**
 *
 * @author yorch
 */
    public class Gasolina extends VehiculoP{
    double Consumo;
    double Tamanomotor;
    double Preciofinal;
    public Gasolina() {
        this.Consumo=0;
        this.Tamanomotor=0;
    }

    public Gasolina(double Consumo) {
        this.Consumo = Consumo;
        this.Tamanomotor = 0;
    }

    public Gasolina(String Placa, String Marca, String Modelo, double Precio,String nit, String Propietario,double Consumo,double tamanomotor ) {
        super(Placa, Marca, Modelo, Precio,nit,Propietario);
        this.Consumo = Consumo;
        this.Tamanomotor = tamanomotor;
        this.Preciofinal=Preciofinal;
    }

    public double getConsumo() {
        return Consumo;
    }

    public void setConsumo(double Consumo) {
        this.Consumo = Consumo;
    }

    public double getTamanomotor() {
        return Tamanomotor;
    }

    public void setTamanomotor(double Tamanomotor) {
        this.Tamanomotor = Tamanomotor;
    }

    public double getPreciofinal() {
        return Preciofinal;
    }

    public void setPreciofinal(double Preciofinal) {
        this.Preciofinal = Preciofinal;
    }


    
    public double impuesto(){
     if( Consumo<20){
      return this.Preciofinal = Precio+(Precio*5/100);
     }else{
       return Preciofinal=Precio;
     }
}

public String toFileString(){
    return super.toFileString() + "," + Consumo + "," + Tamanomotor + "," + Preciofinal;
}
}
 