/*
 * Jugador.java
 *
 * Created on 10 de enero de 2004, 17:19
 */

/**
 *
 * @author  ribadas
 */
public class Jugador {
    
    private Estrategia _estrategia;
    private int _identificador;
    private int estadosPartida;
    private long tiempoPartida;
    private int movimientosPartida;
    private int estadosPartidas;
    private long tiempoPartidas;
    private int movimientosPartidas;

    
    /** Creates a new instance of Jugador */
    public Jugador() {
    }
    
    public Jugador(int identificador) {
        _identificador = identificador;
    }
    
    public void establecerEstrategia(Estrategia estrategia) {
        _estrategia = estrategia;
    }
    
    public int obtenerJugada(Tablero tablero) {
        return(_estrategia.buscarMovimiento(tablero, _identificador));
    }
    
    public int getIdentificador() {
        return(_identificador);
    }
    
    public static final int alternarJugador(int jugadorActual) {
        return(((jugadorActual%2)+1));  // Alterna entre jugador 1 y 2
    }

    // Incrementa los estados de la partida
    public void incrementarEstadosPartida(int estadosMediosMovimiento){
        this.estadosPartida +=  estadosMediosMovimiento;
    }

    // Reinicia los estados de la partida
    public void reiniciarEstadosPartida(){
        this.estadosPartida=  0;
    }

    // Devuelve los estados de la partida
    public int getEstadosPartida(){
        return estadosPartida;
    }

    // Incrementa los movimientos de la partida
    public void incrementarMovsPartida (){
        this.movimientosPartida ++;
    }

    // Reinicia los movimientos de la partida
    public void reiniciarMovsPartida (){
        this.movimientosPartida = 0;
    }

    // Devuelve los movimientos de la partida
    public int getMovsPartida (){
        return movimientosPartida;
    }

    // Incrementa el tiempo de la partida
    public void incrementarTiempoPartida (long tiempoMov){
        this.tiempoPartida += tiempoMov;
    }

    // Reinicia el tiempo de la partida
    public void reiniciarTiempoPartida (){
        this.tiempoPartida = 0;
    }

    // Devuelve el tiempo de la partida
    public long getTiempoPartida (){
        return tiempoPartida;
    }

    // Incrementa los estados medios de las partidas
    public void incrementarEstadosPartidas(int estadosMediosPartida){
        this.estadosPartidas +=  estadosMediosPartida;
    }

    // Devuelve los estados medios de las partidas
    public int getEstadosPartidas(){
        return estadosPartidas;
    }

    // Incrementa los movimientos medios de las partidas
    public void incrementarMovsPartidas (int movsMediosPartida){
        this.movimientosPartidas += movsMediosPartida;
    }

    // Devuelve los movimientos medios de las partidas
    public int getMovsPartidas (){
        return movimientosPartidas;
    }

    // Incrementa el tiempo medio de las partidas
    public void incrementarTiempoPartidas (long tiempoMedioPartida){
        this.tiempoPartidas += tiempoPartida;
    }

    // Devuelve el tiempo medio de las partidas
    public long getTiempoPartidas (){
        return tiempoPartidas;
    }
}