package org.example;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

public class SaludarHandler implements RequestHandler<String, String> {

    @Override
    public String handleRequest(String input, Context context) {
        if (input == null || input.isBlank()) {
            return "Hola desde AWS Lambda con Java 17!";
        }
        return "Hola " + input + ", bienvenido a AWS Lambda con Java 17 🚀";
    }

}
