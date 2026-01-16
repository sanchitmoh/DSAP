package com.mavenJava.Hashing;

import static com.mavenJava.Hashing.DigitExtraction.*;

public class Main {
    public static void main(String[] args) {
        ModuloExtraction.initTable();
        int[] keys = {23, 33, 43};

        for (int key : keys) {
           ModuloExtraction.insert(key);
        }

       ModuloExtraction.display();
    }

}
