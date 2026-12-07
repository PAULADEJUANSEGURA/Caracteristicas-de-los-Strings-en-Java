# CaracteristicasDeS

Proyecto didáctico en Java que muestra las particularidades de la clase `String`: cómo se almacenan en memoria y la diferencia entre comparar con `==` y con `equals()`.

## Contenido

```
caracteristicasdes/
├── CaracteristicasDeS.java   # Clase principal (main)
└── Ejemplo2.java             # Ejemplo adicional, más sencillo
```

## Conceptos que se explican

### 1. Los literales iguales se comparten
Al declarar dos `String` con el mismo literal, ambas variables apuntan al **mismo objeto** en memoria (el *String pool*).

```java
String titulo1 = "El señor de los Anillos";
String titulo3 = "El señor de los Anillos";
System.out.println(titulo1 == titulo3); // true
```

### 2. `new String(...)` crea un objeto diferente
Aunque el texto sea idéntico, usar el constructor crea un **objeto nuevo** en memoria.

```java
String titulo2 = new String("El señor de los Anillos");
System.out.println(titulo1 == titulo2); // false
```

### 3. `==` compara referencias, `equals()` compara texto
En `Ejemplo2` se ve con `"Java"`:

| Comparación        | Resultado | Motivo                                  |
|--------------------|-----------|-----------------------------------------|
| `a == b`           | `true`    | Mismo literal, mismo objeto             |
| `a == c`           | `false`   | `c` fue creado con `new`, objeto distinto |
| `a.equals(c)`      | `true`    | Ambos contienen el mismo texto          |

> **Conclusión:** para comparar el contenido de dos `String` usa siempre `equals()`; `==` solo indica si son el mismo objeto.

## Requisitos

- JDK 25
- Opcional: un IDE como NetBeans (el proyecto usa el paquete `caracteristicasdes`)

El programa imprime por consola las dos particularidades y, al final, llama a `Ejemplo2.ejemplo2()` para mostrar el ejemplo con `a`, `b` y `c`.

## Autora

Paula de Juan con ayuda de Claude y Consultando los siguientes apuntes en Claude y Chat GPT

## Adjunto PDF con Apuntes para entender el uso de la memoria STACK y la memoria HEAP
[Particularidades de los String en Java y Manejo de Memoria en Java: STACK y HEAP](Manejo_de_Memoria_en_Java_STACK_HEAP_Particularidades_de_los_String_en_Java.pdf)
