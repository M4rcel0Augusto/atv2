/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Adm
 */

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Connection;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;


public class ProdutosDAO {
    
    Connection conn;
    PreparedStatement prep;
    ResultSet resultset;
    ArrayList<ProdutosDTO> listagem = new ArrayList<>();
    
    public void cadastrarProduto (ProdutosDTO produto){
        
        try{
        conn = new conectaDAO().connectDB();
        prep = conn.prepareStatement("insert into produtos (nome, valor, status) values(?,?,?)" );
        prep.setString(1, produto.getNome());
        prep.setInt(2, produto.getValor());
        prep.setString(3, produto.getStatus());
        prep.executeUpdate();
        prep.close();
        JOptionPane.showMessageDialog(null, "Produto cadastrato com sucesso");
        }catch(SQLException ex){
        System.out.println("Erro: "+ex.getMessage()); 
        JOptionPane.showMessageDialog(null, "Erro 1 ao cadastrar o produto.");
        }catch(Exception ex){
        System.out.println("Erro: "+ex.getMessage()); 
        JOptionPane.showMessageDialog(null, "Erro 2 ao cadastrar o produto.");}
            }
        
        
    
    //dar commit no git
    public void venderProduto(ProdutosDTO produto){
        try{
        conn = new conectaDAO().connectDB();
        prep = conn.prepareStatement("update produtos set status = 'Vendido' where id =?");
        prep.setInt(1, produto.getId());
        prep.executeUpdate();
        prep.close();
            JOptionPane.showMessageDialog(null, "Venda realizado com sucesso");
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, "Ocorreu um erro.");
            System.out.println("Erro: "+ex.getMessage());
        
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, "Ocorreu um erro.");
            System.out.println("Erro: "+ex.getMessage());
        
        }
        //sql = "update "+ dados.getNomeTabela()+" set nota1 = ? where nome = ?";
    
    }
    
    public ArrayList<ProdutosDTO> listarProdutos(){
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    String sql = "SELECT * FROM produtos";

    try {
        conn = new conectaDAO().connectDB();
        prep = conn.prepareStatement(sql);
        resultset = prep.executeQuery();

        while (resultset.next()) {

            ProdutosDTO produto = new ProdutosDTO();
            produto.setId(resultset.getInt("id"));
            produto.setNome(resultset.getString("nome"));
            produto.setValor(resultset.getInt("valor"));
            produto.setStatus(resultset.getString("status"));

            listagem.add(produto);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + ex.getMessage());
    } finally {
        try {
            if (resultset != null) resultset.close();
            if (prep != null) prep.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            System.out.println("Erro: "+ex.getMessage() );
        }
    }
        
        return listagem;
    }
    
    public ArrayList<ProdutosDTO> listarProdutosVendidos(){
        ArrayList<ProdutosDTO> listagem = new ArrayList<>();

    String sql = "SELECT * FROM produtos WHERE STATUS ='Vendido'";

    try {
        conn = new conectaDAO().connectDB();
        prep = conn.prepareStatement(sql);
        resultset = prep.executeQuery();

        while (resultset.next()) {

            ProdutosDTO produto = new ProdutosDTO();
            produto.setId(resultset.getInt("id"));
            produto.setNome(resultset.getString("nome"));
            produto.setValor(resultset.getInt("valor"));
            produto.setStatus(resultset.getString("status"));

            listagem.add(produto);
        }

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, "Erro ao listar produtos: " + ex.getMessage());
    } finally {
        try {
            if (resultset != null) resultset.close();
            if (prep != null) prep.close();
            if (conn != null) conn.close();
        } catch (SQLException ex) {
            System.out.println("Erro: "+ex.getMessage() );
        }
    }
        
        return listagem;
    
    
    }
    
        
}

