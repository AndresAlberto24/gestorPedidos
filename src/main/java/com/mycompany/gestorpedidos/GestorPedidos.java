package com.mycompany.gestorpedidos;

import java.util.*;

public class GestorPedidos {

    public static void main(String[] args) {

        ConexionBD conexion = new ConexionBD();

        PedidoRepository repository =
                new PedidoRepository(conexion.getConexion());

        PedidoService servicio = new PedidoService(
                new ValidadorCliente(),
                new CalculadoraPedido(),
                repository,
                new FacturaService(),
                new EmailService());

        List<String> productos = Arrays.asList(
                "Laptop",
                "Mouse");

        List<Double> precios = Arrays.asList(
                3000.0,
                100.0);

        List<Integer> cantidades = Arrays.asList(
                1,
                2);

        servicio.procesarPedido(
                "Andres Andrade",
                "andres@gmail.com",
                productos,
                precios,
                cantidades,
                TipoCliente.VIP);

    }

}