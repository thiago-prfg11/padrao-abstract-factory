package Classes.Geracao;

import Classes.CartaoPonto.CartaoPonto;
import Classes.CartaoPonto.CartaoPontoSupervisor;
import Classes.Holerite.Holerite;
import Classes.Holerite.HoleriteSupervisor;
import Classes.SaldoBancoHoras.SaldoBancoHoras;
import Classes.SaldoBancoHoras.SaldoBancoHorasSupervisor;

public class GeracaoSupervisor implements Geracao {
    @Override
    public CartaoPonto createCartaoPonto() {
        return new CartaoPontoSupervisor();
    }

    @Override
    public Holerite createHolerite() {
        return new HoleriteSupervisor();
    }

    @Override
    public SaldoBancoHoras createSaldoBancoHoras() {
        return new SaldoBancoHorasSupervisor();
    }
}
