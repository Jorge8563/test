/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vehiculop;
import java.io.*;
import java.util.Scanner;
/**
 *
 * @author umg
 */
public class Main {
      static Scanner sc = new Scanner (System.in);
     public static void main(String[] args) { 
          int option;
         do{
             System.out.println("MENU");
             System.out.println("1.Registrar Vehiculo Gasolina");
             System.out.println("2.Registrar Vehiculo Electrico  ");
             System.out.println("3.Registrar Vehiculo Hibrido");
             System.out.println("4. Ver vehiculos gasolina");
             System.out.println("5. Ver vehiculos electricos");
             System.out.println("6. Ver vehiculos hibridos");
             System.out.println("7. Ver vehiculos");
             System.out.println("8.Salir...");
             
         
    option = Integer.parseInt(sc.nextLine());
    switch(option){
        case 1:
             CrearAutog();
        break;
        
        case 2:
              CrearAutoE();
        break;
        
        case 3:
             CrearAutoH();
            break;
        case 4:
             leerArchivo("gasolina.txt");
         break;
        case 5:
           leerArchivo("electricos.txt");
            break;
            
         case 6:
             leerArchivo("Hibridos.txt");
            break;
            
        case 7:
             leerArchivo("Vehiculos.txt");
        break;

        case 8:
   sc.nextLine(); 
    System.out.print("Ingrese marca a eliminar: ");
    String marca = sc.nextLine();
    eliminarAutoPorMarca(marca);
break;
        }
        }while(option !=8);
}
public static void CrearAutog(){
   try{
       System.out.print("Placa: ");
            String Placa = sc.nextLine();
        
            System.out.print("Marca: ");
            String Marca= sc.nextLine();
        
            System.out.print("Modelo: ");
            String Modelo= sc.nextLine();
            
            System.out.print("Precio Base: ");
            double Precio= sc.nextDouble();
            
            sc.nextLine();
            System.out.print("nit: ");
            String nit= sc.nextLine();
            
            System.out.print("Propietario: ");
            String Propietario= sc.nextLine();
            
            System.out.print("Consumo: ");
            double Consumo=sc.nextDouble();
            sc.nextLine();
            
            System.out.print("Tamaño del motor: ");
            double Tamañomotor= sc.nextDouble();
            sc.nextLine();
            
            Gasolina gas=new Gasolina(Placa,Marca, Modelo,Precio,nit,Propietario,Consumo,Tamañomotor);
            gas.impuesto(); 
            System.out.println("Precio final: " + gas.getPrecio()); 
            BufferedWriter bw = new BufferedWriter(new FileWriter("Vehiculos.txt", true));
             bw.write(gas.toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Auto guardado correctamente.");
                       } catch (IOException e) {
           System.out.println("Error al guardar auto.");
}
     }
public static void CrearAutoE(){  
try{
           System.out.print("Placa: ");
            String Placa = sc.nextLine();
         
            System.out.print("Marca: ");
            String Marca= sc.nextLine();
        
            System.out.print("Modelo: ");
            String Modelo= sc.nextLine();
            
            System.out.print("Precio Base: ");
            double Precio= sc.nextDouble();
            sc.nextLine();
            
            System.out.print("nit: ");
            String nit= sc.nextLine();
            
            System.out.print("Propietario: ");
            String Propietario= sc.nextLine();
            
            System.out.print("Autonomia: ");
            double Autonomia= sc.nextDouble();
            sc.nextLine();
            
            Electrico ele=new Electrico(Placa,Marca, Modelo,Precio,nit,Propietario,Autonomia);
            double pf = ele.descuento();
            System.out.println("Precio final: " + pf);
            BufferedWriter bw = new BufferedWriter(new FileWriter("Vehiculos.txt", true));
             bw.write(ele.toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Auto guardado correctamente.");
                       } catch (IOException e) {
           System.out.println("Error al guardar auto.");
}
}


     public static void CrearAutoH(){
 try{
       System.out.print("Placa: ");
            String Placa = sc.nextLine();
         
            System.out.print("Marca: ");
            String Marca= sc.nextLine();
        
            System.out.print("Modelo: ");
            String Modelo= sc.nextLine();
            
            System.out.print("Precio Base: ");
            double Precio= sc.nextDouble();
            sc.nextLine();
            
            System.out.print("nit: ");
            String nit= sc.nextLine();
            
            System.out.print("Propietario: ");
            String Propietario= sc.nextLine();
            
            System.out.print("Tipo de gestion: ");
            String Tgestion= sc.nextLine();
            
            System.out.print("Aelectrica: ");
            double Aelectrica=sc.nextDouble();
            sc.nextLine(); 
                        
            Hibrido hib=new Hibrido(Placa,Marca, Modelo,Precio,nit,Propietario, Aelectrica, Tgestion);
           double pf = hib.des ();
            System.out.println("Precio final: " + pf);
            BufferedWriter bw = new BufferedWriter(new FileWriter("Vehiculos.txt", true));
             bw.write(hib.toFileString());
            bw.newLine();
            bw.close();
            System.out.println("Auto guardado correctamente.");
                       } catch (IOException e) {
           System.out.println("Error al guardar auto.");
}
 }
 

  public static void leerArchivo(String nombreArchivo){
        try {
        BufferedReader br = new BufferedReader (new FileReader(nombreArchivo));
        String linea;
        System.out.println("===  CONTENIDO DE: " + nombreArchivo + " =====");
        while ((linea = br.readLine()) != null) {
        System.out.println(linea);
        System.out.println("___________________________________________________________________");
        }
        br.close();
        System.out.println("----------------------------------");
        } catch (IOException e) {
        System.out.println("No hay registros en " + nombreArchivo);
        }
  }
 public static void eliminarAutoPorMarca(String marcaEliminar) {
    try {
        File inputFile = new File("Vehiculos.txt");
        File tempFile = new File("temp.txt");

        BufferedReader br = new BufferedReader(new FileReader(inputFile));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        String linea;

        while ((linea = br.readLine()) != null) {
            String[] datos = linea.split(",");

            if (!datos[1].equalsIgnoreCase(marcaEliminar)) {
                bw.write(linea);
                bw.newLine();
            }
        }

        br.close();
        bw.close();

        inputFile.delete();
        tempFile.renameTo(inputFile);

        System.out.println("Vehiculos eliminados por marca.");

    } catch (IOException e) {
        System.out.println("Error al eliminar.");
    }
 }
}