package it.epicode.vinicola_be.dto;

import lombok.Data;

@Data
public class SetPasswordRequestDto {
    private String token;
    private String newPassword;
}
