package com.elshoura.crud_system.errors.dto.response;


public record GeneralResponse<T>(int code, T Body, String timeStamp) {
}
