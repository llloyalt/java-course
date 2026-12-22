package lesson03.module02_part1.task3;

import java.util.Scanner;

public class Country {
    private String name;
    private String continent;
    private int population;
    private String phoneCode;
    private String capital;
    private String[] cities;

    public void input() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите название страны:");
        name = sc.nextLine();
        System.out.println("Введите название континента:");
        continent = sc.nextLine();
        System.out.println("Введите количество жителей:");
        population = sc.nextInt();
        sc.nextLine();
        System.out.println("Введите телефонный код страны:");
        phoneCode = sc.nextLine();
        System.out.println("Введите название столицы:");
        capital = sc.nextLine();

        System.out.println("Введите количество городов:");
        int count = sc.nextInt();
        sc.nextLine();

        cities = new String[count];
        for (int i = 0; i < count; i++) {
            System.out.println("Введите город " + (i + 1) + ":");
            cities[i] = sc.nextLine();
        }
    }

    public void output() {
        System.out.println("Страна: " + name);
        System.out.println("Континент: " + continent);
        System.out.println("Количество жителей: " + population);
        System.out.println("Телефонный код: " + phoneCode);
        System.out.println("Столица: " + capital);

        System.out.print("Города: ");
        for (int i = 0; i < cities.length; i++) {
            System.out.print(cities[i] + " ");
        }
        System.out.println();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getContinent() { return continent; }
    public void setContinent(String continent) { this.continent = continent; }
    public int getPopulation() { return population; }
    public void setPopulation(int population) { this.population = population; }
    public String getPhoneCode() { return phoneCode; }
    public void setPhoneCode(String phoneCode) { this.phoneCode = phoneCode; }
    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }
    public String[] getCities() { return cities; }
    public void setCities(String[] cities) { this.cities = cities; }
}