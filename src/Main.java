import java.util.*;

public class Main{
    public static void main(String[] args) {
        System.out.println("----------INTERFAZ COMPARABLE--------------");

        //=> La interfaz Comparable en Java es una forma de definir el orden natural de los
        //objetos de una clase. Al implementar Comparable, una clase indica que sus
        //instancias se pueden ordenar de acuerdo a un orden específico,
        //generalmente en una secuencia ascendente o descendente.

        //La interfaz Comparable es fundamental para varias estructuras de datos de
        //Java que dependen de un orden, como TreeSet y TreeMap, y para algoritmos de
        //ordenación como Arrays.sort() y Collections.sort().

        //El metodo compareTo(Object o) ES EL UNICO METODO DE LA INTERFAZ
        //COMPARABLE. Un objeto a se compara con otro objeto b mediante
        //a.compareTo(b).

        //No necesitas crearla: Comparable ya está definida en la biblioteca estándar de Java dentro del paquete java.lang.
        //Por eso, cuando quieras usarla solo la implementas en tu clase

        //ORDEN NATURAL
        //En Java, el orden natural es el orden predeterminado
        // en el que una clase sabe cómo compararse a sí misma, sin necesidad de un comparador externo.

        //------------------------------------------------------------------------------------------------------- |
        //| **SI QUEREMOS Definir orden natural**| ➡ Tu clase implementa **`Comparable<T>`** e **implementa `compareTo(T o)`**.<br>
        // Este metodo define **cómo** se compara un objeto con otro de **la misma clase**.<br>
        //
        //| **SI QUEREMOS Ordenar lista**| ️ Usas **`Collections.sort(lista)`** o **`lista.sort(null)`**.<br>
        //  Ambas funciones aplican automáticamente el **orden natural** definido en `compareTo`.<br>
        //
        //| **SI QUEREMOS Orden alternativo**| ➡Cuando **no quieres usar el orden natural**, o necesitas un criterio distinto sin modificar la clase,
        // empleas **`Comparator`**.<br>
        // Ej.: `lista.sort(Comparator.comparing(Persona::getNombre))` para ordenar por nombre, aunque el orden natural sea por edad.<br>
        // Esto permite múltiples criterios dinámicos. |

        //| **DEBEMOS TENER Coherencia de igualdad** | ➡ Si dos objetos se consideran “iguales” (`a.compareTo(b) == 0`),
        // **idealmente** `a.equals(b)` debe devolver `true`.<br>
        // 🔸 Implementar también `hashCode()` compatible evita problemas en estructuras ordenadas (`TreeSet`, `TreeMap`).                                                                              |


        //-Ejemplo simple: ordenar personas por edad, USANDO ORDEN NATURAL

                List<Persona> personas = new ArrayList<>();
                personas.add(new Persona("Ana", 25));
                personas.add(new Persona("Luis", 30));
                personas.add(new Persona("Marta", 22));

                System.out.println("Antes de ordenar: " + personas);
                Collections.sort(personas); // usa compareTo
                System.out.println("Después de ordenar por edad: " + personas);

        System.out.println();
        System.out.println("======usando comparator=============");

        //-Ejemplo: Ahora queremos múltiples criterios sin alterar el orden natural, usamos Comparator:

        //  Ordenar por nombre (String → usar comparing)
        personas.sort(Comparator.comparing(Persona::getNombre));
        System.out.println("Por nombre: " + personas);

        //  Ordenar por edad (int → usar comparingInt)
        personas.sort(Comparator.comparingInt(Persona::getEdad));
        System.out.println("Por edad: " + personas);

        //  Ordenar por Edad descendente
        personas.sort(Comparator.comparingInt(Persona::getEdad).reversed());
        System.out.println("Por edad descendente: " + personas);

        // Ordenar por Nombre descendente
        personas.sort(
                Comparator.comparing(Persona::getNombre, String.CASE_INSENSITIVE_ORDER) // ignorar mayúsculas/minúsculas
                        .reversed()
        );
        System.out.println("Por nombre descendente: " + personas);




        //✅ Resumen
        //
        //comparing → para claves que devuelven objetos comparables (String, Integer, etc.).
        //
        //comparingInt / comparingLong / comparingDouble → para tipos primitivos, evitando autoboxing.
        //
        //Se usa esta sintaxis porque el metodo comparing recibe una función clave (Persona::getNombre) que extrae el valor a comparar.
        //
        //Esta API es parte de las expresiones lambda y referencias de metodo introducidas en Java 8, haciéndolo más conciso y seguro en tipos.


    }
}