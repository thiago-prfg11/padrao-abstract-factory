package Classes.Geracao;

import Classes.CartaoPonto.CartaoPonto;
import Classes.CartaoPonto.CartaoPontoCoordenador;
import Classes.Holerite.Holerite;
import Classes.Holerite.HoleriteCoordenador;
import Classes.SaldoBancoHoras.SaldoBancoHoras;
import Classes.SaldoBancoHoras.SaldoBancoHorasCoordenador;

public class GeracaoCoordenador implements Geracao {
    @Override
    public CartaoPonto createCartaoPonto() {
        return new CartaoPontoCoordenador();
    }

    @Override
    public Holerite createHolerite() {
        return new HoleriteCoordenador();
    }

    @Override
    public SaldoBancoHoras createSaldoBancoHoras() {
        return new SaldoBancoHorasCoordenador();
    }
}
