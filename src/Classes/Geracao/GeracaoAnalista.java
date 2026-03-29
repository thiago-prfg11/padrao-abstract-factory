package Classes.Geracao;

import Classes.CartaoPonto.CartaoPonto;
import Classes.CartaoPonto.CartaoPontoAnalista;
import Classes.Holerite.Holerite;
import Classes.Holerite.HoleriteAnalista;
import Classes.SaldoBancoHoras.SaldoBancoHoras;
import Classes.SaldoBancoHoras.SaldoBancoHorasAnalista;

public class GeracaoAnalista implements Geracao {

    @Override
    public CartaoPonto createCartaoPonto() {
        return new CartaoPontoAnalista();
    }

    @Override
    public Holerite createHolerite() {
        return new HoleriteAnalista();
    }

    @Override
    public SaldoBancoHoras createSaldoBancoHoras() {
        return new SaldoBancoHorasAnalista();
    }

}
