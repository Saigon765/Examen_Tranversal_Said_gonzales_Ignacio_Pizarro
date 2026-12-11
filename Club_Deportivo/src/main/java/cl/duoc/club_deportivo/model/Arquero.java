package cl.duoc.club_deportivo.model;

public class Arquero extends Jugador
{
    public static final String TIPO = "Arquero";
    private int alturaCm;
    private String tipoGuantes;

    public Arquero(int id, String codigoFicha, String nombreCompleto, String paisOrigen, int edad, String piernaHabil, int sueldoBase, int bonusGol, int bonusAsistencia, int goles, int asistencias, boolean estado, Representante representante, int alturaCm, String tipoGuantes) {
        super(id, codigoFicha, nombreCompleto, paisOrigen, edad, piernaHabil, sueldoBase, bonusGol, bonusAsistencia, goles, asistencias, estado, representante);
        this.alturaCm = alturaCm;
        this.tipoGuantes = tipoGuantes;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(int alturaCm) {
        if(alturaCm < 165 || alturaCm > 215){
            throw new IllegalArgumentException("la altura del arquero debe estar entre los 165 y 215cm");
        }
        this.alturaCm = alturaCm;
    }

    public String getTipoGuantes() {
        return tipoGuantes;
    }

    public void setTipoGuantes(String tipoGuantes) {
        if(tipoGuantes == null || tipoGuantes.trim().isEmpty()){
            throw new IllegalArgumentException("El tipo de guantes no puede estar vacio");
        }
        this.tipoGuantes = tipoGuantes;
    }
    @Override
    public int calcularRemuneracionTotal()
    {
         int base = calcularBonosRendimiento();
         if(alturaCm > 185){
             base += 15000;
         }

         return base;
    }
    @Override
    public String getTipo(){
        return TIPO;
    }
}
