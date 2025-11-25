import java.util.ArrayList;
import java.util.List;

public class InventarioProductos {
    //Unicamente se debe usar ArrayList
    //Escriba los nombres de los Autores
    //Autor1: Hidalgo Victor
    //Autor2: Ibujes Alejandro
    private List<Producto> tienda;
    List<Producto> tiendaOrdenada = new ArrayList<Producto>();
    public InventarioProductos() {
        tienda = new ArrayList<Producto>();
        predefinir();

    }
    public  void predefinir(){
        tienda.add(new Producto(10, "Teclado", "Logitech ", 40));
        tienda.add(new Producto(2, "Monitor", "Samsung ", 15));
        tienda.add(new Producto(14, "Grafica", "Nvidia ", 43));
        tienda.add(new Producto(26, "Procesador", "Intel ", 60));
        tienda.add(new Producto(40, "Teclado", "Ryzen ", 12));
        tienda.add(new Producto(8, "Monitor ", "LG ", 21));


    }
    public void ordenarId(){
        Producto aux;
        for(int i = 0; i< tienda.size()-1;i++ ){
            for(int j = i+1; j< tienda.size();j++ ){
                if(tienda.get(i).getId()> tienda.get(j).getId()){
                    aux = tienda.get(i);
                    tienda.set(i,tienda.get(j));
                    tienda.set(j,aux);
                }

            }
        }
    }
    public boolean editar(int id, Producto producto){
        int i=0;
        int s=tienda.size()-1;
        int c;
        while(i<=s){
            c=(i+s)/2;
            if(id==tienda.get(c).getId()){
                tienda.set(c,producto);

                return true;
            }else if(id<tienda.get(c).getId()){
                s=c-1;
            }else{
                i=c+1;
            }
        }
        return false;
    }

    public void ordenarCantdad(String categoria){
        Producto aux;
        for(int i = 0; i< tienda.size()-1;i++ ){
            for(int j = i+1; j< tienda.size();j++ ){
                if(tienda.get(i).getCantidad()< tienda.get(j).getCantidad()){
                    aux = tienda.get(i);
                    tienda.set(i,tienda.get(j));
                    tienda.set(j,aux);

                }
            }
        }
        for (Producto p : tienda){
            if(p.getCategoria().equals(categoria)){
                tiendaOrdenada.add(p);
            }
        }
    }
    public void agregar ( Producto p ){
        tienda.add(p);
    }

    public List<Producto> getTienda() {
        return tienda;
    }

    public List<Producto> getTiendaOrdenada() {
        return tiendaOrdenada;
    }
    public void buscarStock(){

    }
}
