package uce.edu.ec.api.inventario;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class InventarioService {
    @Inject
    AlertaStock alertaStock;

    public void procesarEntrada(Producto producto) {
        System.out.println("Procesando entrada de producto: " + producto.toString());
        
        //Logica de negocio porque es un service
            //Si hay menos de 5 unidades, disparar alerta
        if (producto.getCantidad() < 5) {
            alertaStock.dispararAlerta(producto.getNombre());
        }
         else {
            System.out.println("Inventario actualizado: " + producto.getNombre() + " (OK)");
        }
    }

}
