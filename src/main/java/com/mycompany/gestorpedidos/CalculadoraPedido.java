package com.mycompany.gestorpedidos;

import java.util.List;

public class CalculadoraPedido {

    public double calcularSubtotal(List<Double> precios,
                                   List<Integer> cantidades){

        double subtotal=0;

        for(int i=0;i<precios.size();i++){

            subtotal+=precios.get(i)*cantidades.get(i);

        }

        return subtotal;

    }

    public double calcularDescuento(double subtotal,
                                    TipoCliente tipo){

        return subtotal*tipo.getDescuento();

    }

    public double calcularImpuesto(double subtotal,
                                   double descuento){

        return (subtotal-descuento)*0.12;

    }

    public double calcularTotal(double subtotal,
                                double descuento,
                                double impuesto){

        return subtotal-descuento+impuesto;

    }

}