package com.examble.panierclient.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public  class DB {
    Connection conn = null;
    private ResultSet rs;
    private PreparedStatement pstm;
    private int ok;


    public  void Getconnection()
    {
        try

        {



            String url="jdbc:mysql://127.0.0.1:3306/gestion_panier";
            String user="root";
            String password="Oumouba1981";

            Class.forName("com.mysql.cj.jdbc.Driver");
            conn= DriverManager.getConnection(url,user,password);

            if(conn!=null)
            {
                System.out.println("connexion reussi");
            }


        }catch (Exception ex)
        {
            System.out.println(ex);
        }
    }

    public void initPrepare(String sql)
    {
        try
        {
            Getconnection();
            pstm=conn.prepareStatement(sql);

        }
        catch (Exception ex)
        {

        }
    }

    public ResultSet executSelect()
    {
        rs=null;

        try
        {
            rs=pstm.executeQuery();

        }
        catch (Exception ex)
        {

        }
        return rs;
    }

    public int executeMaj()
    {
        try
        {

            ok=pstm.executeUpdate();

        }
        catch (Exception ex)
        {

        }
        return ok;
    }


    public void closeConnection()
    {
        try
        {
            if(conn!=null)
            {
                conn.close();
            }

        }
        catch (Exception ex)
        {

        }
    }


    public PreparedStatement getPstm() {

        return pstm;
    }


    public void setPstm(PreparedStatement pstm) {

        this.pstm = pstm;
    }



}


