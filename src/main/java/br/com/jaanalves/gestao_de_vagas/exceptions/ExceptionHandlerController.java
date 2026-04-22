package br.com.jaanalves.gestao_de_vagas.exceptions;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

// Controlador que auxilia no tratamento das exceções sendo uma classe global
@ControllerAdvice

public class ExceptionHandlerController {

    @Autowired
    private MessageSource messageSource;
    // Pega a exceção especifica.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErroMessageDTO>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        //Cria array com os erros
        List<ErroMessageDTO> dto = new ArrayList<>();
        // Percorre todos os erros
        e.getBindingResult().getFieldErrors().forEach(err -> {
            //Pegando a mensagme de erro e trata em uma mensagem amigavel
            String message = messageSource.getMessage(err, LocaleContextHolder.getLocale());
            //Instancia o ErroMessageDTO passando os parametros da classe.
            ErroMessageDTO error = new ErroMessageDTO(message, err.getField());
            // adiciona a lista de arrays
            dto.add(error);
        });

        //Retorna o BadRequest com a mensagem personalizada
        return new ResponseEntity<>(dto, HttpStatus.BAD_REQUEST);


    }
}
