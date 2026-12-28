package by.emall.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegData {
    String firstName;
    String lastName;
    String patronymicName;
    String phoneNumber;
    String mail;
    String password;
    String rePassword;
    String wrapperTitle;
}