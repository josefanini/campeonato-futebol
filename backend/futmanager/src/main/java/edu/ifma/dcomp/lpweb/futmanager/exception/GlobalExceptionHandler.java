package edu.ifma.dcomp.lpweb.futmanager.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice // Indica que esta classe é um "conselho" global para controladores
public class GlobalExceptionHandler {

    // --- Tratamento de Exceções de Validação (@Valid) ---
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST) // Retorna 400 Bad Request
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach(error -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    // --- Tratamento de RuntimeException (personalizadas do serviço) ---
    // Esta será a exceção genérica para as RuntimeExceptions que você lança
    // no serviço (ex: "Time não encontrado", "Times iguais", "Já existe Campeonato").
    @ExceptionHandler(RuntimeException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST) // Retorna 400 Bad Request por padrão para estas
    public ResponseEntity<Map<String, String>> handleServiceExceptions(RuntimeException ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now().toString());
        errorResponse.put("status", String.valueOf(HttpStatus.BAD_REQUEST.value()));
        errorResponse.put("error", "Bad Request");
        errorResponse.put("message", ex.getMessage()); // A mensagem da sua RuntimeException
        errorResponse.put("path", ""); // Poderíamos preencher com a URI da requisição, mas vamos manter simples por agora
        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    // --- Tratamento de Exceções Genéricas (catch-all) ---
    // Este é um fallback para qualquer outra exceção não tratada especificamente.
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) // Retorna 500 Internal Server Error
    public ResponseEntity<Map<String, String>> handleAllUncaughtExceptions(Exception ex) {
        Map<String, String> errorResponse = new HashMap<>();
        errorResponse.put("timestamp", LocalDateTime.now().toString());
        errorResponse.put("status", String.valueOf(HttpStatus.INTERNAL_SERVER_ERROR.value()));
        errorResponse.put("error", "Internal Server Error");
        errorResponse.put("message", "Ocorreu um erro inesperado. Por favor, tente novamente mais tarde.");
        // Em produção, você registraria ex.getMessage() e ex.getStackTrace() em logs,
        // mas não os exporia diretamente ao cliente por segurança.
        errorResponse.put("details", ex.getMessage()); // Para debug, em prod seria removido ou logado
        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}