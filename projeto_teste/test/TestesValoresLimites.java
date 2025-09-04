import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import pacotes.Pacote;


public class TestesValoresLimites {
    
    private Pacote pacote;
    
    @Before
    public void setUp() {
        pacote = new Pacote();
    }
    
    // Limites de Peso - Transporte Aéreo
    @Test
    public void testPesoMuitoProximoZero() {
        // TL01 - Peso muito próximo de zero
        pacote = new Pacote('L', 'A', 'N', 0.1);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso muito próximo de zero", 6.0, resultado, 0.01);
    }
    
    @Test
    public void testPesoExatamente2() {
        // TL02 - Peso exatamente 2.0
        pacote = new Pacote('L', 'A', 'N', 2.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso exatamente 2.0", 6.0, resultado, 0.01);
    }
    
    @Test
    public void testPesoLogoApos2() {
        // TL03 - Peso logo após 2.0
        pacote = new Pacote('L', 'A', 'N', 2.1);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso logo após 2.0", 6.3, resultado, 0.01);
    }
    
    @Test
    public void testPesoLogoAntes20() {
        // TL04 - Peso logo antes de 20.0
        pacote = new Pacote('L', 'A', 'N', 19.9);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso logo antes de 20.0", 59.7, resultado, 0.01);
    }
    
    @Test
    public void testPesoExatamente20() {
        // TL05 - Peso exatamente 20.0
        pacote = new Pacote('L', 'A', 'N', 20.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso exatamente 20.0", 60.0, resultado, 0.01);
    }
    
    @Test
    public void testPesoLogoApos20() {
    
        pacote = new Pacote('L', 'A', 'N', 20.1);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete peso logo após 20.0", 40.2, resultado, 0.01);
    }
    

    @Test
    public void testSuperficieExpressaForaAntes20() {
      
        pacote = new Pacote('F', 'S', 'E', 19.9);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa fora antes 20kg", 59.7, resultado, 0.01);
    }
    
    @Test
    public void testSuperficieExpressaForaExatamente20() {
        // TL08 - Superfície expressa fora - exatamente 20kg
        pacote = new Pacote('F', 'S', 'E', 20.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa fora exatamente 20kg", 60.0, resultado, 0.01);
    }
    
    @Test
    public void testSuperficieExpressaForaApos20() {
        // TL09 - Superfície expressa fora - após 20kg
        pacote = new Pacote('F', 'S', 'E', 20.1);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa fora após 20kg", 40.2, resultado, 0.01);
    }
    
    // Limites de Peso Negativos
    @Test
    public void testPesoLigeiramenteNegativo() {
        // TL10 - Peso ligeiramente negativo
        pacote = new Pacote('L', 'A', 'N', -0.1);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro peso ligeiramente negativo", -1.0, resultado, 0.01);
    }
    
    @Test
    public void testPesoMuitoNegativo() {
        // TL11 - Peso muito negativo
        pacote = new Pacote('L', 'A', 'N', -100.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Erro peso muito negativo", -1.0, resultado, 0.01);
    }
    
    // Teste de Espaços (Casos Especiais)
    @Test
    public void testDestinoEspaco() {
        // TL12 - Destino espaço
        pacote = new Pacote(' ', 'A', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete destino espaço", 30.0, resultado, 0.01);
    }
    
    @Test
    public void testEntregaEspaco() {
        // TL13 - Entrega espaço
        pacote = new Pacote('L', 'S', ' ', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete entrega espaço", 20.0, resultado, 0.01);
    }
}

