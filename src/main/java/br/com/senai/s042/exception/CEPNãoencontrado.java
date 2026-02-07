package br.com.senai.s042.exception;

public class CEPNãoencontrado extends RuntimeException {
    public CEPNãoencontrado(String message){
        super(message);
    }
    public CEPNãoencontrado(String message, Throwable cause){
        super(message , cause);
    }
}
