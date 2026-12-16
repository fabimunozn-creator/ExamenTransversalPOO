package cl.duoc.invaderzgames.repository;

import cl.duoc.invaderzgames.model.Cliente;
import cl.duoc.invaderzgames.model.ConsolaRetro;
import cl.duoc.invaderzgames.model.Renta;
import cl.duoc.invaderzgames.model.Videojuego;
import cl.duoc.invaderzgames.utils.Conexion;

import javax.xml.transform.Result;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class InvadergamesRepository {
    private Connection coneLocal;

    public InvadergamesRepository() {
    }

    // CRUD:
    public boolean agregarRenta(Renta r) throws SQLException {
        boolean resp = false;
        Cliente existente = obtenerCliente(r.getCliente().getRut());
        Cliente cli = r.getCliente();
        try {
            coneLocal = new Conexion().getCone();


            String sql2insert = "insert into cliente(rut, nombre_completo, telefono, correo)\n" +
                    "values(?,?,?,?)";
            String sql2update = "update cliente set nombre_completo=?, telefono=?, correo=? where rut=?";
            if(existente == null){
                try {
                    PreparedStatement ps2 = coneLocal.prepareStatement(sql2insert);
                    ps2.setString(1, cli.getRut());
                    ps2.setString(2, cli.getNombreCompleto());
                    ps2.setString(3, cli.getTelefono());
                    ps2.setString(4, cli.getCorreo());
                    ps2.executeUpdate();
                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            }else {
                try {
                    PreparedStatement ps2 = coneLocal.prepareStatement(sql2update);

                    ps2.setString(1, cli.getNombreCompleto());
                    ps2.setString(2, cli.getTelefono());
                    ps2.setString(3, cli.getCorreo());
                    ps2.setString(4, cli.getRut());
                    ps2.executeUpdate();
                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            }
            String sql = "INSERT INTO renta(id, nombre_producto, plataforma, dias_arriendo, fecha_arriendo, estado_arriendo, precio_por_dia, tipo, formato, genero, incluye_manual, cantidad_controles, tipo_cableado, rut_cliente)\n" +
                         "VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)\n";
            PreparedStatement ps = coneLocal.prepareStatement(sql);


            ps.setString(1, r.getId());

            ps.setString(2, r.getNombreProducto());
            ps.setString(3, r.getPlataforma());
            ps.setInt(4, r.getDiasArriendo());
            ps.setDate(5, Date.valueOf(r.getFechaArriendo()));
            ps.setString(6, r.getEstadoArriendo());
            ps.setInt(7, r.getPrecioPorDia());

            if (r instanceof Videojuego vj) {
                ps.setString(8, "Videojuego");
                ps.setString(9, vj.getFormato());
                ps.setString(10, vj.getGenero());
                ps.setBoolean(11, vj.isIncluyeManual());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (r instanceof ConsolaRetro cr) {
                ps.setString(8, "ConsolaRetro");
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
                ps.setInt(12, cr.getCantidadControles());
                ps.setString(13, cr.getTipoCableado());
            }

            ps.setString(14, cli.getRut());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean modificarRenta(Renta r) throws SQLException {
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE renta\n" +
                         "SET nombre_producto=?, plataforma=?, dias_arriendo=?, fecha_arriendo=?, estado_arriendo=?, precio_por_dia=?, tipo=?, formato=?, genero=?, incluye_manual=?, cantidad_controles=?, tipo_cableado=?, rut_cliente=?\n" +
                         "WHERE id=?\n";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, r.getNombreProducto());
            ps.setString(2, r.getPlataforma());
            ps.setInt(3, r.getDiasArriendo());
            ps.setDate(4, Date.valueOf(r.getFechaArriendo()));
            ps.setString(5, r.getEstadoArriendo());
            ps.setInt(6, r.getPrecioPorDia());

            if (r instanceof Videojuego vj) {
                ps.setString(7, "Videojuego");
                ps.setString(8, vj.getFormato());
                ps.setString(9, vj.getGenero());
                ps.setBoolean(10, vj.isIncluyeManual());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (r instanceof ConsolaRetro cr) {
                ps.setString(7, "ConsolaRetro");
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setInt(11, cr.getCantidadControles());
                ps.setString(12, cr.getTipoCableado());
            }

            ps.setString(13, r.getCliente().getRut());
            ps.setString(14, r.getId());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean eliminarRenta(String id) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "DELETE FROM renta\n" +
                         "WHERE id=?\n";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, id);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public ArrayList<Renta> obtenerRentas() throws SQLException {
        ArrayList<Renta> rentas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM renta";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Renta r = null;

                String id = rs.getString("id");
                String nombreProducto = rs.getString("nombre_producto");

                String plataforma = rs.getString("plataforma");

                int diasArriendo = rs.getInt("dias_arriendo");

                LocalDate fechaArriendo = rs.getDate("fecha_arriendo").toLocalDate();

                String estadoArriendo = rs.getString("estado_arriendo");

                int precioPorDia = rs.getInt("precio_por_dia");


                Cliente cliente = null;
                String rut = rs.getString("rut_cliente");
                String sqlCli = "select * from cliente where rut = ?";
                PreparedStatement psCli = coneLocal.prepareStatement(sqlCli);
                psCli.setString(1, rut);
                ResultSet rsCli = psCli.executeQuery();
                if (rsCli.next()){
                    cliente = new Cliente( //Esto es nuevo porque el profe no lo enseñó así
                            rsCli.getString("rut"),
                            rsCli.getString("nombre_completo"),
                            rsCli.getString("telefono"),
                            rsCli.getString("correo")
                    );
                }

                String tipo = rs.getString("tipo");

                if (tipo.equals("Videojuego")) {
                    String formato = rs.getString("formato");

                    String genero = rs.getString("genero");

                    boolean incluyeManual = rs.getBoolean("incluye_manual");

                    r = new Videojuego(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente, formato, genero, incluyeManual);

                } else if(tipo.equals("ConsolaRetro")){
                    int cantidadControles = rs.getInt("cantidad_controles");

                    String tipoCableado = rs.getString("tipo_cableado");

                    r = new ConsolaRetro(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente, cantidadControles, tipoCableado);
                }
                boolean seLogro = rentas.add(r);
                if (!seLogro){
                    throw new IllegalStateException("Algo pasó");
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return rentas;
    }

    public Renta obtenerRenta(String id) throws SQLException {
        Renta r = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM renta WHERE id=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String nombreProducto = rs.getString("nombre_producto");
                String plataforma = rs.getString("plataforma");
                int diasArriendo = rs.getInt("dias_arriendo");
                LocalDate fechaArriendo = rs.getDate("fecha_arriendo").toLocalDate();
                String estadoArriendo = rs.getString("estado_arriendo");
                int precioPorDia = rs.getInt("precio_por_dia");

                Cliente cli = null;
                String rut = rs.getString("rut_cliente");
                String sqlCli = "select * from cliente where rut = ?";
                PreparedStatement psCli = coneLocal.prepareStatement(sqlCli);
                psCli.setString(1, rut);
                ResultSet rsCli = psCli.executeQuery();
                if (rsCli.next()){
                    cli = new Cliente( //Esto es nuevo porque el profe no lo enseñó así
                            rsCli.getString("rut"),
                            rsCli.getString("nombre_completo"),
                            rsCli.getString("telefono"),
                            rsCli.getString("correo")
                    );
                }

                String tipo = rs.getString("tipo");
                if (tipo.equals("Videojuego")) {
                    String formato = rs.getString("formato");
                    String genero = rs.getString("genero");
                    boolean incluyeManual = rs.getBoolean("incluye_manual");
                    r = new Videojuego(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cli, formato, genero, incluyeManual);
                } else {
                    int cantidadControles = rs.getInt("cantidad_controles");
                    String tipoCableado = rs.getString("tipo_cableado");
                    r = new ConsolaRetro(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cli, cantidadControles, tipoCableado);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            coneLocal.close();
        }
        return r;
    }

    public ArrayList<Cliente> obtenerClientes() throws SQLException{
        ArrayList<Cliente> clientes = new ArrayList<>();
        try{
            coneLocal = new Conexion().getCone();
            String sql = "select * from cliente";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            Cliente c = null;
            while (rs.next()){

                String rut = rs.getString("rut");
                String nom = rs.getString("nombre_completo");
                String telef = rs.getString("telefono");
                String correo = rs.getString("correo");

                c = new Cliente(rut,nom,telef,correo);
            }
            boolean seLogro = clientes.add(c);
            if (!seLogro){
                throw new IllegalStateException("Algo pasó");
            }
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }finally {
            coneLocal.close();
        }
        return clientes;
    }

    public Cliente obtenerCliente (String rut) throws SQLException{
        Cliente cli = null;
        try{
            coneLocal = new Conexion().getCone();
            String sqlParaCliente = "select * from cliente where rut = ?";
            PreparedStatement ps = coneLocal.prepareStatement(sqlParaCliente);

            ps.setString(1, rut);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                String nombre = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");

                cli = new Cliente(rut, nombre, telefono, correo);
            }
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        } finally {
            coneLocal.close();
        }
        return cli;
    }
}
