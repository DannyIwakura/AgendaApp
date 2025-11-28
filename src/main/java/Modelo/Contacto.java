package Modelo;


public class Contacto {
    private String nombre;
    private String apellidos;
    private String telefono;
    private String correo;
    private String web;
    private String imagenPath;

    public Contacto () {
        
    }
    
    public Contacto(String nombre, String apellidos, String telefono, String correo, String web,
            String imagenPath) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.web = web;
        this.imagenPath = imagenPath;
    }

    public void setWeb(String web) {
        this.web = web;
    }

    public String getWeb() {
        return web;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public String getImagenPath() {
        return imagenPath;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public void setImagenPath(String imagenPath) {
        this.imagenPath = imagenPath;
    }

    @Override
    public String toString() {
        return "Contacto{" + "nombre=" + nombre + ", apellidos=" + apellidos + ", telefono=" + telefono + ", correo=" + correo + ", web=" + web + ", imagenPath=" + imagenPath + '}';
    }
    
    
}
