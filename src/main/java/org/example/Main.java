package org.example;
import entities.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        //Variáveis de data para manipulação
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        DateTimeFormatter fmt2 = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        System.out.println("Enter client date: ");
        System.out.print("Name: ");
        String nameClient = sc.nextLine();
        System.out.print("Email: ");
        String emailClient = sc.nextLine();
        System.out.print("birth date (DD/MM/YYYY): ");
        String birthDateClient = sc.nextLine();

        LocalDate birthDate = LocalDate.parse(birthDateClient, fmt);

        Client client = new Client(nameClient,emailClient,birthDate);


        System.out.println("Enter order date");
        LocalDateTime agora = LocalDateTime.now(); // data e hora local
        String formatado = agora.format(fmt2);
        LocalDateTime orderDate = LocalDateTime.parse(formatado, fmt2);

        System.out.print("Status: ");
        String statusString = sc.nextLine();
        OrderStatus status = OrderStatus.valueOf(statusString);

        Order order = new Order(orderDate,status,client);

        System.out.print("How many items to this order? ");
        int orderqtd = sc.nextInt();

        for (int i = 0; i < orderqtd; i++) {
            System.out.println("Enter #" + (i + 1) + "item date: ");
            System.out.print("Product name ");
            sc.nextLine();
            String name = sc.nextLine();
            System.out.print("Product price ");
            double price = sc.nextDouble();
            System.out.print("Product quantity ");
            int quantity = sc.nextInt();

            Product product = new Product(name,price);
            OrderItem orderItem =  new OrderItem(orderqtd,price,product);
        }
        System.out.println("--------------------------------");
        System.out.println("Order created");
        System.out.println("------------------------------");
        System.out.println();
        System.out.println(order);


    }
}
