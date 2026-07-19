package modelo;

import conexion.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDAO {

    Connection con;
    PreparedStatement ps;
    ResultSet rs;

    // LISTAR
    public List<Alumno> listar() {

        List<Alumno> lista = new ArrayList<>();

        String sql = "SELECT * FROM alumno";

        try {

            con = Conexion.getConexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {

                Alumno a = new Alumno();

                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setApellido(rs.getString("apellido"));
                a.setEdad(rs.getInt("edad"));
                a.setCorreo(rs.getString("correo"));
                a.setCarrera(rs.getString("carrera"));

                lista.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // AGREGAR
    public void agregar(Alumno a) {

        String sql = "INSERT INTO alumno(nombre,apellido,edad,correo,carrera) VALUES(?,?,?,?,?)";

        try {

            con = Conexion.getConexion();

            ps = con.prepareStatement(sql);

            ps.setString(1, a.getNombre());
            ps.setString(2, a.getApellido());
            ps.setInt(3, a.getEdad());
            ps.setString(4, a.getCorreo());
            ps.setString(5, a.getCarrera());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ELIMINAR
    public void eliminar(int id) {

        String sql = "DELETE FROM alumno WHERE id=?";

        try {

            con = Conexion.getConexion();

            ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}