package Tests;

import Classes.Colaborador;
import Classes.Geracao.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ColaboradorTest {

    // Assistente

    @Test
    void deveEmitirCartaoPontoAssistente() {
        Geracao geracao = new GeracaoAssistente();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Cartão de Ponto (Assistente) | Entrada: 09:00 | Saída: 17:00 | Tipo: Tabela Fixa", colaborador.emitirCartaoPonto());
    }

    @Test
    void deveEmitirHoleriteAssistente() {
        Geracao geracao = new GeracaoAssistente();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Holerite (Assistente) | Salário: R$1738,95 | Benefícios: VT (R$150,00) e VA (R$350,00)", colaborador.emitirHolerite());
    }

    @Test
    void deveEmitirSaldoBancoHorasAssistente() {
        Geracao geracao = new GeracaoAssistente();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Saldo de B.H (Assistente) | Horas: 05:17 | Limite: 10:00 | Conversão: Não Autorizada", colaborador.emitirSaldoBancoHoras());
    }

    // Analista

    @Test
    void deveEmitirCartaoPontoAnalista() {
        Geracao geracao = new GeracaoAnalista();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Cartão de Ponto (Analista) | Entrada: 09:00 | Saída: 18:00 | Tipo: Tabela Fixa", colaborador.emitirCartaoPonto());
    }

    @Test
    void deveEmitirHoleriteAnalista() {
        Geracao geracao = new GeracaoAnalista();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Holerite (Analista) | Salário: R$2506,12 | Benefícios: VT (R$150,00) e VA (R$480,00)", colaborador.emitirHolerite());
    }

    @Test
    void deveEmitirSaldoBancoHorasAnalista() {
        Geracao geracao = new GeracaoAnalista();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Saldo de B.H (Analista) | Horas: 10:43 | Limite: 15:00 | Conversão: Não Autorizada", colaborador.emitirSaldoBancoHoras());
    }

    // Supervisor

    @Test
    void deveEmitirCartaoPontoSupervisor() {
        Geracao geracao = new GeracaoSupervisor();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Cartão de Ponto (Supervisor) | Entrada: 08:00 | Saída: 17:00 | Tipo: Tabela Flexível", colaborador.emitirCartaoPonto());
    }

    @Test
    void deveEmitirHoleriteSupervisor() {
        Geracao geracao = new GeracaoSupervisor();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Holerite (Supervisor) | Salário: R$3840,45 | Benefícios: VT (R$150,00) e VA (R$550,00)", colaborador.emitirHolerite());
    }

    @Test
    void deveEmitirSaldoBancoHorasSupervisor() {
        Geracao geracao = new GeracaoSupervisor();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Saldo de B.H (Supervisor) | Horas: 13:22 | Limite: 20:00 | Conversão: Autorizada", colaborador.emitirSaldoBancoHoras());
    }

    // Coordenador

    @Test
    void deveEmitirCartaoPontoCoordenador() {
        Geracao geracao = new GeracaoCoordenador();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Cartão de Ponto (Coordenador) | Entrada: 08:00 | Saída: 18:00 | Tipo: Tabela Flexível", colaborador.emitirCartaoPonto());
    }

    @Test
    void deveEmitirHoleriteCoordenador() {
        Geracao geracao = new GeracaoCoordenador();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Holerite (Coordenador) | Salário: R$5012,00 | Benefícios: VT (R$250,00) e VA (R$760,00)", colaborador.emitirHolerite());
    }

    @Test
    void deveEmitirSaldoBancoHorasCoordenador() {
        Geracao geracao = new GeracaoCoordenador();
        Colaborador colaborador = new Colaborador(geracao);
        assertEquals("Saldo de B.H (Coordenador) | Horas: 27:15 | Limite: 40:00 | Conversão: Autorizada", colaborador.emitirSaldoBancoHoras());
    }
}
