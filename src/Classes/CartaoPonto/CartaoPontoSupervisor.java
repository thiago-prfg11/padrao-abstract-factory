package Classes.CartaoPonto;

public class CartaoPontoSupervisor implements CartaoPonto {
    public String emitir() {
        return "Cartão de Ponto (Supervisor) | Entrada: 08:00 | Saída: 17:00 | Tipo: Tabela Flexível";
    }
}
