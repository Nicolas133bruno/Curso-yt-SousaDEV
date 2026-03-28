package br.com.br.spring_boot_essentials.exception;
import jakarta.validation.constraints.AssertFalse;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class ErrorResponse {
    private String message;
    private int status;

}
