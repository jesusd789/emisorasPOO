package co.edu.udec.poo.jesus.gazabon;

import co.edu.udec.poo.jesus.gazabon.domain.model.SistemaEncuestas;
import co.edu.udec.poo.jesus.gazabon.ui.ConsolaUI;

public class Main {
    public static void main(String[] args) {
        new ConsolaUI(new SistemaEncuestas()).iniciar();
    }
}
