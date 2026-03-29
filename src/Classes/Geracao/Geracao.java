package Classes.Geracao;

import Classes.CartaoPonto.CartaoPonto;
import Classes.Holerite.Holerite;
import Classes.SaldoBancoHoras.SaldoBancoHoras;

public interface Geracao {
    CartaoPonto createCartaoPonto();
    Holerite createHolerite();
    SaldoBancoHoras createSaldoBancoHoras();
}
