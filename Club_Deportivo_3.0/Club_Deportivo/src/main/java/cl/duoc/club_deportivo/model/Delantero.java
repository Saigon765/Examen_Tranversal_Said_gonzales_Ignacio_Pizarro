package cl.duoc.club_deportivo.model;

public class Delantero extends Jugador implements RegistraRendimiento
{
    public static String TIPO = "Delantero";
    private static final int GOLES_MIN_BONO = 10;
    private static final int BONO_GOLEADOR = 20000;
    private double velocidadPunta;
    private int rematesArco;

    public Delantero(int id, String codigoFicha, String nombreCompleto, String paisOrigen, int edad, String piernaHabil, int sueldoBase, int bonusGol, int bonusAsistencia, int goles, int asistencias, boolean estado, Representante representante, double velocidadPunta, int rematesArco) {
        super(id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil, sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado, representante);
        this.velocidadPunta = velocidadPunta;
        this.rematesArco = rematesArco;
    }

    public static String getTIPO() {
        return TIPO;
    }

    public static void setTIPO(String TIPO) {
        Delantero.TIPO = TIPO;
    }

    public double getVelocidadPunta() {
        return velocidadPunta;
    }

    public void setVelocidadPunta(double velocidadPunta) {
        if(velocidadPunta < 20.0 || velocidadPunta >40.0){
            throw new IllegalArgumentException("la velocidad de punta no debe ser menor a los 20.0 ni superar los 40.0");
        }
        this.velocidadPunta = velocidadPunta;
    }

    public int getRematesArco() {
        return rematesArco;
    }

    public void setRematesArco(int rematesArco) {
        if(rematesArco < 0){
            throw new IllegalArgumentException("los remates al arco no pueden ser negativos");
        }
        this.rematesArco = rematesArco;
    }
    @Override
    public int calcularRemuneracionTotal(){
        int total = calcularBonosRendimiento();
        if(getGoles() >= GOLES_MIN_BONO){
            total += BONO_GOLEADOR;
        }
        return total;
    }
    @Override
    public void registrarGol(){
        setGoles(getGoles() +1);
    }
    @Override
    public void registraAsistencia(){
        setAsistencias(getAsistencias() + 1);
    }
    @Override
    public String getTipo(){
        return TIPO;
    }
}
