
package com.mycompany.proyectocrud.dao;

import com.mycompany.proyectocrud.conexion.ConexionBD;
import com.mycompany.proyectocrud.modelo.Usuario;
import com.mycompany.proyectocrud.modelo.Usuarioop;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


public class UsuarioDAO {
    //metodo para insertar usuario en la BD administrativo
    public void insertaradm(Usuario usuario){
     
     //consulta preparada para inserta los datos   
    String sql = "INSERT INTO usuarioadm (identificacion, nombre, apellido, area, cargo, restriccion, direccion, celular, eps, correo, contacto_emergencia, fechaingreso, usuario, contrasena) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement ps = con.prepareStatement(sql)){
        
      //asignamos el dato al primer parametro de la consulta
      ps.setString(1, usuario.getIdentificacion());
      ps.setString(2, usuario.getNombre());
      ps.setString(3, usuario.getApellido());
      ps.setString(4, usuario.getArea());
      ps.setString(5, usuario.getCargo());
      ps.setString(6, usuario.getRestriccion());
      ps.setString(7, usuario.getDireccion());
      ps.setString(8, usuario.getCelular());
      ps.setString(9, usuario.getEps());
      ps.setString(10, usuario.getCorreo());
      ps.setString(11, usuario.getCelular_contacto());
      ps.setString(12, usuario.getFechaingreso());
      ps.setString(13, usuario.getUsuario());
      ps.setString(14, usuario.getClave());
      //ejecutamos la sentencia en la base de datos
      ps.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario ingresado correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al insertar el valor" + e.getMessage());
    }   
    
    }
    
    //metodo para insertar usuario en la BD administrativo
    public void insertarop(Usuarioop usuario){
     
     //consulta preparada para inserta los datos   
    String sql = "INSERT INTO usuarioop (identificacion, nombre, apellido, codigo, tipologia, restriccion, direccion, celular, eps, correo, contacto_emergencia, fechaingreso, usuario, contrasena) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement ps = con.prepareStatement(sql)){
        
      //asignamos el dato al primer parametro de la consulta
      ps.setString(1, usuario.getIdentificacion());
      ps.setString(2, usuario.getNombre());
      ps.setString(3, usuario.getApellido());
      ps.setString(4, usuario.getCodigo());
      ps.setString(5, usuario.getTipologia());
      ps.setString(6, usuario.getRestriccion());
      ps.setString(7, usuario.getDireccion());
      ps.setString(8, usuario.getCelular());
      ps.setString(9, usuario.getEps());
      ps.setString(10, usuario.getCorreo());
      ps.setString(11, usuario.getCelular_contacto());
      ps.setString(12, usuario.getFechaingreso());
      ps.setString(13, usuario.getUsuario());
      ps.setString(14, usuario.getClave());
      //ejecutamos la sentencia en la base de datos
      ps.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario ingresado correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al insertar el valor" + e.getMessage());
    }   
    
    }
    
    
    //metdo para listar los registros administrativos
    public List<Usuario> listaradm(){
    
        //se crea la lista para recuperar los usuarios 
    List<Usuario> listaadm = new ArrayList<>();
    
    //consulta de los registros de la base de datos
    String sql = "SELECT * FROM usuarioadm";
    
    //ejectuamos la consulta
    try (Connection con = ConexionBD.obtenerConexion();
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery(sql)){
        
        //recorremos cada registro
        while (rs.next()){
        //instancia de usuario
        Usuario usuarioadm = new Usuario();
        //obtiene el dato de nombre de la bd
            usuarioadm.setIdentificacion(rs.getString("identificacion"));
            usuarioadm.setNombre(rs.getString("nombre"));
            usuarioadm.setApellido(rs.getString("apellido"));
            usuarioadm.setArea(rs.getString("area"));
            usuarioadm.setCargo(rs.getString("cargo"));
            usuarioadm.setRestriccion(rs.getString("restriccion"));
            usuarioadm.setDireccion(rs.getString("direccion"));
            usuarioadm.setCelular(rs.getString("celular")); 
            usuarioadm.setEps(rs.getString("eps"));
            usuarioadm.setCorreo(rs.getString("correo"));
            usuarioadm.setCelular_contacto(rs.getString("contacto_emergencia"));
            usuarioadm.setFechaingreso(rs.getString("fechaingreso"));
            usuarioadm.setUsuario(rs.getString("usuario"));
            usuarioadm.setClave(rs.getString("contrasena"));
            
        
        //agregamos el usuario a la lista
        listaadm.add(usuarioadm);
        }
    
    } catch (SQLException e){
    System.out.println("Error al listar" + e.getMessage());
    }
    return listaadm;
    }//cierre del metodo
 
    
    //metdo para listar los registros operadores
    public List<Usuarioop> listarop(){
    
        //se crea la lista para recuperar los usuarios 
    List<Usuarioop> listaop = new ArrayList<>();
    
    //consulta de los registros de la base de datos
    String sql = "SELECT * FROM usuarioop";
    
    //ejectuamos la consulta
    try (Connection con = ConexionBD.obtenerConexion();
    Statement st = con.createStatement();
    ResultSet rs = st.executeQuery(sql)){
        
        //recorremos cada registro
        while (rs.next()){
        //instancia de usuario
        Usuarioop usuarioop = new Usuarioop();
        //obtiene el dato de nombre de la bd
            usuarioop.setIdentificacion(rs.getString("identificacion"));
            usuarioop.setNombre(rs.getString("nombre"));
            usuarioop.setApellido(rs.getString("apellido"));
            usuarioop.setCodigo(rs.getString("codigo"));
            usuarioop.setTipologia(rs.getString("tipologia"));
            usuarioop.setRestriccion(rs.getString("restriccion"));
            usuarioop.setDireccion(rs.getString("direccion"));
            usuarioop.setCelular(rs.getString("celular")); 
            usuarioop.setEps(rs.getString("eps"));
            usuarioop.setCorreo(rs.getString("correo"));
            usuarioop.setCelular_contacto(rs.getString("contacto_emergencia"));
            usuarioop.setFechaingreso(rs.getString("fechaingreso"));
            usuarioop.setUsuario(rs.getString("usuario"));
            usuarioop.setClave(rs.getString("contrasena"));
            
        
        //agregamos el usuario a la lista
        listaop.add(usuarioop);
        }
    
    } catch (SQLException e){
    System.out.println("Error al listar" + e.getMessage());
    }
    return listaop;
    }//cierre del metodo
 
    
      //metodo para actualizar usuario admiistrativo en la BD
    public void actualizaradm(String identificacion, String nombre, String apellido, String area, String cargo, String restriccion, String direccion, String celular, String eps, String correo, String celular_contacto, String fechaingreso, String usuario, String clave){
     
     //consulta preparada para inserta los datos   
    String sql = "UPDATE usuarioadm SET identificacion = ?, nombre = ?, apellido = ?, area = ?, cargo = ?, Restriccion = ?, direccion = ?, celular = ?, eps = ?, correo = ?, contacto_emergencia = ?, fechaingreso = ?, usuario = ?, contrasena = ? WHERE identificacion = ?";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement psac = con.prepareStatement(sql)){
        
      //asignamos la nueva clave en el priemr parametro
      
      
        psac.setString(1, identificacion);
        psac.setString(2, nombre);
        psac.setString(3, apellido);
        psac.setString(4, area);
        psac.setString(5, cargo);
        psac.setString(6, restriccion);
        psac.setString(7, direccion);
        psac.setString(8, celular);
        psac.setString(9, eps);
        psac.setString(10, correo);
        psac.setString(11, celular_contacto);
        psac.setString(12, fechaingreso);
        psac.setString(13, usuario);
        psac.setString(14, clave);
         psac.setString(15, identificacion);
      
      
      
      
      //ejecutamos la sentencia en la base de datos
      psac.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario actualizo correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al actualizar el valor" + e.getMessage());
    }   
    
    }
    
    
    
    //metodo para actualizar usuario operador en la BD
    public void actualizarop(String identificacion, String nombre, String apellido, String codigo, String tipologia, String restriccion, String direccion, String celular, String eps, String correo, String celular_contacto, String fechaingreso, String usuario, String clave){
     
     //consulta preparada para inserta los datos   
    String sql = "UPDATE usuarioop SET identificacion = ?, nombre = ?, apellido = ?, codigo = ?, tipologia = ?, Restriccion = ?, direccion = ?, celular = ?, eps = ?, correo = ?, contacto_emergencia = ?, fechaingreso = ?, usuario = ?, contrasena = ? WHERE identificacion = ?";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement psacop = con.prepareStatement(sql)){
        
      //asignamos la nueva clave en el priemr parametro
      
      
        psacop.setString(1, identificacion);
        psacop.setString(2, nombre);
        psacop.setString(3, apellido);
        psacop.setString(4, codigo);
        psacop.setString(5, tipologia);
        psacop.setString(6, restriccion);
        psacop.setString(7, direccion);
        psacop.setString(8, celular);
        psacop.setString(9, eps);
        psacop.setString(10, correo);
        psacop.setString(11, celular_contacto);
        psacop.setString(12, fechaingreso);
        psacop.setString(13, usuario);
        psacop.setString(14, clave);
         psacop.setString(15, identificacion);
      
      
      
      
      //ejecutamos la sentencia en la base de datos
      psacop.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario actualizo correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al actualizar el valor" + e.getMessage());
    }   
    
    }
    
     //metodo para eliminar usuario administrativo en la BD
    public void eliminaradm(String identificacion){
     
     //consulta preparada para inserta los datos   
    String sql = "DELETE FROM usuarioadm WHERE identificacion=?";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement psadm = con.prepareStatement(sql)){
             
      //asignamos el dato a eliminar al parametro de la consulta
      psadm.setString(1, identificacion);
      
      //ejecutamos la sentencia en la base de datos
      psadm.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario eliminado correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al eliminar el valor" + e.getMessage());
    }
    
    }
    
    
     //metodo para eliminar usuario administrativo en la BD
    public void eliminarop(String identificacion){
     
     //consulta preparada para inserta los datos   
    String sql = "DELETE FROM usuarioop WHERE identificacion=?";
    
    try (Connection con = ConexionBD.obtenerConexion();
     PreparedStatement psop = con.prepareStatement(sql)){
             
      //asignamos el dato a eliminar al parametro de la consulta
      psop.setString(1, identificacion);
      
      //ejecutamos la sentencia en la base de datos
      psop.executeUpdate();
      
      //imprimimos el mensaje de satisfacción
      System.out.print("Usuario eliminado correctamente");
      
        
    } catch(SQLException e){
    
        System.out.print("Error al eliminar el valor" + e.getMessage());
    }
    
    }
    
    
    
    
}
