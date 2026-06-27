package com.mycompany.gestorpedidos;

public enum TipoCliente {

    VIP(0.20),
    FRECUENTE(0.10),
    REGULAR(0.05),
    NUEVO(0);

    private final double descuento;

    TipoCliente(double descuento){
        this.descuento=descuento;
    }

    public double getDescuento(){
        return descuento;
    }

}