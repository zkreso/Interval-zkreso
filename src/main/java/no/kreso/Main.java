package no.kreso;

import no.kreso.implementations.RightOpen;
import no.kreso.implementations.LeftOpen;


public class Main {
    public static void main(String[] args) {
        RightOpen<String> rightOpen = RightOpen.of("Hello", "World");
        LeftOpen<String> leftOpen = LeftOpen.of("Hello", "World!");
    }
}
