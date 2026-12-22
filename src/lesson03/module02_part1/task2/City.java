package lesson03.module02_part1.task2;

import java.util.Scanner;

public class City {
    private String name;
    private String region;
    private String country;
    private int population;
    private String postalCode;
    private String phoneCode;

    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите название города:");
        name = sc.nextLine();
        System.out.println("Введите название региона:");
        region = sc.nextLine();
        System.out.println("Введите название страны:");
        country = sc.nextLine();
        System.out.println("Введите количество жителей:");
        population = sc.nextInt();
        sc.nextLine();
        System.out.println("Введите почтовый индекс:");
        postalCode = sc.nextLine();
        System.out.println("Введите телефонный код города:");
        phoneCode = sc.nextLine();
    }

    public void output() {
        System.out.println("Город: " + name);
        System.out.println("Регион: " + region);
        System.out.println("Страна: " + country);
        System.out.println("Количество жителей: " + population);
        System.out.println("Почтовый индекс: " + postalCode);
        System.out.println("Телефонный код: " + phoneCode);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }
    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
}