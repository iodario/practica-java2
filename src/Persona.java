

//El metodo compareTo(Object o) ES EL UNICO METODO DE LA INTERFAZ
//COMPARABLE. Un objeto a se compara con otro objeto b mediante
//a.compareTo(b).

//Si una clase implementa Comparable, sus instancias pueden ordenarse directamente
// usando Collections.sort(lista) o lista.sort(null).


//--Ejemplo
//--siendo T tipo de dato

//public interface Comparable<T>{
//    int compareTo(T otro),
//}

//public int compareTo(T otro);


//--compareTo DEVUELVE
//
//● ENTERO NEGATIVO si el objeto de la clase (this) es menor al especificado por parámetro. (this < otro.)
//● CERO si el objeto de la clase (this) es igual al especificado por parámetro. (this == otro)
//● ENTERO POSITIVO si el objeto es mayor al especificado por parámetro (this > otro)


//Comparable<Persona> significa que esta clase implementa la interfaz Comparable
// especializada para comparar objetos del tipo Persona.
//Las <> (llamadas angle brackets) indican un parámetro de tipo genérico.
//CompareTo recibirá siempre un objeto Persona en lugar de un Object genérico.


//-Ejemplo simple: ordenar personas por edad, USANDO ORDEN NATURAL

import java.util.*;

public class Persona implements  Comparable <Persona>  {

    private String nombre;
    private int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }

    //no necesario si usamos  personas.sort(Comparator.comparing
    @Override
    public int compareTo(Persona otra) {
        return Integer.compare(this.edad, otra.edad); // orden natural por edad
    }

    //si queremos un orden alfabetico modificamos compareTo
    //@Override
    //public int compareTo(Persona otra) {
    //    return this.nombre.compareToIgnoreCase(otra.nombre);
    //}

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }


    }

