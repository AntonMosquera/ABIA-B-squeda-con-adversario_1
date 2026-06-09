public class EvaluadorPonderado extends Evaluador{
    public EvaluadorPonderado() {
    }
    
    public int valoracion(Tablero tablero, int jugador) {
        int valor = 0;
        // Habría que multiplicar cada rasgo por un peso antes de sumarselo a valor
        //valor += fichasEnLinea(tablero, jugador);

        valor += fichasEnLinea(tablero, jugador);
        valor += bloqueoDeAmenazas(tablero, jugador);
        valor += posicionesCentrales(tablero, jugador);
        valor += conexionesPosibles(tablero, jugador);

        return valor;
    }

    // Cuenta el número máximo de fichas en línea en diagonal, horizontal y verticalmente
    private int fichasEnLinea(Tablero tablero, int jugador) {
        
        int fichasEnLinea = 0;
        // Cuenta el máximo de fichas en línea por fila
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            int maxValue = 0;
            int contador = 0;
            for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
                if (tablero.getCasillas()[col][fil] == jugador){
                    contador += 1;
                    if (contador > maxValue){
                        maxValue = contador;
                    }
                } else {
                    contador = 0;
                }
            }
            fichasEnLinea += maxValue;
        }
        
        // Cuenta el máximo de fichas en línea por columna
        for (int col= 0; col < Tablero.NCOLUMNAS; col++) {
            int maxValue = 0;
            int contador = 0;
            for (int fil = 0; fil < Tablero.NFILAS; fil++) {
                if (tablero.getCasillas()[col][fil] == jugador){
                    contador += 1;
                    if (contador > maxValue){
                        maxValue = contador;
                    }
                } else {
                    contador = 0;
                }
            }
            fichasEnLinea += maxValue;
        }
        
        // Cuenta el máximo de fichas en línea por diagonal ascendente
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
                // Recorrer diagonal ascendente desde la casilla actual
                int maxValue = 0;
                int contador = 0;
                for (int i = 0; i < Tablero.NFILAS && col + i < Tablero.NCOLUMNAS && fil + i < Tablero.NFILAS; i++) {
                    if (fil > 0 && col > 0){
                        break;
                    }
                    if (tablero.getCasillas()[col+i][fil+i] == jugador){
                        contador += 1;
                        if (contador > maxValue){
                            maxValue = contador;
                        }
                    } else {
                        contador = 0;
                    }
                }
                fichasEnLinea += maxValue;
            }
        }
        
        // Cuenta el máximo de fichas en línea por diagonal descendente
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
                int maxValue = 0;
                int contador = 0;
                for (int i = 0; i < Tablero.NFILAS && col - i >= 0 && fil + i < Tablero.NFILAS; i++) {
                    if (fil > 0){
                        col = 6;
                    }
                    if (tablero.getCasillas()[col-i][fil+i] == jugador){
                        contador += 1;
                        if (contador > maxValue){
                            maxValue = contador;
                        }
                    } else {
                        contador = 0;
                    }
                }
                fichasEnLinea += maxValue;
            }
        }
        return fichasEnLinea;
    }

    // Cuénta el número de líneas que podemos bloquear del oponente
    private int bloqueoDeAmenazas(Tablero tablero, int jugador) {
        int lineasBloqueadas = 0;
        
        // Comprueba líneas horizontales
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            for (int col = 0; col <= Tablero.NCOLUMNAS - Tablero.NOBJETIVO; col++) {
                int contadorOp = 0;
                int contador = 0;
                for (int i = 0; i < Tablero.NOBJETIVO; i++) {
                    if (tablero.getCasillas()[col + i][fil] == Jugador.alternarJugador(jugador)) {
                        contadorOp += 1;
                    }
                    if (tablero.getCasillas()[col + i][fil] == jugador) {
                        contador += 1;
                    }
                }
                if (contadorOp == 3 && contador ==1) {
                    lineasBloqueadas++;
                }
            }
        }

        // Comprueba líneas verticales
        for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
            for (int fil = 0; fil <= Tablero.NFILAS - Tablero.NOBJETIVO; fil++) {
                int contadorOp = 0;
                int contador = 0;
                for (int i = 0; i < Tablero.NOBJETIVO; i++) {
                    if (tablero.getCasillas()[col][fil + i] == Jugador.alternarJugador(jugador)) {
                        contadorOp += 1;
                    }
                    if (tablero.getCasillas()[col][fil + i] == jugador) {
                        contador += 1;
                    }
                }
                if (contadorOp == 3 && contador ==1) {
                    lineasBloqueadas++;
                }
            }
        }
        
        // Comprueba diagonales ascendentes
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
                // Recorrer diagonal ascendente desde la casilla actual
                for (int i = 0; i < Tablero.NFILAS && col + i < Tablero.NCOLUMNAS && fil + i < Tablero.NFILAS; i++) {
                    int contadorOp = 0;
                    int contador = 0;
                    if (fil > 0 && col > 0){
                        break;
                    }
                    for (int j = 0; j < Tablero.NOBJETIVO && col + j + i < Tablero.NCOLUMNAS && fil + j + i < Tablero.NFILAS; j++) {
                        if (tablero.getCasillas()[col+j+i][fil+j+i] == Jugador.alternarJugador(jugador)){
                            contadorOp += 1;
                        }
                        if (tablero.getCasillas()[col+j+i][fil+j+i] == jugador){
                            contador += 1;
                        }
                    }
                    if (contadorOp == 3 && contador ==1) {
                        lineasBloqueadas++;
                    }
                }
            }
        }
        
        // Comprueba diagonales descendentes
        for (int fil = 0; fil < Tablero.NFILAS; fil++) {
            for (int col = 0; col < Tablero.NCOLUMNAS; col++) {
                // Recorrer diagonal descendente desde la casilla actual
                for (int i = 0; i < Tablero.NFILAS && col - i >= 0 && fil + i < Tablero.NFILAS; i++) {
                    int contadorOp = 0;
                    int contador = 0;
                    if (fil > 0){
                        col = 6;
                    }
                    for (int j = 0; j < Tablero.NOBJETIVO && col - i - j >= 0 && fil + i + j < Tablero.NFILAS; j++) {
                        if (tablero.getCasillas()[col-i-j][fil+i+j] == Jugador.alternarJugador(jugador)){
                            contadorOp += 1;
                        } 
                        if (tablero.getCasillas()[col-i-j][fil+i+j] == jugador){
                            contador += 1;
                        } 
                    }
                    if (contadorOp == 3 && contador ==1) {
                        lineasBloqueadas++;
                    }
                }
        }
        return lineasBloqueadas;
    }

    // Calcula la distancia general de las fichas a la columna central
    private int posicionesCentrales(Tablero tablero, int jugador) {
        int valorDistanciaCentro = 0;
        int distancia = 0;
        for (int col = 0; col < Tablero.NCOLUMNAS; col++){
            for (int fil = 0; fil < Tablero.NFILAS; fil++){
                if (tablero.getCasillas()[col][fil] == jugador){
                    distancia = Math.abs(col - 3);
                    valorDistanciaCentro += Math.max(0, 3 - distancia);
                }
            }  
        }
        return valorDistanciaCentro;
    }

     // Cuenta el número de posiciones adyacentes libres
     private int conexionesPosibles(Tablero tablero, int jugador) {
        int conexiones = 0;
        int[][] direcciones = { {0, 1}, {0, -1}, {1, 0}, {-1, 0}, {1, 1}, {-1, -1}, {-1, 1}, {1, -1} };
        for (int col = 0; col < Tablero.NCOLUMNAS; col++){
            for (int fil = 0; fil < Tablero.NFILAS; fil++){
                if (tablero.getCasillas()[col][fil] == jugador){
                    for (int[] direccion : direcciones) {
                        int dx = direccion[0];
                        int dy = direccion[1];
                        int x = col + dx;
                        int y = fil + dy;
                        // Verificar si la posición adyacente está dentro del tablero y es un espacio vacío
                        if (x >= 0 && x < Tablero.NCOLUMNAS && y >= 0 && y < Tablero.NFILAS && tablero.getCasillas()[x][y] == 0) {
                            conexiones++;
                        }
                    }
                }
            }
        }             
        return conexiones;
    }
}