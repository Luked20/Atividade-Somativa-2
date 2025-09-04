import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;
import pacotes.Pacote;

/**
 * Testes Positivos - Casos que devem retornar valores de frete válidos
 */
public class TestesPositivos {
    
    private Pacote pacote;
    
    @Before
    public void setUp() {
        pacote = new Pacote();
    }
    
    // Transporte Aéreo
    @Test
    public void testAereoPesoBaixo() {
        // TP01 - Aéreo peso baixo
        pacote = new Pacote('L', 'A', 'N', 1.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete aéreo peso baixo", 6.0, resultado, 0.01);
    }
    
    @Test
    public void testAereoPesoMedio() {
        // TP02 - Aéreo peso médio
        pacote = new Pacote('L', 'A', 'N', 10.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete aéreo peso médio", 30.0, resultado, 0.01);
    }
    
    @Test
    public void testAereoPesoAlto() {
        // TP03 - Aéreo peso alto
        pacote = new Pacote('L', 'A', 'N', 25.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete aéreo peso alto", 50.0, resultado, 0.01);
    }
    
    @Test
    public void testAereoEntregaExpressa() {
        // TP04 - Aéreo com entrega expressa
        pacote = new Pacote('F', 'A', 'E', 15.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete aéreo entrega expressa", 45.0, resultado, 0.01);
    }
    
    // Transporte Superfície - Entrega Normal
    @Test
    public void testSuperficieNormalLocal() {
        // TP05 - Superfície normal local
        pacote = new Pacote('L', 'S', 'N', 5.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície normal local", 10.0, resultado, 0.01);
    }
    
    @Test
    public void testSuperficieNormalFora() {
        // TP06 - Superfície normal fora
        pacote = new Pacote('F', 'S', 'N', 12.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície normal fora", 24.0, resultado, 0.01);
    }
    
    // Transporte Superfície - Entrega Expressa Local
    @Test
    public void testSuperficieExpressaLocalBaixo() {
        // TP07 - Superfície expressa local peso baixo
        pacote = new Pacote('L', 'S', 'E', 3.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa local baixo", 6.0, resultado, 0.01);
    }
    
    @Test
    public void testSuperficieExpressaLocalAlto() {
        // TP08 - Superfície expressa local peso alto
        pacote = new Pacote('L', 'S', 'E', 30.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa local alto", 60.0, resultado, 0.01);
    }
    
    // Transporte Superfície - Entrega Expressa Fora
    @Test
    public void testSuperficieExpressaForaMedio() {
        // TP09 - Superfície expressa fora peso médio
        pacote = new Pacote('F', 'S', 'E', 8.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa fora médio", 24.0, resultado, 0.01);
    }
    
    @Test
    public void testSuperficieExpressaForaAlto() {
        // TP10 - Superfície expressa fora peso alto
        pacote = new Pacote('F', 'S', 'E', 35.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete superfície expressa fora alto", 70.0, resultado, 0.01);
    }
    
    // Teste de Maiúsculas/Minúsculas
    @Test
    public void testCaracteresMinusculos() {
        // TP11 - Caracteres minúsculos
        pacote = new Pacote('l', 's', 'n', 5.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete com caracteres minúsculos", 10.0, resultado, 0.01);
    }
    
    @Test
    public void testCaracteresMistos() {
        // TP12 - Caracteres mistos
        pacote = new Pacote('F', 'a', 'E', 15.0);
        double resultado = pacote.calcularFrete();
        assertEquals("Frete com caracteres mistos", 45.0, resultado, 0.01);
    }
}

