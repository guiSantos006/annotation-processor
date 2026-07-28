package br.com.gui;

import br.com.gui.model.Person;
import br.com.gui.model.PersonBuilder;

public class Main {

    static void main() {
        var person = new PersonBuilder()
                .id(1)
                .name("João")
                .build();
        System.out.println(person);


    }
}
