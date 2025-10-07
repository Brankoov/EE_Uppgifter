package se.brankoov.demo1;

import javax.validation.constraints.NotBlank;

public class UserInput {
    @NotBlank
    private String name;
}