
package com.mycompany.proyectocrud.principal;

import com.mycompany.proyectocrud.dao.UsuarioDAO;
import com.mycompany.proyectocrud.modelo.Usuario;
import com.mycompany.proyectocrud.modelo.Usuarioop;
import java.util.List;


public class Main {
    
    public static void main(String[] args){
    
    UsuarioDAO dao = new UsuarioDAO();
    
    //dao.insertaradm(new Usuario("1234", "Brayan", "bravo", "Administrativo", "Analista", "no", "cr30", "321", "Compensar", "camilo@gmail", "45677", "12-6-25", "bccamilo", "1234"));
    
    
    
   dao.insertarop(new Usuarioop("1234", "Brayan", "bravo", "153858", "Padron", "no", "cr30", "321", "Compensar", "camilo@gmail", "45677", "12-6-25", "bccamilo", "1234"));
    
  
    //generar la lista de usuarios admiistrativos
   // List<Usuario> lista = dao.listaradm();
    
    //for (Usuario u : lista){
        
       // System.out.println("Nombre: " + u.getIdentificacion() + 
         //                  "  clave:" + u.getNombre() +
         //                  "  clave:" + u.getApellido() +
         //                  "  clave:" + u.getArea() +
         //                  "  clave:" + u.getCargo() +
          //                 "  clave:" + u.getRestriccion() +
           //                "  clave:" + u.getDireccion() +
             //              "  clave:" + u.getCelular() +
             //              "  clave:" + u.getEps() +
             //              "  clave:" + u.getCorreo() +
             //              "  clave:" + u.getCelular_contacto() +
             //              "  clave:" + u.getFechaingreso() +
             //              "  clave:" + u.getUsuario() +
             //              "  clave:" + u.getClave());
    //}
    
    
    //generar la lista de usuarios admiistrativos
    //List<Usuarioop> listaop = dao.listarop();
    
    //for (Usuarioop uop : listaop){
        
      //    System.out.println("Nombre: " + uop.getIdentificacion() + 
        //                   "  clave:" + uop.getNombre() +
         //                  "  clave:" + uop.getApellido() +
         //                  "  clave:" + uop.getCodigo() +
         //                  "  clave:" + uop.getTipologia() +
         //                  "  clave:" + uop.getRestriccion() +
         //                  "  clave:" + uop.getDireccion() +
         //                  "  clave:" + uop.getCelular() +
         //                  "  clave:" + uop.getEps() +
         //                  "  clave:" + uop.getCorreo() +
         //                  "  clave:" + uop.getCelular_contacto() +
         //                  "  clave:" + uop.getFechaingreso() +
         //                  "  clave:" + uop.getUsuario() +
         //                  "  clave:" + uop.getClave());
   // }
    
    
    // actualizar usuario administrativo
   // dao.actualizaradm("1234", "yaz", "yate", "Operaciones", "Tec-Op", "No", "call32", "456", "Compensar", "yaz@gmail", "999", "12-12-22", "yaz", "1235");
    
   
   
   
    // actualizar usuario operador
    //dao.actualizarop("1234", "Diego", "yate", "Operaciones", "105026", "Buseta", "call32", "456", "Compensar", "yaz@gmail", "999", "12-12-22", "yaz", "1235");
    
    
    
    //eliminar usuario administrativo
     //dao.eliminaradm("1234");
    
     
     
     //eliminar usuario operador
    // dao.eliminarop("1234");
    
    
    
    }
    
    
    
    
    
    
}
