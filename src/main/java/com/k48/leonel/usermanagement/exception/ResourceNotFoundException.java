package com.k48.leonel.usermanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value=HttpStatus.NOT_FOUND)
public class ResourceNotFoundException  extends RuntimeException{
    private String resourceName;
    private String fiedlname;
    private Long fieldValue;

    public ResourceNotFoundException( String resourceName, String fiedlname, Long fieldValue) {
        super(String.format("Resource %s not found with %s: '%s'", resourceName, fiedlname,fieldValue));
        this.resourceName = resourceName;
        this.fiedlname = fiedlname;
        this.fieldValue = fieldValue;
    }
}
