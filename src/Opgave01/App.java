package Opgave01;

import java.sql.SQLOutput;
import java.util.HashSet;
import java.util.Set;

public class App {
    public static void main(String[] args) {
        Set<Bil> biler = new HashSet<>();
        Bil bil = new Bil(1234,"Audi", "Q4", "Rød");
        biler.add(bil);
        biler.add(bil);
        biler.add(bil);
        biler.add(bil);
        System.out.println(bil);

        System.out.println(biler.isEmpty());
        System.out.println("----------------------------");

        biler = new HashSet<>();
        System.out.println(biler.isEmpty());

        biler.add(new Bil(1234,"Audi", "Q4", "Rød"));
        biler.add(new Bil(1234,"Audi", "Q4", "Rød"));
        biler.add(new Bil(1234,"Audi", "Q4", "Rød"));
        biler.add(new Bil(1234,"Audi", "Q4", "Rød"));

        System.out.println(biler);
    }
}
