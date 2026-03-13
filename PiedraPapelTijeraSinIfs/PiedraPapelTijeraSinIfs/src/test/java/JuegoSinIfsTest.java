import com.dam.piedrapapeltijerasinifs.PiedraPapelTijeraSinIfs;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class JuegoSinIfsTest {

    @Test
    public void testTodasLasCombinaciones() {
        int[][] tabla = {
                {0, -1, 1, 1, -1},
                {1, 0, -1, -1, 1},
                {-1, 1, 0, 1, -1},
                {-1, 1, -1, 0, 1},
                {1, -1, 1, -1, 0}
        };

        for (int jugador = 0; jugador < 5; jugador++) {
            for (int maquina = 0; maquina < 5; maquina++) {
                int esperado = tabla[jugador][maquina];
                int real = PiedraPapelTijeraSinIfs.resolverResultado(jugador, maquina);

                assertEquals(esperado, real,
                        "Error en jugador=" + jugador + " maquina=" + maquina);
            }
        }
    }
}
