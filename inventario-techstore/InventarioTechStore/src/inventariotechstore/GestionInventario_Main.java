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
     
    
    //Mostrar Menu
    public static void mostrarMenu(){
        System.out.println("\n1. Registrar Producto\n2. Listar inventario\n3. Buscar Producto por código\n4. Registrar entrada/salida de stock\n0. Salir");
    }
    //Registrar Producto
    public static void registrarProducto(String[] codigos,String[]nombres,double[] precios, int[] stocks, int totalProductos,Scanner sc){
        //variables internas
        
        int i =totalProductos;
        
        //ingreso de productos
        if (totalProductos<10){
            codigos[i]=String.format("P%03d", i+1);
            System.out.println("Ingresa nombre de producto");
            nombres[i]=sc.nextLine();
            
            do{
                System.out.println("Ingresa precio de producto");
                precios[i]=sc.nextDouble();
                if (precios[i]<00.0) {
                    System.out.println("Valor usado incorrecto.");
                }
            }while (precios[i]<00.0);
        
            do{
                System.out.println("Ingresa Stock de producto");
                stocks[i]=sc.nextInt();
                sc.nextLine();
                if (stocks[i]<0) {
                    System.out.println("Valor usado incorrecto.");
                }
            }while (stocks[i]<0);
        }else{
            System.out.println("No se pueden Registrar nuevos productos");
        }
    }
    
    //Listar Productos
    public static void listarProductos(String[] codigos,String[]nombres,double[] precios, int[] stocks, int totalProductos){
     int x=totalProductos;
     
        for (int i = 0; i < x; i++) {
            System.out.println((i+1)+". "+codigos[i]+" "+nombres[i]+" "+precios[i]+" "+stocks[i]);
            
        }
        if (x==0) {
            System.out.println("El inventario está vacío");
            
        }else{
            System.out.println("Total productos: "+x);
        }
        
    }
    
    //buscar indice por código de producto.
    
    public static int buscarIndice(String []codigo, Scanner sc,int totalProductos){
        System.out.println("Ingresa código de producto: ");
        String respUsuario= sc.nextLine();
        
        for (int i = 0; i < totalProductos; i++) {
            if (codigo[i].equalsIgnoreCase(respUsuario)) {
                return i;        
            }
        }
        return -1;
    }
    
    public static void modificarStock(String[]codigo, int[]stock, Scanner sc,int totalProductos){
        int aux=buscarIndice(codigo,sc,totalProductos);
        int respUsuario;
        
        if (aux==-1) {
            System.out.println("Producto no encontrado");
        }else{
            System.out.println("Cúantas unidades ingresan (numero positivo) o salen (numero negativo");
            respUsuario=sc.nextInt();
            sc.nextLine();
            if (stock[aux]+respUsuario>=0) {
                stock[aux]+=respUsuario;
            }else{
                System.out.println("No existe suficiente stock para aprobar dicha salida");
            }
        }
        
    }
            
    public static void main(String[] args) {
        // MAIN
        //Variables
        Scanner sc=new Scanner(System.in);
        String[] codigos= new String[10];
        String[] nombres= new String[10];
        double[] precios= new double[10];
        int[] stocks= new int[10];
        int totalProductos=0;
        int respMenu;
        
        do {
        mostrarMenu();
        respMenu= sc.nextInt();
        sc.nextLine();
        
        switch (respMenu){
            
            case 1:// registrar producto
                
                registrarProducto(codigos,nombres,precios,stocks,totalProductos,sc);
                if (totalProductos<10) {
                    totalProductos++;
                }
                
                System.out.println("Total Productos: "+totalProductos);
                break;
                
            case 2://Listar inventario
                listarProductos(codigos,nombres,precios,stocks,totalProductos);
                
                break;
                
            case 3://Buscar indice producto o -1 si no se encuentra. luego da información del producto.
                int aux= buscarIndice(codigos,sc, totalProductos);
                if (aux==-1){
                    System.out.println("Producto no encontrado");
                } else{
                    System.out.println("información encontrada\n-Código producto: "+codigos[aux]+"\nNombres: "+nombres[aux]+"\nPrecios: "+precios[aux]+"\nStocks: "+stocks[aux]);
                }
                
                break;
            
            case 4://entrada y salida de productos, requiere usar codigo de producto.
                modificarStock(codigos,stocks, sc, totalProductos);
                break;
                
            case 0: //salir
                System.out.println("Saliendo");
                break;
                
            default:
                
                System.out.println("Opción invalida, prueba de nuevo");
                break;
                
        }
        
        }while(respMenu!=0);
        
        System.out.println("fin de programa");
        
    }
    
}
