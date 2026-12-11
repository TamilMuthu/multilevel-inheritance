import java.util.*;
import java.io.*;

class Addition {
int a = 20;
int b = 10;

    public void addition() {
        System.out.println("Addition: " + (a + b));
  }
}

class Subtraction extends Addition {
    public void subtraction() {
        System.out.println("Subtraction: " + (a - b));
  }
}

class Multiplication extends Subtraction {
    public void multiplication() {
        System.out.println("Multiplication: " + (a * b));
    }
}

class Division extends Multiplication {
    public void division() {
        System.out.println("Division: " + (a / b));
   }
}

class Main {
    public static void main(String[] args) {
        Division obj = new Division();

        obj.addition();
        obj.subtraction();
        obj.multiplication();
        obj.division();
    }
}