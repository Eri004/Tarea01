package uce.edu.ec.api.inventario;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AlertaStock {
  public void dispararAlerta(String nombreProducto) {
        System.err.println("[ALERTA EMPRESARIAL]: Stock crítico para -> " + nombreProducto);
    }
}
