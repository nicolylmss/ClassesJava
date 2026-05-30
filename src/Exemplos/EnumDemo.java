package Exemplos;

enum StatusPedido {
    PENDENTE,
    PROCESSANDO,
    ENVIADO,
    ENTREGUE
}
public class EnumDemo {
    public static void main(String[] args) {
        StatusPedido status = StatusPedido.PROCESSANDO;
        System.out.println("Status atual: " + status);
    }
}
