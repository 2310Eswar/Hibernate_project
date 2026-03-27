package com.hibernate.crud.util;

import com.hibernate.crud.dto.OwnerDTO;
import com.hibernate.crud.enums.Gender;
import com.hibernate.crud.enums.PetType;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Scanner;

public class InputUtil {
    public  static void menus(){
        System.out.println("1 to save owner");
        System.out.println("2 to find owner");
        System.out.println("3 to update pet details");
        System.out.println("4 to delete owner ");
        System.out.println("5 to find all owner ");

    }
    public static int getInput(Scanner sc){
        int option = sc.nextInt();
        if(option==1||option==2||option==3||option==4||option==5){
            return option;
        }
        else{
             menus();
            return getInput(sc);
        }
    }
    public static boolean wantToContinue(Scanner sc){
        System.out.println("'Y' to continue 'N' to Exit");
        char option =sc.next().toUpperCase().charAt(0);
        return option=='Y';

    }
    public static OwnerDTO getOwner(Scanner sc){
        OwnerDTO ownerDTO=new OwnerDTO();
        try{
            System.out.println("Enter the OwnerID: ");
        ownerDTO.setId(sc.nextInt());
        System.out.print("Enter the Frist Name: ");
        ownerDTO.setFirstName(sc.next());
        System.out.print("Enter the LastName: ");
        ownerDTO.setLastName(sc.next());
        System.out.print("Enter the Gender: "+ Arrays.asList(Gender.values())+": ");
        ownerDTO.setGender(Gender.valueOf((String)sc.next()));
        System.out.print("Enter the City: ");
        ownerDTO.setCity(sc.next());
        System.out.print("Enter the State: ");
        ownerDTO.setState(sc.next());
        System.out.print("Enter the Mobile Number: ");
        ownerDTO.setMobileNumber(sc.next());
        System.out.print("Enter the Email: ");
        ownerDTO.setEmailId(sc.next());
        System.out.print("Enter the Petid: ");
        ownerDTO.setPetId(sc.nextInt());
        System.out.print("Enter the pet Name: ");
        ownerDTO.setPetName(sc.next());
        System.out.print("Enter the pet DOB: ");
        ownerDTO.setPetBirthDate(convertDate(sc.next()));
        System.out.print("Enter the pet Gender"+Arrays.asList(Gender.values())+": ");
        ownerDTO.setPetGender(Gender.valueOf(sc.next()));
        System.out.print("Enter the Pet Type: "+Arrays.asList((PetType.values()))+": ");
        ownerDTO.setPetType(PetType.valueOf(sc.next()));
            return ownerDTO;
        }
        catch (Exception e){
            System.out.println("Enter the Valid data");
            return getOwner(sc);
        }

    }
    public static LocalDate convertDate(String petBirthDate) {
        DateTimeFormatter format=DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return LocalDate.parse(petBirthDate, format);
    }
    public static int getOwnerId(Scanner sc){
        System.out.println("Enter the owner Id");
        int ownerId= sc.nextInt();
        if(ownerId<1){
            return getOwnerId(sc);
        }
        else{
            return ownerId;
        }
    }
    public  static String getPetName(Scanner sc){
        System.out.println("Enter the pet name: ");
        return sc.next();
    }
}
