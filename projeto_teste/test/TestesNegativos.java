import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import pacotes.Pacote;


public class TestesNegativos {
    
    private Pacote pacote;
    
    @Before
    public void setUp() {
        pacote = new Pacote();
    }
    
    
    @Test
    public void testPesoNegativo() {
    
        pacote = new Pacote('L', 'A', 'N', -5.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro peso negativo", -1.0, resultado, 0.01);
    }
    
    @Test
    public void testPesoZero() {
       
        pacote = new Pacote('L', 'A', 'N', 0.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro peso zero", -1.0, resultado, 0.01);
    }
    
    
    @Test
    public void testDestinoInvalido() {
        
        pacote = new Pacote('X', 'A', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro destino inválido", -2.0, resultado, 0.01);
    }
    
    @Test
    public void testDestinoNumero() {
      
        pacote = new Pacote('1', 'A', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro destino número", -2.0, resultado, 0.01);
    }
    
    @Test
    public void testDestinoCaractereEspecial() {
        
        pacote = new Pacote('@', 'A', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro destino caractere especial", -2.0, resultado, 0.01);
    }
    
   
    @Test
    public void testTransporteInvalido() {
        // TN06 - Transporte inválido
        pacote = new Pacote('L', 'X', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro transporte inválido", -3.0, resultado, 0.01);
    }
    
    @Test
    public void testTransporteNumero() {
        // TN07 - Transporte número
        pacote = new Pacote('L', '1', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro transporte número", -3.0, resultado, 0.01);
    }
    
    @Test
    public void testTransporteCaractereEspecial() {
        // TN08 - Transporte caractere especial
        pacote = new Pacote('L', '#', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro transporte caractere especial", -3.0, resultado, 0.01);
    }
    
    // Erro de Tipo Entrega (Código -4)
    @Test
    public void testEntregaInvalida() {
        // TN09 - Entrega inválida
        pacote = new Pacote('L', 'A', 'X', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro entrega inválida", -4.0, resultado, 0.01);
    }
    
    @Test
    public void testEntregaNumero() {
        // TN10 - Entrega número
        pacote = new Pacote('L', 'A', '1', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro entrega número", -4.0, resultado, 0.01);
    }
    
    @Test
    public void testEntregaCaractereEspecial() {
        // TN11 - Entrega caractere especial
        pacote = new Pacote('L', 'A', '%', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro entrega caractere especial", -4.0, resultado, 0.01);
    }
}

