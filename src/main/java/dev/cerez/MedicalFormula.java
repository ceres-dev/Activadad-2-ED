package dev.cerez;

import java.util.concurrent.TimeUnit;

public record MedicalFormula(
        String name,
        Double size
) {
    public int codeFormula(){
        return hashCode();
    }
}
