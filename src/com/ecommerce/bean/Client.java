package com.ecommerce.bean;

import com.as.ecommerce.logging.LoggerHandler;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Client {
    Logger logger = LoggerHandler.getECommerceLogger();
    /**
     * @author praveenkumar raja
     * @version 1.0
     * @since 2025-05-22
     * */
    private Long Id;
    private String Name;
    private String Email;
    private String Phone;
    private String Password;
    private String Address;
    private String City;
    private String State;
    private String Zip;
    private String Country;
    private String CreatedAt;
    private String UpdatedAt;
    private int clientType; // 0 - disabled, 1 - customer, 2 - seller, 3 - admin
    private String ProfileImagePath;

    /**
     * Method user to getId
     * @return Id
     * */
    public Long getId() {
        return Id;
    }

    /**
     * Method user to setId
     * @param id
     * */
    public void setId(Long id) {
        if(id<0){
            logger.log(Level.WARNING, "Id cannot be negative: {0}", id);
            throw new IllegalArgumentException("Id cannot be negative");
        }
        Id = id;
    }

    /**
     * Method user to getName
     * @return Name
     * */
    public String getName() {
        return Name;
    }

    /**
     * Method user to setName
     * @param name
     * */
    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        Name = name;
    }

    /**
     * Method user to getEmail
     * @return Email
     * */
    public String getEmail() {
        return Email;
    }

    /**
     * Method user to setEmail
     * @param email
     * */
    public void setEmail(String email) {
        if (email == null || email.isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        Email = email;
    }

    /**
     * Method user to getPhone
     * @return Phone
     * */
    public String getPhone() {
        return Phone;
    }

    /**
     * Method user to setPhone
     * @param phone
     * */
    public void setPhone(String phone) {
        if (phone == null || phone.isEmpty()) {
            throw new IllegalArgumentException("Phone cannot be null or empty");
        }
        Phone = phone;
    }

    /**
     * Method user to getPassword
     * @return Password
     * */
    public String getPassword() {
        return Password;
    }

    /**
     * Method user to setPassword
     * @param password
     * */
    public void setPassword(String password) {
        if (password == null || password.isEmpty()) {
            throw new IllegalArgumentException("Password cannot be null or empty");
        }
        Password = password;
    }

    /**
     * Method user to getAddress
     * @return Address
     * */
    public String getAddress() {
        return Address;
    }

    /**
     * Method user to setAddress
     * @param address
     * */
    public void setAddress(String address) {
        if (address == null || address.isEmpty()) {
            throw new IllegalArgumentException("Address cannot be null or empty");
        }
        Address = address;
    }

    /**
     * Method user to getCity
     * @return City
     * */
    public String getCity() {
        return City;
    }

    /**
     * Method user to setCity
     * @param city
     * */
    public void setCity(String city) {
        if (city == null || city.isEmpty()) {
            throw new IllegalArgumentException("City cannot be null or empty");
        }
        City = city;
    }

    /**
     * Method user to getState
     * @return State
     * */
    public String getState() {
        return State;
    }

    /**
     * Method user to setState
     * @param state
     * */
    public void setState(String state) {
        if (state == null || state.isEmpty()) {
            throw new IllegalArgumentException("State cannot be null or empty");
        }
        State = state;
    }

    /**
     * Method user to getZip
     * @return Zip
     * */
    public String getZip() {
        return Zip;
    }

    /**
     * Method user to setZip
     * @param zip
     * */
    public void setZip(String zip) {
        if (zip == null || zip.isEmpty()) {
            throw new IllegalArgumentException("Zip cannot be null or empty");
        }
        Zip = zip;
    }

    /**
     * Method user to getCountry
     * @return Country
     * */
    public String getCountry() {
        return Country;
    }

    /**
     * Method user to setCountry
     * @param country
     * */
    public void setCountry(String country) {
        if (country == null || country.isEmpty()) {
            throw new IllegalArgumentException("Country cannot be null or empty");
        }
        Country = country;
    }

    /**
     * Method user to getCreatedAt
     * @return CreatedAt
     * */
    public String getCreatedAt() {
        return CreatedAt;
    }

    /**
     * Method user to setCreatedAt
     * @param createdAt
     * */
    public void setCreatedAt(String createdAt) {
        if (createdAt == null || createdAt.isEmpty()) {
            throw new IllegalArgumentException("CreatedAt cannot be null or empty");
        }
        CreatedAt = createdAt;
    }

    /**
     * Method user to getUpdatedAt
     * @return UpdatedAt
     * */
    public String getUpdatedAt() {
        return UpdatedAt;
    }

    /**
     * Method user to setUpdatedAt
     * @param updatedAt
     * */
    public void setUpdatedAt(String updatedAt) {

        UpdatedAt = updatedAt;
    }

    /**
     * Method user to getClientType
     * @return clientType
     * */
    public int getClientType() {
        return clientType;
    }

    /**
     * Method user to setClientType
     * @param clientType
     * */
    public void setClientType(int clientType) {

        this.clientType = clientType;
    }

    /**
     * Method user to getProfileImagePath
     * @return ProfileImagePath
     * */
    public String getProfileImagePath() {
        return ProfileImagePath;
    }

    /**
     * Method user to setProfileImagePath
     * @param profileImagePath
     * */
    public void setProfileImagePath(String profileImagePath) {

        ProfileImagePath = profileImagePath;
    }

    @Override
    public String toString() {
        return "Client{" +
                "Id=" + Id +
                ", Name='" + Name + '\'' +
                ", Email='" + Email + '\'' +
                ", Phone='" + Phone + '\'' +
                ", Password='" + Password + '\'' +
                ", Address='" + Address + '\'' +
                ", City='" + City + '\'' +
                ", State='" + State + '\'' +
                ", Zip='" + Zip + '\'' +
                ", Country='" + Country + '\'' +
                ", CreatedAt='" + CreatedAt + '\'' +
                ", UpdatedAt='" + UpdatedAt + '\'' +
                ", clientType='" + clientType + '\'' +
                '}';
    }
}
