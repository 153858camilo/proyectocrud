
package com.mycompany.proyectocrud.modelo;


public class Usuarioop {
    //atributos
    private String identificacion;
    private String nombre;
    private String apellido;
    private String codigo;
    private String tipologia;
    private String restriccion;
    private String direccion;
    private String celular;
    private String eps;
    private String correo;
    private String celular_contacto;
    private String fechaingreso;
    private String usuario;
    private String clave;

    public Usuarioop() {
    }

    public Usuarioop(String identificacion, String nombre, String apellido, String codigo, String tipologia, String restriccion, String direccion, String celular, String eps, String correo, String celular_contacto, String fechaingreso, String usuario, String clave) {
        this.identificacion = identificacion;
        this.nombre = nombre;
        this.apellido = apellido;
        this.codigo = codigo;
        this.tipologia = tipologia;
        this.restriccion = restriccion;
        this.direccion = direccion;
        this.celular = celular;
        this.eps = eps;
        this.correo = correo;
        this.celular_contacto = celular_contacto;
        this.fechaingreso = fechaingreso;
        this.usuario = usuario;
        this.clave = clave;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipologia() {
        return tipologia;
    }

    public void setTipologia(String tipologia) {
        this.tipologia = tipologia;
    }

    public String getRestriccion() {
        return restriccion;
    }

    public void setRestriccion(String restriccion) {
        this.restriccion = restriccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEps() {
        return eps;
    }

    public void setEps(String eps) {
        this.eps = eps;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getCelular_contacto() {
        return celular_contacto;
    }

    public void setCelular_contacto(String celular_contacto) {
        this.celular_contacto = celular_contacto;
    }

    public String getFechaingreso() {
        return fechaingreso;
    }

    public void setFechaingreso(String fechaingreso) {
        this.fechaingreso = fechaingreso;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
}
