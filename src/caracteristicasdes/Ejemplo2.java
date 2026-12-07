/**
 CARACTERÍSTICAS O PARTICULARIDADES DE "String":
 * @author paula
 */
package caracteristicasdes;

public class Ejemplo2 {
    public static void ejemplo2() {
    // Un ejemplo aún más claro y más sencillo:
    String a = "Java";
    String b = "Java";
    String c = new String("Java");

    System.out.println("a = " + a);
    System.out.println("b = " + b);
    System.out.println("c = " + c);
       
    /* Dados 3 Strings a, b y c con el valor "Java"
    Según cómo creemos el String a y b apuntan al mismo objeto
    Comparten el mismo literal "Java" y apuntan al mismo objeto
    Pero c creado con su constructor 'String c = new String("Java");'
    es un OBJETO DIFERENTE EN LA MEMORIA!
    Aunque si comparamos con el método equals que compara el texto,
    con equals comparamos si un texto es igual a otro,
    obtendremos que el objeto a y c son objetos DISTINTOS,
    pero QUE TIENEN EL MISMO TEXTO.   
    */
    System.out.println("Es el String a == al String b: ");
    System.out.println(a == b);  // true: mismo objeto
    System.out.println("Su comparación fue true por lo que a y b apuntan al mismo objeto");
    System.out.println("**********************************");
    
    System.out.println("Es el String a == al String c: ");
    System.out.println(a == c);  // false: objetos distintos
    System.out.println("Su comparación fue false por lo que a y c son OBJETOS DISTINTOS");
    System.out.println("Su comparación fue false porque c fue creado con el constructor new");
    System.out.println("**********************************");
       
    System.out.println("¿Es el String a comparado al String c con el método equals el mismo texto?");
    System.out.println(a.equals(c));  // true: mismo texto
    System.out.println("Su comparación fue true porque con equals a y c contienen el mismo texto, ");
    System.out.println("Aunque sean OBJETOS DISTINTOS contienen el MISMO TEXTO.");
    System.out.println("**********************************");
    
    }
}

