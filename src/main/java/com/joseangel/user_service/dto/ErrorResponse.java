package com.joseangel.user_service.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "ErrorResponse")
public record ErrorResponse(

        @Schema(example = "User with id 99 not found")
        String message,

        @Schema(example = "404")
        int status

) {}