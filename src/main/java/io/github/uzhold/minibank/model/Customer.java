package io.github.uzhold.minibank.model;

import java.time.LocalDate;
import java.util.Objects;

public class Customer {
    private static long counter =0;
    private final long customerId;
    private String fullName;
    private final LocalDate birthDate;
    private String passportId;

    public Customer(String fullName, LocalDate birthDate, String passportId) {
        validateFullName(fullName);
        if(birthDate == null){
            throw new IllegalArgumentException("Birthday field cannot be null");
        }
        if(birthDate.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("Are you alien?");
        }
        if(birthDate.isAfter(LocalDate.now().minusYears(18))){
            throw new IllegalArgumentException("You are under 18");
        }
        validatePassport(passportId);

        this.fullName = fullName;
        this.birthDate = birthDate;
        this.passportId = passportId;
        this.customerId = ++counter;
    }
    private void validateFullName(String name){
        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("Name field cannot be empty");
        }
    }
    private void validatePassport(String passport){
        if(passport ==null ||!passport.matches("[A-Z]{2}\\d{7}")){
            throw new IllegalArgumentException("Wrong PassportId format");
        }
    }

    public static long getCounter() {
        return counter;
    }

    public long getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPassportId() {
        return passportId;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Customer customer = (Customer) o;
        return customerId == customer.customerId;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(customerId);
    }

    public void setPassportId(String passportId) {
        validatePassport(passportId);
        this.passportId = passportId;
    }

    public void setFullName(String fullName) {
        validateFullName(fullName);
        this.fullName = fullName;
    }
}
