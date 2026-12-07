/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 *
 * @author ipest
 */
public class Conexao {
    //Vamos iniciar nosso código criando um método estático;
    public static Connection conectar() {
        try{
            //De acordo com o pdf, aqui estamos criando (ou abrindo) nosso arquivo agenda.db;
            Connection conectar = DriverManager.getConnection("jdbc:sqlite:agenda.db");
            
            //Agora, vamos criar o objeto que, dentro do código, envia os comandos ao banco SQL;
            Statement comandoSQL = conectar.createStatement();
            
            //Vamos criar a tabela contato
            String sql = "CREATE TABLE IF NOT EXISTS contato ("
                    + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + "nome TEXT, "
                    + "email TEXT, "
                    + "telefone TEXT)";
            comandoSQL.execute(sql);
            
            //Fecha o comando Statemente;
            comandoSQL.close();
            
            //Devolve a conexão aberta a quem o solicitou;
            return conectar;
        } catch (Exception erro) {
            //aqui tratamos as exceçoes e entendemos os motivos dos erros;
            System.out.println("Erro ao conectar: " + erro.getMessage());
            return null;
        }
    }
    
}
