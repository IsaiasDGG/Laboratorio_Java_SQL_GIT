/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inventariotechstore;
import java.util.Scanner;

/**
 *
 * @author isaia
 */
public class GestionInventario_Main {
    
    /**
     * @param args the command line arguments
     */
    //Atributos
    private Scanner sc=new Scanner(System.in); 
    
    //Mostrar Menu
    public void mostrarMenu(){
        System.out.println("\n1. Registrar Producto\n2. Listar inventario\n0. Salir");
    }
    //Registrar Producto
    public void registrarProducto(String[] codigos,String[]nombres,double[] precios, int[] stocks){
        
    }
    //Listar Productos
    
    
    public static void main(String[] args) {
        // MAIN
        //Variables
        String[] codigos= new String[10];
        String[] nombres= new String[10];
        double[] precios= new double[10];
        int[] stocks= new int[10];
        int totalProductos=0;
        
        
        mostrarMenu();
        int menu=sc.nextInt();
        
        switch (menu){
            case 1:// registrar producto
                
                break;
                
            case 2://Listar inventario
                
                break;
                
            case 3: //salir
                
                break;
                
            default:
                System.out.println("Opción invalida, prueba de nuevo");
                break;
        }
        
        
    }
    
}
