/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.student.questio2;

/**
 *
 * @author PC
 */
import java.util.Scanner;

public class Questio2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int sum = 0;

        System.out.println("Enter numbers (0 to stop):");

        number = input.nextInt();

        while (number != 0) {
            sum = sum + number;
            number = input.nextInt();
        }

        System.out.println("Total = " + sum);
    }
}
