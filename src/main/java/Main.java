import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Conexao conexao = new Conexao();
        Connection connection = conexao.conectar();
        String sql;
        PreparedStatement ps;
        ResultSet rs;

        //inserção
        sql = "insert into java_categoria(categoria) values(?)";
        try{
            ps = connection.prepareStatement(sql);
            ps.setString(1,"cigarro");
            //ps.execute();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }

        //select
        sql = "select * from java_categoria";
        try{
            ps = connection.prepareStatement(sql);
            rs = ps.executeQuery();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
