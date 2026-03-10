package br.com.renato.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String datails) {}

