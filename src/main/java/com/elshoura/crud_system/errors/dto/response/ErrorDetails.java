package com.elshoura.crud_system.errors.dto.response;

public record ErrorDetails(int code , String message, String description, String timestamp) {
}
