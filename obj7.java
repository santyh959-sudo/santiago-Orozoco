public class obj7 {
    private String Nombre;
    private String Apellido;
    private int Carnet;
    private int Semestre;
    private Double Promedio;
    private String Grupo;
    
    public obj7() {
    }

    public obj7(String nombre, String apellido, int carnet, int semestre, Double promedio, String grupo) {
        Nombre = nombre;
        Apellido = apellido;
        Carnet = carnet;
        Semestre = semestre;
        Promedio = promedio;
        Grupo = grupo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getApellido() {
        return Apellido;
    }

    public void setApellido(String apellido) {
        Apellido = apellido;
    }

    public int getCarnet() {
        return Carnet;
    }

    public void setCarnet(int carnet) {
        Carnet = carnet;
    }

    public int getSemestre() {
        return Semestre;
    }

    public void setSemestre(int semestre) {
        Semestre = semestre;
    }

    public Double getPromedio() {
        return Promedio;
    }

    public void setPromedio(Double promedio) {
        Promedio = promedio;
    }

    public String getGrupo() {
        return Grupo;
    }

    public void setGrupo(String grupo) {
        Grupo = grupo;
    }

    
}
