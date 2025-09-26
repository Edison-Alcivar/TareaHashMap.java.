
package com.mycompany.java_15;

import java.util.HashMap;

public class Java_15 {

    public static void main(String[] args) {

        // 1. Crear el mapa
        HashMap<String, Object> informacionPersonal = new HashMap<>();

        informacionPersonal.put("Nombre", "Edison Alcivar");
        informacionPersonal.put("Edad", 26);
        informacionPersonal.put("Ciudad", "Jipijapa");

        // 2. Acceder y modificar valores
        System.out.println("Ciudad original: " + informacionPersonal.get("Ciudad"));
        informacionPersonal.put("Ciudad", "Jipijapa"); // Ciudad
        informacionPersonal.put("Profesion", "Licenciado en Enfermeria, Magiter en Salud Publica"); // Profesión

        // 3. Verificar existencia de claves
        if (!informacionPersonal.containsKey("Telefono")) {
            informacionPersonal.putIfAbsent("Telefono", "0962845838");
        }

        // 4. Eliminar una clave
        informacionPersonal.remove("26");

        // 5. Imprimir el resultado
        System.out.println("\nContenido final del HashMap:");
        for (String clave : informacionPersonal.keySet()) {
            Object valor = informacionPersonal.get(clave);
            System.out.println(clave + ": " + valor);
        }
    }
}