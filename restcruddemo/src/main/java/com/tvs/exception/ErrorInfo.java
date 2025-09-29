package com.tvs.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

import lombok.Data;

@Data
public class ErrorInfo {

	private String errorMessage;
	private HttpStatus httpStatus;
	private LocalDateTime localDateTime;

}
