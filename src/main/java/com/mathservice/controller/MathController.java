package com.mathservice.controller;

import com.mathservice.model.ErrorResponse;
import com.mathservice.model.MathRequest;
import com.mathservice.model.MathResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Controller REST stateless para operações matemáticas básicas.
 *
 * Cada endpoint aceita GET (parâmetros na query string) e POST (body JSON),
 * ambos com comportamento idêntico — a lógica é delegada ao método privado
 * auxiliar, garantindo DRY e facilidade de manutenção.
 *
 * Rotas disponíveis:
 *   GET/POST /api/math/add        → adição
 *   GET/POST /api/math/subtract   → subtração
 *   GET/POST /api/math/multiply   → multiplicação
 *   GET/POST /api/math/divide     → divisão
 *   GET/POST /api/math/power      → exponenciação
 */
@RestController
@RequestMapping("/api/math")
@Validated
public class MathController {

    // -------------------------------------------------------------------------
    // ADIÇÃO
    // -------------------------------------------------------------------------

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<MathResponse> add(
            @RequestParam(required = false) Double a,
            @RequestParam(required = false) Double b,
            @RequestBody(required = false) @Valid MathRequest body) {

        double[] operands = resolveOperands(a, b, body);
        double result = operands[0] + operands[1];
        return ResponseEntity.ok(new MathResponse("adição", operands[0], operands[1], result));
    }

    // -------------------------------------------------------------------------
    // SUBTRAÇÃO
    // -------------------------------------------------------------------------

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<MathResponse> subtract(
            @RequestParam(required = false) Double a,
            @RequestParam(required = false) Double b,
            @RequestBody(required = false) @Valid MathRequest body) {

        double[] operands = resolveOperands(a, b, body);
        double result = operands[0] - operands[1];
        return ResponseEntity.ok(new MathResponse("subtração", operands[0], operands[1], result));
    }

    // -------------------------------------------------------------------------
    // MULTIPLICAÇÃO
    // -------------------------------------------------------------------------

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<MathResponse> multiply(
            @RequestParam(required = false) Double a,
            @RequestParam(required = false) Double b,
            @RequestBody(required = false) @Valid MathRequest body) {

        double[] operands = resolveOperands(a, b, body);
        double result = operands[0] * operands[1];
        return ResponseEntity.ok(new MathResponse("multiplicação", operands[0], operands[1], result));
    }

    // -------------------------------------------------------------------------
    // DIVISÃO
    // -------------------------------------------------------------------------

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<?> divide(
            @RequestParam(required = false) Double a,
            @RequestParam(required = false) Double b,
            @RequestBody(required = false) @Valid MathRequest body) {

        double[] operands = resolveOperands(a, b, body);

        if (operands[1] == 0) {
            return ResponseEntity
                    .badRequest()
                    .body(new ErrorResponse(400, "Bad Request", "Divisão por zero não é permitida"));
        }

        double result = operands[0] / operands[1];
        return ResponseEntity.ok(new MathResponse("divisão", operands[0], operands[1], result));
    }

    // -------------------------------------------------------------------------
    // EXPONENCIAÇÃO
    // -------------------------------------------------------------------------

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public ResponseEntity<MathResponse> power(
            @RequestParam(required = false) Double a,
            @RequestParam(required = false) Double b,
            @RequestBody(required = false) @Valid MathRequest body) {

        double[] operands = resolveOperands(a, b, body);
        double result = Math.pow(operands[0], operands[1]);
        return ResponseEntity.ok(new MathResponse("exponenciação", operands[0], operands[1], result));
    }

    // -------------------------------------------------------------------------
    // Auxiliar: resolve operandos tanto de GET (query params) quanto de POST (body)
    // -------------------------------------------------------------------------

    private double[] resolveOperands(Double a, Double b, MathRequest body) {
        if (body != null && body.getA() != null && body.getB() != null) {
            return new double[]{body.getA(), body.getB()};
        }
        if (a == null || b == null) {
            throw new IllegalArgumentException(
                    "Os parâmetros 'a' e 'b' são obrigatórios (query string ou body JSON)");
        }
        return new double[]{a, b};
    }
}
