//package com.codigshuttle.project.airBnbApp.advice;
//
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//
//import java.util.List;
//
//public class ApiError {
//    private HttpStatus status;
//    private  String message;
//    private List<String> subErrors;
//
//
//}
package com.codigshuttle.project.airBnbApp.advice;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

import java.util.List;

@Getter
@Setter
@Builder
public class ApiError {

    private HttpStatus status;
    private String message;
    private List<String> subErrors;

}
