public class Persona {

    private int id;
    private String nombre;
    private String email;



// CONSTRUCT
    public Persona(){

    }
    public Persona (int id, String nombre, String email){
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }
    public Persona (String nombre, String email){
        this.nombre = nombre;
        this.email = email;
    }
    public String mostrarInfo() {
        return "ID: " + id +
                ", Nombre: " + nombre +
                ", Email: " + email;
    }




    /// MET
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id=id;
    }
    public String getNombre() {
        return nombre;
    }
    public String setNombre(String nombre) {
        this.nombre=nombre;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }








}
