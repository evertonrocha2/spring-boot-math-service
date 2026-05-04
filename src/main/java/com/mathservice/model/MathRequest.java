package com.mathservice.model;

import jakarta.validation.constraints.NotNull;

/**
 * DTO utilizado nas requisições POST.
 * Representa os dois operandos de qualquer operação matemática.
 */
public class MathRequest {

    @NotNull(message = "O parâmetro 'a' é obrigatório")
    private Double a;

    @NotNull(message = "O parâmetro 'b' é obrigatório")
    private Double b;

    public MathRequest() {}

    public MathRequest(Double a, Double b) {
        this.a = a;
        this.b = b;
    }

    public Double getA() { return a; }
    public void setA(Double a) { this.a = a; }

    public Double getB() { return b; }
    public void setB(Double b) { this.b = b; }
}
