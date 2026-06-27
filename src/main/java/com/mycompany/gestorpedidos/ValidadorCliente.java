package com.mycompany.gestorpedidos;

public class ValidadorCliente {

    public boolean validar(String nombre, String email) {

        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println("Nombre inválido");
            return false;
        }

        if (email == null || !email.contains("@")) {
            System.out.println("Email inválido");
            return false;
        }

        return true;
    }

}