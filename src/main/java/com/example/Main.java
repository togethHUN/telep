/*
* File: Main.java
* Author: Tóth Gergely
* Copyright: 2026, Tóth Gergely
* Group: Szoft I/N
* Date: 2026-03-09
* Github: https://github.com/
* Licenc: MIT
*/
 





package com.example;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Települések tárolása");
        List<String> cityList = Solution.task01();
        Solution.printCities(cityList);

    }
}