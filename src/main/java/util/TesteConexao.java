package util;


import java.sql.Connection;
import util.Conexao;

public class TesteConexao {

    public static void main(String[] args) {

        try {

            Connection con = Conexao.conectar();

            System.out.println("Conectado com sucesso!");

            con.close();

        } catch (Exception e) {

            System.out.println("Erro ao conectar:");
            e.printStackTrace();

}
    }
}