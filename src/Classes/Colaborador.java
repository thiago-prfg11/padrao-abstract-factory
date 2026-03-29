package Classes;

import Classes.CartaoPonto.CartaoPonto;
import Classes.Geracao.Geracao;
import Classes.Holerite.Holerite;
import Classes.SaldoBancoHoras.SaldoBancoHoras;

public class Colaborador {
    private CartaoPonto cartaoponto;
    private Holerite holerite;
    private SaldoBancoHoras saldobancohoras;

    public Colaborador (Geracao geracao) {
        this.cartaoponto = geracao.createCartaoPonto();
        this.holerite = geracao.createHolerite();
        this.saldobancohoras = geracao.createSaldoBancoHoras();
    }

    public String emitirCartaoPonto () {
        return this.cartaoponto.emitir();
    }

    public String emitirHolerite () {
        return this.holerite.emitir();
    }

    public String emitirSaldoBancoHoras () {
        return this.saldobancohoras.emitir();
    }

}
