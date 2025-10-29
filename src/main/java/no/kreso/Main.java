package no.kreso;

import no.kreso.implementations.LeftOpen.NullAsMinimum;
import no.kreso.implementations.RightOpen;
import no.kreso.implementations.LeftOpen;

import java.util.Comparator;
import java.util.Date;


public class Main {
    public static void main(String[] args) {
        RightOpen<Integer> fst = RightOpen.of(1, null);
        RightOpen<Integer> snd = RightOpen.of(4, 18);

        boolean b = snd.subsetOf(fst);
        System.out.println(b);

        Comparator<String> natural = Comparator.naturalOrder();
        Comparator<String> reverse = Comparator.reverseOrder();
        natural.thenComparing(reverse);

        Comparator<Integer> intReverse = Comparator.reverseOrder();
    }
}
