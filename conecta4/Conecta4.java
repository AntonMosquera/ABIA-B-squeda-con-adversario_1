/*
 * Conecta4.java
 *
 */

/**
 *
 * @author  ribadas
 */
public class Conecta4 {
    
    private Jugador _jugador1;    
    private Jugador _jugador2;
    private Tablero _tablero;
    
    /** Creates a new instance of Conecta4 */
    public Conecta4() {
    }
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        cargarArgumentos(args);
        
        // Variables que almacenarán el porcentaje de partidas ganadas, perdidas o empatadas
        float partidasGanadasJ1 = 0;
        float partidasGanadasJ2 = 0;
        float partidasPerdidasJ1 = 0;
        float partidasPerdidasJ2 = 0;
        float empates = 0;
        
        // Número de partidas que se van a jugar
        float partidas = 100;

        // Descomentar esta línea si juega el humano
        // int partida = 1;

        // Crear jugadores y establecer estrategias
	    // Jugador 1: jugador humano
        Jugador jugador1 = new Jugador(1);
        // jugador1.establecerEstrategia(new EstrategiaAlfaBeta(new EvaluadorPonderado(), 4));
        jugador1.establecerEstrategia(new EstrategiaMiniMax(new EvaluadorAleatorio(), 4, jugador1));
        DEBUG("Jugador 1: humano\n");
       
        // Jugador 2: jugador minimax con evaluador aleatorio y prof. busqueda 4
        Jugador jugador2 = new Jugador(2);
        // jugador2.establecerEstrategia(new EstrategiaMiniMax(new EvaluadorAleatorio(), 4));
        jugador2.establecerEstrategia(new EstrategiaAlfaBeta(new EvaluadorPonderado(), 4, jugador2));
        DEBUG("Jugador 2: maquina (minimax con eval. aleatorio + prof. 4)\n");
       
        // Si el jugador i es el humano, comentar las líneas del jugador i, comentar el bucle for
        for (int partida = 0; partida < partidas; partida++){
            // Jugar
            System.err.println("Partida " + partida);
            System.err.println();
            Tablero tablero = new Tablero();
            tablero.inicializar();
            jugar(jugador1, jugador2, tablero);
                    
            // Mostrar resultados
            tablero.mostrar();
            if (tablero.hayEmpate()) {
                System.err.println();
                System.err.println("Metricas para la partida " + partida);
                System.out.println("RESULTADO: Empate");
                // IMPORTANTE: Comentar las líneas del jugador i si el jugador i es el humano
                // Printeamos el tiempo medio por movimiento y la media de nodos generados por movimiento de la partida
                System.out.println("El número medio de nodos explorados por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getEstadosPartida()/jugador1.getMovsPartida()));
                System.out.println("El número medio de nodos explorados por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getEstadosPartida()/jugador2.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getTiempoPartida()/jugador1.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getTiempoPartida()/jugador2.getMovsPartida()));
                System.err.println();
                
                // Sumamos al contador general de movimientos, estados y tiempo los valores medios de esta partida
                jugador1.incrementarMovsPartidas(jugador1.getMovsPartida());
                jugador1.incrementarEstadosPartidas(jugador1.getEstadosPartida());
                jugador1.incrementarTiempoPartidas(jugador1.getTiempoPartida());
                jugador2.incrementarMovsPartidas(jugador2.getMovsPartida());
                jugador2.incrementarEstadosPartidas(jugador2.getEstadosPartida());
                jugador2.incrementarTiempoPartidas(jugador2.getTiempoPartida());

                // Reiniciamos el tiempo, los estados y los movimientos de esta partida
                jugador1.reiniciarMovsPartida();
                jugador1.reiniciarTiempoPartida();
                jugador1.reiniciarEstadosPartida();
                jugador2.reiniciarMovsPartida();
                jugador2.reiniciarTiempoPartida();
                jugador2.reiniciarEstadosPartida();

                // Incrementamos el número de empates
                empates++;
            }
            if (tablero.ganaJ1()){
                System.err.println();
                System.err.println("Metricas para la partida " + partida);
                System.out.println("RESULTADO: Gana jugador 1");
                // IMPORTANTE: Comentar las líneas del jugador i si el jugador i es el humano
                // Printeamos el tiempo medio por movimiento y la media de nodos generados por movimiento de la partida
                System.out.println("El número medio de nodos explorados por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getEstadosPartida()/jugador1.getMovsPartida()));
                System.out.println("El número medio de nodos explorados por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getEstadosPartida()/jugador2.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getTiempoPartida()/jugador1.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getTiempoPartida()/jugador2.getMovsPartida()));
                System.err.println();



                // Sumamos al contador general de movimientos, estados y tiempo los valores medios de esta partida
                jugador1.incrementarMovsPartidas(jugador1.getMovsPartida());
                jugador1.incrementarEstadosPartidas(jugador1.getEstadosPartida());
                jugador1.incrementarTiempoPartidas(jugador1.getTiempoPartida());
                jugador2.incrementarMovsPartidas(jugador2.getMovsPartida());
                jugador2.incrementarEstadosPartidas(jugador2.getEstadosPartida());
                jugador2.incrementarTiempoPartidas(jugador2.getTiempoPartida());

                                // Reiniciamos el tiempo, los estados y los movimientos 
                                jugador1.reiniciarMovsPartida();
                                jugador1.reiniciarTiempoPartida();
                                jugador1.reiniciarEstadosPartida();
                                jugador2.reiniciarMovsPartida();
                                jugador2.reiniciarTiempoPartida();
                                jugador2.reiniciarEstadosPartida();

                //Incrementamos el número de partigas ganadas por el jugador 1
                partidasGanadasJ1++;
            }
            if (tablero.ganaJ2()){
                System.err.println();
                System.err.println("Metricas para la partida " + partida);
                System.out.println("RESULTADO: Gana jugador 2");
                // IMPORTANTE: Comentar las líneas del jugador i si el jugador i es el humano
                // Printeamos el tiempo medio por movimiento y la media de nodos generados por movimiento de la partida
                System.out.println("El número medio de nodos explorados por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getEstadosPartida()/jugador1.getMovsPartida()));
                System.out.println("El número medio de nodos explorados por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getEstadosPartida()/jugador2.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 1 en la partida " + partida + " ha sido " + (jugador1.getTiempoPartida()/jugador1.getMovsPartida()));
                System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 2 en la partida " + partida + " ha sido " + (jugador2.getTiempoPartida()/jugador2.getMovsPartida()));
                System.err.println();
                


                // Sumamos al contador general de movimientos, estados y tiempo los valores medios de esta partida
                jugador1.incrementarMovsPartidas(jugador1.getMovsPartida());
                jugador1.incrementarEstadosPartidas(jugador1.getEstadosPartida());
                jugador1.incrementarTiempoPartidas(jugador1.getTiempoPartida());
                jugador2.incrementarMovsPartidas(jugador2.getMovsPartida());
                jugador2.incrementarEstadosPartidas(jugador2.getEstadosPartida());
                jugador2.incrementarTiempoPartidas(jugador2.getTiempoPartida());
                // Reiniciamos el tiempo, los estados y los movimientos 
                jugador1.reiniciarMovsPartida();
                jugador1.reiniciarTiempoPartida();
                jugador1.reiniciarEstadosPartida();
                jugador2.reiniciarMovsPartida();
                jugador2.reiniciarTiempoPartida();
                jugador2.reiniciarEstadosPartida();
                //Incrementamos el número de partigas ganadas por el jugador 2
                partidasGanadasJ2++;
            }
        }

        // Printeamos la media de métricas obtenida tras jugar n partidas
        System.out.println();
        System.out.println(" ##### Métricas obtenidas #####");
        System.out.println("El número medio de nodos explorados por movimiento del jugador 1 en las " + partidas + " partidas ha sido " + (jugador1.getEstadosPartidas()/jugador1.getMovsPartidas()));
        System.out.println("El número medio de nodos explorados por movimiento del jugador 2 en las " + partidas + " partidas ha sido " + (jugador2.getEstadosPartidas()/jugador2.getMovsPartidas()));
        System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 1 en las " + partidas + " partidas ha sido " + (jugador1.getTiempoPartidas()/jugador1.getMovsPartidas()));
        System.out.println("El tiempo medio en nanosegundos por movimiento del jugador 2 en las " + partidas + " partidas ha sido " + (jugador2.getTiempoPartidas()/jugador2.getMovsPartidas()));
        System.out.println("El porcentaje de victorias del jugador 1 en las " + partidas + " partidas ha sido " + ((partidasGanadasJ1/partidas)*100) + "%");
        System.out.println("El porcentaje de victorias del jugador 2 en las " + partidas + " partidas ha sido " + ((partidasGanadasJ2/partidas)*100) + "%");
        if (empates != 0) {
            System.out.println("El procentaje de empates en las " + partidas + " partidas ha sido " + ((empates/partidas)*100) + "%");
        } else {
            System.out.println("No ha habido empates en las " + partidas + " partidas");
        }
        System.exit(1);
    }

    private static void cargarArgumentos(String[] args) {
        // procesar parametros de linea de comandos
    }

    private static void jugar(Jugador jugador1, Jugador jugador2, Tablero tablero) {
        int turno=0;
        Jugador jugadorActual;
        int movimiento;
        boolean posicionesPosibles[];
        
       // comprobar tablero: necesario para establecer si es o no un tablero final
        tablero.obtenerGanador();
        while(!tablero.esFinal()){
            turno++;
            // establecer jugador del turno actual
            if ((turno%2) == 1) { // turno impar -> jugador1
                jugadorActual = jugador1;
            }
            else {// turno par -> jugador2
                jugadorActual = jugador2;
            }
            // obtener movimiento: llama al jugador que tenga el turno,
	    // que, a su vez, llamará a la estrategia que se le asigno al crearlo
            movimiento = jugadorActual.obtenerJugada(tablero);
            // comprobar si es correcto
            if ((movimiento>=0) && (movimiento<Tablero.NCOLUMNAS)) {
                posicionesPosibles = tablero.columnasLibres();
                if (posicionesPosibles[movimiento]) {
                    tablero.anadirFicha(movimiento, jugadorActual.getIdentificador());
                    // comprobar ganador
                    tablero.obtenerGanador();
                }
                else {
                    ERROR_FATAL("Columna completa. Juego Abortado.");
                }
            }
            else {
              ERROR_FATAL("Movimiento invalido. Juego Abortado.");
            }            
        }        
    }
      
    public static final void ERROR_FATAL(java.lang.String mensaje) {
        System.out.println("ERROR FATAL\n\t"+mensaje);
        System.exit(0); // Finalizar aplicacion
    }
    
    public static final void DEBUG(String str) {
        System.out.print("DBG:"+str);
    }
    
    public static final void ERROR(java.lang.String mensaje) {
        System.out.println("ERROR\n\t"+mensaje);
    }
    
}
