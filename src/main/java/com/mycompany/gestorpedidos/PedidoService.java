package com.mycompany.gestorpedidos;

import java.util.List;

public class PedidoService {

    private ValidadorCliente validador;
    private CalculadoraPedido calculadora;
    private PedidoRepository repository;
    private FacturaService factura;
    private EmailService email;

    public PedidoService(
            ValidadorCliente validador,
            CalculadoraPedido calculadora,
            PedidoRepository repository,
            FacturaService factura,
            EmailService email){

        this.validador=validador;
        this.calculadora=calculadora;
        this.repository=repository;
        this.factura=factura;
        this.email=email;

    }

    public void procesarPedido(String nombre,
                               String correo,
                               List<String> productos,
                               List<Double> precios,
                               List<Integer> cantidades,
                               TipoCliente tipo){

        if(!validador.validar(nombre,correo))
            return;

        double subtotal=calculadora.calcularSubtotal(precios,cantidades);

        double descuento=calculadora.calcularDescuento(subtotal,tipo);

        double impuesto=calculadora.calcularImpuesto(subtotal,descuento);

        double total=calculadora.calcularTotal(subtotal,descuento,impuesto);

        repository.guardarPedido(nombre,total);

        factura.generarFactura(nombre,
                productos,
                precios,
                cantidades,
                subtotal,
                descuento,
                impuesto,
                total);

        email.enviarConfirmacion(nombre,correo,total);

    }

    public void cancelarPedido(String nombre,
                               String correo,
                               int id){

        if(!validador.validar(nombre,correo))
            return;

        repository.eliminarPedido(id);

        email.enviarCancelacion(nombre,correo,id);

    }

}