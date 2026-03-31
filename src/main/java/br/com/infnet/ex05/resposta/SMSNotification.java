package br.com.infnet.ex05.resposta;

public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.printf("Sending EMAIL: %s", message);
    }
}
