package Classes.Geracao;

import Classes.CartaoPonto.CartaoPonto;
import Classes.CartaoPonto.CartaoPontoAssistente;
import Classes.Holerite.Holerite;
import Classes.Holerite.HoleriteAssistente;
import Classes.SaldoBancoHoras.SaldoBancoHoras;
import Classes.SaldoBancoHoras.SaldoBancoHorasAssistente;

public class GeracaoAssistente implements Geracao {
    @Override
    public CartaoPonto createCartaoPonto() {
        return new CartaoPontoAssistente();
    }

    @Override
    public Holerite createHolerite() {
        return new HoleriteAssistente();
    }

    @Override
    public SaldoBancoHoras createSaldoBancoHoras() {
        return new SaldoBancoHorasAssistente();
    }
}
