/**
 CARACTERÍSTICAS O PARTICULARIDADES DE "String":
 * @author paula
 */
package caracteristicasdes;

public class CaracteristicasDeS {

    public static void main(String[] args) {
       
        /* Podemos crear un String de 2 maneras 
            y tendrá diferentes espacios en la memoria: */
        
        // Primera forma (la más típica) Declarar un String y asociarlo a una cadena:
        String titulo1 = "El señor de los Anillos";
        
        // Segunda forma (con el constructor que es menos típica pero también utilizable):
        String titulo2 = new String("El señor de los Anillos");
        
        // Particularidades de los String:
        // Declaro titulo3 con el mismo LITERAL que es la cadena "El señor de los Anillos"
        String titulo3 = "El señor de los Anillos";
        
        // Particularidad 1: Los literales iguales se comparten
        /* Es decir, que si yo comparo titulo1 con titulo3,
           veré que apuntan al mismo Objeto String. */
        System.out.println("==== Particularidad 1: Los literales iguales se comparten ====");
        System.out.println("El resultado de la comparación de titulo1 con titulo3 es: ");
        System.out.println(titulo1 == titulo3); // true: mismo objeto
        System.out.println("Esto indica que 'Los literales iguales se comparten' ");
        System.out.println("Apuntan al mismo Objeto String tanto titulo1 como titulo3.");
        System.out.println("==== CONCLUSIÓN: El resultado es true porque apuntan al MISMO OBJETO");
        System.out.println("***********************************");
        
        /* Particularidad 2: El objeto creado con el constructor new 
        aunque comparta el mismo texto, es un Objeto DIFERENTE!!!
        Es decir: String titulo2 = new String("El señor de los Anillos");
        titulo2 es un Objeto DIFERENTE en memoria
        Aquí los literales NO se comparten aunque sean iguales,
        en memoria son 2 OBJETOS DIFERENTES.
        */
        System.out.println("==== Particularidad 2: El objeto creado con el constructor new ====");
        System.out.println("Aunque comparta el mismo texto, es un Objeto DIFERENTE!!");
        System.out.println("Vamos a comparar ahora titulo1 con titulo2 y veremos que da false: ");
        System.out.println(titulo1 == titulo2); // false: OBJETOS DISTINTOS
        System.out.println("==== CONCLUSIÓN: El resultado es false porque son OBJETOS DISTINTOS");
        System.out.println("***********************************");
    
        
        System.out.println("Veamos otro ejemplo más sencillo en Ejemplo2: ");
        Ejemplo2.ejemplo2();
    }  
}
