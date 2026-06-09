public class EstrategiaAlfaBeta extends EstrategiaMiniMax {
    private Evaluador _evaluador;
    private int _capaMaxima;
    private int _jugadorMAX;
    public int estadosExplorados;
    public Jugador jugadorEstados;

    public EstrategiaAlfaBeta() {
    }
    
    public EstrategiaAlfaBeta(Evaluador evaluador, int capaMaxima, Jugador jugador) {
       this.establecerEvaluador(evaluador);  
       this.establecerCapaMaxima(capaMaxima);
       this.jugadorEstados = jugador;
    }
    
    public int buscarMovimiento(Tablero tablero, int jugador) {
        boolean movimientosPosibles[] = tablero.columnasLibres();
        Tablero nuevoTablero;
        long tiempoInicio = System.nanoTime();
        int col, valorSucesor;
        int mejorPosicion = -1;
        int mejorValor = _evaluador.MINIMO;
        int busquedas = 0;


        _jugadorMAX = jugador;
        for (col = 0; col < Tablero.NCOLUMNAS; col++) {
            if (movimientosPosibles[col]) {
                nuevoTablero = (Tablero) tablero.clone();
                nuevoTablero.anadirFicha(col, jugador);
                nuevoTablero.obtenerGanador();
                valorSucesor = ALPHA_BETA(nuevoTablero, _evaluador.MINIMO, _evaluador.MAXIMO, 1);
                nuevoTablero = null;
                incrementarEstados();
                busquedas += 1;
                if (valorSucesor >= mejorValor) {
                    mejorValor = valorSucesor;
                    mejorPosicion = col;
                }
            }
        }
        // Incrementa los movimientos del jugador
        jugadorEstados.incrementarMovsPartida();

        // Printeamos la media de nodos en este movimiento, se la sumamos a los estados totales y reiniciamos la media para la siguiente iteracion
        System.out.println("El número medio de nodos explorados en el movimiento " + jugadorEstados.getMovsPartida() + " para el jugador " + _jugadorMAX + " con MiniMax ha sido " + this.estadosExplorados);
        System.out.println("El número medio de nodos explorados en el movimiento " + jugadorEstados.getMovsPartida() + " para el jugador " + _jugadorMAX + " con Alfabeta ha sido " + this.estadosExplorados);
        jugadorEstados.incrementarEstadosPartida(this.estadosExplorados);
        this.estadosExplorados = 0;

        // Printeamos el tiempo medio en este movimiento, se lo sumamos al tiempo total y reiniciamos el tiempo para la siguiente iteración
        long tiempoFin = System.nanoTime();
        long tiempoMedio = tiempoFin - tiempoInicio;
        System.out.println("El tiempo medio de búsqueda en el movimiento " + jugadorEstados.getMovsPartida() + " en nanosegundos para el jugador " + _jugadorMAX + " ha sido " + tiempoMedio);
        jugadorEstados.incrementarTiempoPartida(tiempoMedio);
        this.tiempoMedio = 0;
        System.out.println();

        return mejorPosicion;        
    }
    
    public int ALPHA_BETA(Tablero tablero, int alpha, int beta, int nivel) {

        if (tablero.esGanador(_jugadorMAX)) {
            return _evaluador.MAXIMO;
        } else if (tablero.esGanador(Jugador.alternarJugador(_jugadorMAX))) {
            return _evaluador.MINIMO;
        } else if (tablero.hayEmpate()) {
            return 0;
        } else if (nivel == _capaMaxima) {
            return _evaluador.valoracion(tablero, _jugadorMAX);
        } else {
            if (esNodoMAX(nivel)) {
                int alphaActual = alpha;
                int aux = _evaluador.MINIMO;
                for (int i = 0; i < Tablero.NCOLUMNAS; i++) {
                    if (alphaActual >= beta) {
                        break; /* poda BETA */
                    } else {
                        Tablero sucesor = (Tablero) tablero.clone();
                        sucesor.anadirFicha(i, _jugadorMAX);
                        sucesor.obtenerGanador();
                        aux = maximo(aux, ALPHA_BETA(sucesor, alphaActual, beta, nivel + 1));
                        incrementarEstados();
                        alphaActual = maximo(alphaActual, aux);
                    }
                }
                return aux;
            } else if (esNodoMIN(nivel)) {
                int betaActual = beta;
                int aux = _evaluador.MAXIMO;
                for (int i = 0; i < Tablero.NCOLUMNAS; i++) {
                    if (betaActual <= alpha) {
                        break; /* poda ALFA */
                    } else {
                        Tablero sucesor = (Tablero) tablero.clone();
                        sucesor.anadirFicha(i, Jugador.alternarJugador(_jugadorMAX));
                        sucesor.obtenerGanador();
                        aux = minimo(aux, ALPHA_BETA(sucesor, alpha, betaActual, nivel + 1));
                        incrementarEstados();
                        betaActual = minimo(betaActual, aux);
                    }
                }
                return aux;
            }
        }      
        return 0;
    }
    
    public void establecerCapaMaxima(int capaMaxima) {
        _capaMaxima = capaMaxima;
    }
   
    public void establecerEvaluador(Evaluador evaluador) {
        _evaluador = evaluador;
    }
    
    private static final boolean esNodoMIN(int nivel) {
        return (nivel % 2) == 1;
    }
    
    private static final boolean esNodoMAX(int nivel) {
        return (nivel % 2) == 0;
    }
    
    private static final int maximo(int v1, int v2) {
        return v1 > v2 ? v1 : v2;
    }
    
    private static final int minimo(int v1, int v2) {
        return v1 < v2 ? v1 : v2;    
    }

    public void incrementarEstados () {
        this.estadosExplorados += 1;
    } 
}