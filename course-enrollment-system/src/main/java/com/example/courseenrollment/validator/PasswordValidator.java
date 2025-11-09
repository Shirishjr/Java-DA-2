package com.example.courseenrollment.validator;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.validator.FacesValidator;
import javax.faces.validator.Validator;
import javax.faces.validator.ValidatorException;
import java.util.regex.Pattern;

@FacesValidator("passwordValidator")
public class PasswordValidator implements Validator {

    // At least 8 characters, one letter, one digit, one special character
    private static final String PASSWORD_PATTERN =
            "^(?=.*[A-Za-z])(?=.*\\d)(?=.*[@$!%*#?&])[A-Za-z\\d@$!%*#?&]{8,}$";

    @Override
    public void validate(FacesContext context, UIComponent component, Object value)
            throws ValidatorException {

        if (value == null) {
            return;
        }

        String password = value.toString();

        if (!Pattern.matches(PASSWORD_PATTERN, password)) {
            FacesMessage msg = new FacesMessage(
                    FacesMessage.SEVERITY_ERROR,
                    "Invalid Password",
                    "Password must be at least 8 characters with a digit, letter, and special character (@$!%*#?&)"
            );
            throw new ValidatorException(msg);
        }
    }
}