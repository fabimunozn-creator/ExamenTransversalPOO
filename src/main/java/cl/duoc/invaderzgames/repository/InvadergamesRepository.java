package cl.duoc.invaderzgames.repository;

import cl.duoc.invaderzgames.model.Cliente;
import cl.duoc.invaderzgames.model.ConsolaRetro;
import cl.duoc.invaderzgames.model.Renta;
import cl.duoc.invaderzgames.model.Videojuego;
import cl.duoc.invaderzgames.utils.Conexion;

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
        Cliente cli = r.getCliente();
        try {
            coneLocal = new Conexion().getCone();

            /*
            String sql2 = "insert into cliente(rut, nombre_completo, telefono, correo)\n" +
                            "values(?,?,?,?)";
            PreparedStatement ps2 = coneLocal.prepareStatement(sql2);
            ps2.setString(1, cli.getRut());
            ps2.setString(2, cli.getNombreCompleto());
            ps2.setString(3, cli.getTelefono());
            ps2.setString(4, cli.getCorreo());

            int i2 = ps2.executeUpdate();
            if (i2 == 1) {
                resp = true;
            }
            */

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
                ps.setString(8, "VIDEOJUEGO");
                ps.setString(9, vj.getFormato());
                ps.setString(10, vj.getGenero());
                ps.setBoolean(11, vj.isIncluyeManual());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.VARCHAR);
            } else if (r instanceof ConsolaRetro cr) {
                ps.setString(8, "CONSOLA");
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.BOOLEAN);
                ps.setInt(12, cr.getCantidadControles());
                ps.setString(13, cr.getTipoCableado());
            }
            /*
            String dml = "select * from cliente where rut = ?";
            ResultSet rs = ps2.executeQuery(dml);



            ps.setString(14, rs.getString(1));
            */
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
                ps.setString(7, "VIDEOJUEGO");
                ps.setString(8, vj.getFormato());
                ps.setString(9, vj.getGenero());
                ps.setBoolean(10, vj.isIncluyeManual());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
            } else if (r instanceof ConsolaRetro cr) {
                ps.setString(7, "CONSOLA");
                ps.setNull(8, Types.VARCHAR);
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.BOOLEAN);
                ps.setInt(11, cr.getCantidadControles());
                ps.setString(12, cr.getTipoCableado());
            }

            ps.setString(13, r.getId());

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
            System.out.println("conelocal");
            String sql = "SELECT * FROM renta";
            System.out.println("sql");
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            System.out.println("ps");
            ResultSet rs = ps.executeQuery();
            System.out.println("query");
            while (rs.next()) {
                Renta r = null;

                String id = rs.getString("id");
                System.out.println(id);

                String nombreProducto = rs.getString("nombre_producto");
                System.out.println(nombreProducto);

                String plataforma = rs.getString("plataforma");
                System.out.println(plataforma);

                int diasArriendo = rs.getInt("dias_arriendo");
                System.out.println(diasArriendo);

                LocalDate fechaArriendo = rs.getDate("fecha_arriendo").toLocalDate();
                System.out.println(fechaArriendo);

                String estadoArriendo = rs.getString("estado_arriendo");
                System.out.println(estadoArriendo);

                int precioPorDia = rs.getInt("precio_por_dia");
                System.out.println(precioPorDia);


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
                System.out.println(tipo);

                if (tipo.equals("Videojuego")) {
                    String formato = rs.getString("formato");
                    System.out.println(formato);

                    String genero = rs.getString("genero");
                    System.out.println(genero);

                    boolean incluyeManual = rs.getBoolean("incluye_manual");
                    System.out.println(incluyeManual);

                    r = new Videojuego(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente, formato, genero, incluyeManual);
                    System.out.println(r);

                } else if(tipo.equals("ConsolaRetro")){
                    int cantidadControles = rs.getInt("cantidad_controles");
                    System.out.println(cantidadControles);

                    String tipoCableado = rs.getString("tipo_cableado");
                    System.out.println(tipoCableado);

                    r = new ConsolaRetro(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cliente, cantidadControles, tipoCableado);
                    System.out.println(r);
                }
                boolean seLogro = rentas.add(r);
                if (!seLogro){
                    System.out.println("Algo pasó");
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
                            rsCli.getString(rut),
                            rsCli.getString("nombre_completo"),
                            rsCli.getString("telefono"),
                            rsCli.getString("correo")
                    );
                }

                String tipo = rs.getString("tipo");
                if (tipo.equals("VIDEOJUEGO")) {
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
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return r;
    }
}
