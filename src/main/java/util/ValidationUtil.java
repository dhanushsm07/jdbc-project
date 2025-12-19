package util;

import exception.ApplicationException;
import model.Applicant;

public class ValidationUtil {

    public static void validate(Applicant applicant) throws ApplicationException {

        if(applicant.getName() == null || applicant.getName().length() < 3)
            throw new ApplicationException("Username should be atleast 3 characters!!");

        if(applicant.getEmail() == null || !applicant.getEmail().contains("@"))
            throw new ApplicationException("Invalid User email");

        if(applicant.getBackground_experience() == null || applicant.getBackground_experience().isEmpty())
            throw new ApplicationException("Background Experience cannot be empty");

        if(applicant.getResume() == null || applicant.getResume().isEmpty())
            throw new ApplicationException("Resume cannot be empty");
    }
}
