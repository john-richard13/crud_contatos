/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ipest
 */
public class ContatoModel {
    public void inserir(String nome, String email, String telefone) {
        String sql = "INSERT INTO contato (nome, email, telefone) VALUES (?, ?, ?)";
        try{
            Connection conectar = Conexao.conectar();
            
            PreparedStatement ps = conectar.prepareStatement(sql);
            
            //O comando abaixo preenche cada ? na ordem (1, 2, 3) com os parâmetros recebidos;
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, telefone);
            
            //Vamos executar o comando (INSERT, UPDATE e/ou DELETE);
            ps.executeUpdate();
            
            //Encerra os comandos abertos;
            ps.close();
            conectar.close();
        } catch (Exception erro) {
            System.out.println("Erro ao inserir: " + erro.getMessage());
        }
    }
    
    public void listar(DefaultTableModel tabela) {
        String sql = "SELECT id, nome, email, telefone FROM contato ORDER BY nome";
        try{
            Connection conectar = Conexao.conectar();
            PreparedStatement ps = conectar.prepareStatement(sql);
            
            //Esse próximo comando, exectureQuery, é usado no SLECT e devolve as linhas encontradas;
            ResultSet rs = ps.executeQuery();
            
            //Já o .setRowCount apaga das linhas antigas da tabela antes de preenchê-las;
            tabela.setRowCount(0);
            
            //rs.next() vai para a próxima linha, devolvendo false quando acabam as linhas;
            while(rs.next()) {
                //Aqui estabelecemos um loop de repetição que será exucatado enquanto for verdadeiro;
                Object[] linha = new Object[4];
                linha[0] = rs.getInt("id");
                linha[1] = rs.getString("nome");
                linha[2] = rs.getString("email");
                linha[3] = rs.getString("telefone");
                
                //Para add linha na tabela, usamos;
                tabela.addRow(linha);
            }
            
            //Fechando os comandos;
            rs.close();
            ps.close();
            conectar.close();
        } catch (Exception erro) {
            System.out.println("Erro ao listar: " + erro.getLocalizedMessage());
        }
    }
    
    public void atualizar(int id, String nome, String email, String telefone) {
        String sql = "UPDATE contato SET nome = ?, email = ?, telefone = ?" + "WGERE id = ?";
        
        try{
            Connection conectar = Conexao.conectar();
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setString(1, nome);
            ps.setString(2, email);
            ps.setString(3, telefone);
            ps.setInt(4, id);
            
            //Encerrando os comandos;
            ps.close();
            conectar.close();
        } catch (Exception erro) {
            System.out.println("Erro ao atualizar: " + erro.getLocalizedMessage());
        }
    }
    
    public void excluir(int id) {
        String sql = "DELETE FROM contato WHERE id = ?";
        try{
            Connection conectar = Conexao.conectar();
            PreparedStatement ps = conectar.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            
            //Encerrando os comandos;
            ps.close();
            conectar.close();
        } catch (Exception erro) {
            System.out.println("Erro ao excluir: " + erro.getMessage());
        }
    }
}
