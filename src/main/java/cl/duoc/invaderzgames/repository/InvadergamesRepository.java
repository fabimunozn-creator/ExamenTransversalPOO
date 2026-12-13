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
        Cliente cli = null;
        try {
            coneLocal = new Conexion().getCone();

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
            String dml = "select * from cliente where rut = ?";
            ResultSet rs = ps2.executeQuery(dml);

            ps.setString(14, rs.getString(1));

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

    public boolean modificarRenta(Renta r) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = "UPDATE renta\n" +
                         "SET nombre_producto=?, plataforma=?, dias_arriendo=?, fecha_arriendo=?, estado_arriendo=?, precio_por_dia=?, tipo=?, formato=?, genero=?, incluye_manual=?, cantidad_controles=?, tipo_cableado=?\n" +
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
            String sql = "SELECT * FROM renta";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Renta r;
                String id = rs.getString("id");
                String nombreProducto = rs.getString("nombre_producto");
                String plataforma = rs.getString("plataforma");
                int diasArriendo = rs.getInt("dias_arriendo");
                LocalDate fechaArriendo = rs.getDate("fecha_arriendo").toLocalDate();
                String estadoArriendo = rs.getString("estado_arriendo");
                int precioPorDia = rs.getInt("precio_por_dia");

                Cliente cli;
                String rut = rs.getString("rut_cliente");
                cli = new Cliente(getRut(rut));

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
                rentas.add(r);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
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

                String tipo = rs.getString("tipo");
                if (tipo.equals("VIDEOJUEGO")) {
                    String formato = rs.getString("formato");
                    String genero = rs.getString("genero");
                    boolean incluyeManual = rs.getBoolean("incluye_manual");
                    r = new Videojuego(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, formato, genero, incluyeManual);
                } else {
                    int cantidadControles = rs.getInt("cantidad_controles");
                    String tipoCableado = rs.getString("tipo_cableado");
                    r = new ConsolaRetro(id, nombreProducto, plataforma, diasArriendo, fechaArriendo, estadoArriendo, precioPorDia, cantidadControles, tipoCableado);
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
