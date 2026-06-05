

package dtos;

import com.fasterxml.jackson.annotation.JsonInclude;



@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegisterData {

    private String scenario;

    private String firstName;

    private String lastName;

    private String email;

    private String phoneNumber;

    private String occupation;

    private String gender;

    private String password;

    private String confirmPassword;

    private Boolean isValidRegistration;

    private String errorType;

    private String expectedMessage;


    public String getScenario() {
        return scenario;
    }


    public void setScenario(String scenario) {
        this.scenario = scenario;
    }


    public String getFirstName() {
        return firstName;
    }


    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }


    public String getLastName() {
        return lastName;
    }


    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    public String getEmail() {
        return email;
    }


    public void setEmail(String email) {
        this.email = email;
    }


    public String getPhoneNumber() {
        return phoneNumber;
    }


    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    public String getOccupation() {
        return occupation;
    }


    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }


    public String getGender() {
        return gender;
    }


    public void setGender(String gender) {
        this.gender = gender;
    }


    public String getPassword() {
        return password;
    }


    public void setPassword(String password) {
        this.password = password;
    }


    public String getConfirmPassword() {
        return confirmPassword;
    }


    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }


    public Boolean getIsValidRegistration() {
        return isValidRegistration;
    }


    public void setIsValidRegistration(Boolean isValidRegistration) {
        this.isValidRegistration = isValidRegistration;
    }


    public String getErrorType() {
        return errorType;
    }


    public void setErrorType(String errorType) {
        this.errorType = errorType;
    }


    public String getExpectedMessage() {
        return expectedMessage;
    }


    public void setExpectedMessage(String expectedMessage) {
        this.expectedMessage = expectedMessage;
    }

}