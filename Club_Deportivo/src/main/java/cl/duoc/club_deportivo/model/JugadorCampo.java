package cl.duoc.club_deportivo.model;

public class JugadorCampo extends Jugador implements RegistraRendimiento
{
    public static final String TIPO = "Jugador Campo";
    private static final int BONO_AMBIDIESTRO = 10000;
    private static final int DESCUENTO_BAJA_PRECISION = 5000;
    private static final double PRECISION_MINIMA = 60.0;

    private String posicion;
    private double precisionPases;

    public JugadorCampo(int id, String codigoFicha, String nombreCompleto, String paisOrigen, int edad, String piernaHabil, int sueldoBase, int bonusGol, int bonusAsistencia, int goles, int asistencias, boolean estado, Representante representante, String posicion, double precisionPases) {
        super(id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil, sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado, representante);
        this.posicion = posicion;
        this.precisionPases = precisionPases;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        if(posicion == null || posicion.trim().isEmpty()){
            throw new IllegalArgumentException("La posicion no puede ser nulo ni vacio.");
        }
        this.posicion = posicion;
    }

    public double getPrecisionPases() {
        return precisionPases;
    }

    public void setPrecisionPases(double precisionPases) {
        if(precisionPases < 0.0 || precisionPases > 100.0){
            throw new IllegalArgumentException("La precision de pases debe estar entre 0% y 100%");
        }
        this.precisionPases = precisionPases;
    }
    @Override
    public int calcularRemuneracionTotal(){
        int total = calcularBonosRendimiento();
        if("Ambidiestra".equalsIgnoreCase(getPiernaHabil())){
            total += BONO_AMBIDIESTRO;
        }
        if(precisionPases < PRECISION_MINIMA){
            total -= DESCUENTO_BAJA_PRECISION;
        }
        return total;
    }
    @Override
    public void registrarGol()
    {
        setGoles(getGoles() + 1);
    }
    @Override
    public void registraAsistencia()
    {
        setAsistencias(getAsistencias()+1);
    }

    @Override
    public String getTipo(){
        return TIPO;
    }
}
