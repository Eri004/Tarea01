package uce.edu.ec.api.inventario;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class MainEmpresa {
    public static void main(String... args) {
     Quarkus.run(StockApp.class,args);
    }

    public static class StockApp implements QuarkusApplication {

        @Inject 
        InventarioService inventarioService;

        @Override
        public int run(String... args) throws Exception {
            
            // Este es el main de la empresa, donde se procesan las entradas de productos
            Producto prodLow = new Producto("SKU123", "Mouse Gamer Razer", 3);
            Producto prodHigh = new Producto("SKU456", "Teclado Logitech Bluetooth k380 ", 10);
        
            inventarioService.procesarEntrada(prodLow);
            inventarioService.procesarEntrada(prodHigh);
            return 0;

        }
    }
}

