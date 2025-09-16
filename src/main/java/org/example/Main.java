package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("perro coreanos 🌭");
        System.out.println("1 perro lobo salchicha ranchera doble y papas picante--> 20000");
        System.out.println("2 perro hermafrodita triple tocina y salchicha xl-->30000");
        System.out.println("3 perro marinero salchicha delangosta--<40000");
        System.out.println("4 perro montañero platanitos y mayonesade aguardiente --<25000");
        System.out.println("5 perro caleño salchicha con salsa de chontaduro--<20000");
        System.out.println("6 perro barraquillero butifarra y suero costeño--<18000");
        System.out.println("7 perro venezolano salchicha enpanizadaen harinapan y diablito 10000--<");
        System.out.println("8 perro infiel carne mixta con salsa picante 5000");
        System.out.println("9 perro vegetariono carne de carbel con salsa soya --<30000");
        System.out.println("10 perro africano longaniza antioqueña 15000");
        System.out.println("TERMINAR ORDEN");
        Scanner LeerOrden= new Scanner(System.in);
        Integer opcion=0;
        while (opcion !=11);
        System.out.println("bienvenido a perritos coreanos 🎌");
        System.out.println("Registro de pedidos");
        System.out.println(" que perros deseas ordenar");
        opcion= LeerOrden.nextInt();
        System.out.println("cuantos perros deseas?");
        Integer cantidadperros= LeerOrden.nextInt();

        //evaluando el pedido
        System.out.println("su perro elegido fue..........."+opcion);
        System.out.println("la cantidad de perros fue....."+cantidadperros);


    }
}