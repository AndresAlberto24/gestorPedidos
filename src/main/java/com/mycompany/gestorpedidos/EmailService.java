package com.mycompany.gestorpedidos;

public class EmailService {

    public void enviarConfirmacion(String nombre,
                                   String email,
                                   double total){

        System.out.println("Enviando correo a "+email);

        System.out.println("Pedido por "+total);

    }

    public void enviarCancelacion(String nombre,
                                  String email,
                                  int pedido){

        System.out.println("Pedido "+pedido+" cancelado.");

    }

}