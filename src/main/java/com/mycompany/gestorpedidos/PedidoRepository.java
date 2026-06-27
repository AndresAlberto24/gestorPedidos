package com.mycompany.gestorpedidos;

import java.sql.*;

public class PedidoRepository {

    private Connection conexion;

    public PedidoRepository(Connection conexion){

        this.conexion=conexion;

    }

    public void guardarPedido(String cliente,double total){

        try{

            String sql="INSERT INTO pedidos(cliente,total) VALUES(?,?)";

            PreparedStatement ps=conexion.prepareStatement(sql);

            ps.setString(1,cliente);
            ps.setDouble(2,total);

            ps.executeUpdate();

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

    public void eliminarPedido(int id){

        try{

            String sql="DELETE FROM pedidos WHERE id=?";

            PreparedStatement ps=conexion.prepareStatement(sql);

            ps.setInt(1,id);

            ps.executeUpdate();

        }catch(SQLException e){

            System.out.println(e.getMessage());

        }

    }

}