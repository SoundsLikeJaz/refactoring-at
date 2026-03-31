package br.com.infnet.ex06.resposta;

public class PdfDocument implements Document {

    @Override
    public void print() {
        System.out.println("Printing PDF");
    }
}
