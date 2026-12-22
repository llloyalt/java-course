package lesson03.module02_part1.task1;

import java.util.Scanner;

public class Person {
    private String fullName;
    private String birthDate;
    private String phone;
    private String city;
    private String country;
    private String address;

    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите ФИО:");
        fullName = sc.nextLine();
        System.out.println("Введите дату рождения:");
        birthDate = sc.nextLine();
        System.out.println("Введите телефон:");
        phone = sc.nextLine();
        System.out.println("Введите город:");
        city = sc.nextLine();
        System.out.println("Введите страну:");
        country = sc.nextLine();
        System.out.println("Введите домашний адрес:");
        address = sc.nextLine();
    }

    public void output() {
        System.out.println("ФИО: " + fullName);
        System.out.println("Дата рождения: " + birthDate);
        System.out.println("Телефон: " + phone);
        System.out.println("Город: " + city);
        System.out.println("Страна: " + country);
        System.out.println("Домашний адрес: " + address);
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}