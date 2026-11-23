package POO.Producto;

public class Producto {

    String nombre;
    double precio;
    private int stock;
    double descuento;

    public Producto(
            String nombre,
            double precio,
            int stock,
            double descuento
    ) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.descuento = descuento;
    }

    public double precioFinal(){
        return precio * (1 - descuento);
    }

    public boolean hayStock(){
        return stock > 0;
    }

    public boolean vender(int cantidad){

       if(hayStock() && stock >= cantidad){
           stock -= cantidad;
           return true;
       }

       return false;
    }

}
