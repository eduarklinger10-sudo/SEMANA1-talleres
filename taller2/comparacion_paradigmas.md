
## Ejercicio 02 Comparación de Paradigmas

## Programación Estructurada

Es un enfoque donde el código se organiza en funciones y variables globales.
No existe el concepto de “objeto”, solo estructuras lineales de datos.

## Ejemplo

String nombre = "KitKat";
double precio = 2500;
int stock = 150;

void mostrarInformacion() {
    System.out.println("Producto: " + nombre);
    System.out.println("Precio: $" + precio);
    System.out.println("Stock: " + stock + " unidades");
}

## Programación Orientada a Objetos (POO)

La POO organiza el código en clases y objetos.
Cada clase representa un modelo del mundo real, con sus atributos (datos) y métodos (acciones).

## Ejemplo

class Producto {
    String nombre;
    double precio;
    int stock;

    // Constructor
    Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    void mostrarInformacion() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock + " unidades");
    }
}

public class Main {
    public static void main(String[] args) {
        Producto KitKat = new Producto("KitKat", 2500, 150);
        KitKat.mostrarInformacion();
    }
}

## Análisis Comparativo

## 1. ¿Cuál enfoque es más fácil de entender?

    Para un caso simple, el estructurado es más directo.
    POO puede parecer más complejo, pero es más organizado.

## 2. ¿Cuál permite manejar múltiples datos más fácilmente?

    POO, porque puedes crear múltiples "objetos" con sus propios datos.

## 3. ¿Cuál es más escalable para un sistema grande?

    POO, ya que permite agrupar datos y comportamientos en clases, facilitando mantenimiento y expansión del sistema.

## Conclusiones

Para casos simples, la programación estructurada es rápida y fácil de implementar.

Para sistemas grandes, la POO resulta más ordenada, modular y escalable.

El uso de clases y objetos facilita la reutilización del código y el mantenimiento a largo plazo.
