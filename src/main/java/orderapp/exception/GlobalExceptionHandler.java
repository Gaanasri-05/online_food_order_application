package orderapp.exception;


import java.util.NoSuchElementException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import orderapp.dto.ResponseStructure;

@RestControllerAdvice

public class GlobalExceptionHandler  extends ResponseEntityExceptionHandler{
	
	@ExceptionHandler(NoSuchElementException.class)
	
	public ResponseEntity<ResponseStructure<String>> noSuchElementException (NoSuchElementException e){
		ResponseStructure<String> response= new ResponseStructure<>();
		response.setData(e.getMessage());
		response.setMessage("Exception created and handled");
		response.setStatusCode(HttpStatus.NOT_FOUND.value());
		
		return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
		
		
	}

	

}
