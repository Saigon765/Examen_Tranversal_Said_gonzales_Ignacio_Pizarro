package cl.duoc.club_deportivo.model;

public abstract class Jugador
{
    private static final int EDAD_MINIMA = 16;
    private static final int EDAD_MAXIMA = 40;
    private static final int VALOR_MINIMO = 0;
    private int id;
    private String codigoFicha;
    private String nombreCompleto;
    private String paisOrigen;
    private int edad;
    private String piernaHabil;
    private int sueldoBase;
    private int bonusGol;
    private int bonusAsistencia;
    private int goles;
    private int asistencias;
    private boolean estado;
    private Representante representante;

    public Jugador(int id, String codigoFicha, String nombreCompleto, String paisOrigen, int edad, String piernaHabil, int sueldoBase, int bonusGol, int bonusAsistencia, int goles, int asistencias, boolean estado, Representante representante) {
        this.id = id;
        this.codigoFicha = codigoFicha;
        this.nombreCompleto = nombreCompleto;
        this.paisOrigen = paisOrigen;
        this.edad = edad;
        this.piernaHabil = piernaHabil;
        this.sueldoBase = sueldoBase;
        this.bonusGol = bonusGol;
        this.bonusAsistencia = bonusAsistencia;
        this.goles = goles;
        this.asistencias = asistencias;
        this.estado = estado;
        this.representante = representante;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoFicha() {
        return codigoFicha;
    }

    public void setCodigoFicha(String codigoFicha) {
        if(codigoFicha == null ||  codigoFicha.trim().isEmpty()){
            throw new IllegalArgumentException("el codigo no puede estar vacio");
        }
        this.codigoFicha = codigoFicha;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        if(nombreCompleto == null || nombreCompleto.trim().isEmpty()){
            throw new IllegalArgumentException("el nombre no puede estar vacio.");
        }
        this.nombreCompleto = nombreCompleto;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        if(paisOrigen == null || paisOrigen.trim().isEmpty()){
            throw new IllegalArgumentException("el pais origen no puede estar vacio.");
        }
        this.paisOrigen = paisOrigen;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if(edad < EDAD_MINIMA || edad > EDAD_MAXIMA){
            throw new IllegalArgumentException("la edad debe estar entre los 16 y los 40");
        }
        this.edad = edad;
    }

    public String getPiernaHabil() {
        return piernaHabil;
    }

    public void setPiernaHabil(String piernaHabil) {
        if(piernaHabil == null || piernaHabil.trim().isEmpty()){
            throw new IllegalArgumentException("la pierna habil no puede estar vacio");
        }
        String valor = piernaHabil.trim();
        if (!valor.equalsIgnoreCase("Derecha")
                && !valor.equalsIgnoreCase("Izquierda")
                && !valor.equalsIgnoreCase("Ambidiestra")) {
            throw new IllegalArgumentException("La pierna hábil debe ser Derecha, Izquierda o Ambidiestra.");
        }

        this.piernaHabil = piernaHabil;
    }

    public int getSueldoBase() {
        return sueldoBase;
    }

    public void setSueldoBase(int sueldoBase) {
        if(sueldoBase < VALOR_MINIMO){
            throw new IllegalArgumentException("el sueldo no puede estar en negativo");
        }
        this.sueldoBase = sueldoBase;
    }

    public int getBonusGol() {
        return bonusGol;
    }

    public void setBonusGol(int bonusGol) {
        if(bonusGol < 0){
            throw new IllegalArgumentException("el bonus del gol no puede ser negativo");
        }
        this.bonusGol = bonusGol;
    }

    public int getBonusAsistencia() {
        return bonusAsistencia;
    }

    public void setBonusAsistencia(int bonusAsistencia) {
        if(bonusAsistencia < 0){
            throw new IllegalArgumentException("el bonus por asistencia no puede ser negativo");
        }
        this.bonusAsistencia = bonusAsistencia;
    }

    public int getGoles() {
        return goles;
    }

    public void setGoles(int goles) {
        if(goles < 0){
            throw new IllegalArgumentException("los goles no pueden ser negativos");
        }
        this.goles = goles;
    }

    public int getAsistencias() {
        return asistencias;
    }

    public void setAsistencias(int asistencias) {
        if(asistencias < 0){
            throw new IllegalArgumentException("las asistencias no pueden ser negativas.");
        }
        this.asistencias = asistencias;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Representante getRepresentante() {
        return representante;
    }

    public void setRepresentante(Representante representante) {
        if(representante == null){
            throw new IllegalArgumentException("Debe asignar un representante al jugador");
        }
        this.representante = representante;
    }
    public abstract int calcularRemuneracionTotal();
    public int calcularBonosRendimiento(){
        return sueldoBase + (goles*bonusGol) + (asistencias*bonusAsistencia);
    }
    public abstract String getTipo();
}
