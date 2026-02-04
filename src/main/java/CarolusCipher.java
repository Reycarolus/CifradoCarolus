/*
* Funcionamiento del cifrado/descifrado
El proceso de cifrado transforma un mensaje original en un mensaje ilegible utilizando una clave textual.
El algoritmo recorre el mensaje carácter a carácter y aplica las siguientes reglas:
•	Solo se cifran las letras del alfabeto.
•	Espacios, números y símbolos se mantienen sin cambios.
•	A cada letra se le aplica un desplazamiento que coincide con el valor dado a cada una de las letras de la palabra clave.
•	La clave se utiliza de forma cíclica, repitiéndose si el mensaje es más largo que la palabra clave.
•	Se respeta si la letra original es mayúscula o minúscula.
•	Una vez cifrado el mensaje, el resultado se invierte para aumentar la seguridad.
El mensaje obtenido es el texto cifrado, que no puede interpretarse correctamente sin conocer la clave utilizada.
Para el proceso de descifrado se realiza el proceso de forma inversa:
•	Se desinvierte el mensaje.
•	Se realiza el desplazamiento inverso.
•	Al igual que en el cifrado, los caracteres que no son letras se mantienen sin modificar.
•	Se conserva el uso de mayúsculas y minúsculas.
 */
public static String cifrar(String mensaje, String clave) {
    StringBuilder mensajeCifrado = new StringBuilder();
    int indiceClave = 0;

    for (int i = 0; i < mensaje.length(); i++) {
        char caracter = mensaje.charAt(i);

        if (Character.isLetter(caracter)) {
            boolean esMayuscula = Character.isUpperCase(caracter);
            char base = esMayuscula ? 'A' : 'a';

            int desplazamiento = Character.toUpperCase(clave.charAt(indiceClave)) - 'A' + 1;
            char nuevoCaracter = (char) ((caracter - base + desplazamiento) % 26 + base);

            mensajeCifrado.append(nuevoCaracter);
            indiceClave = (indiceClave + 1) % clave.length();
        } else {
            // Se mantienen espacios, símbolos y números
            mensajeCifrado.append(caracter);
        }
    }
    return mensajeCifrado.reverse().toString();
}

public static String descifrar(String mensajeCifrado, String clave) {
    String mensaje = new StringBuilder(mensajeCifrado).reverse().toString();
    StringBuilder mensajeDescifrado = new StringBuilder();
    int indiceClave = 0;

    for (int i = 0; i < mensaje.length(); i++) {
        char caracter = mensaje.charAt(i);

        if (Character.isLetter(caracter)) {
            boolean esMayuscula = Character.isUpperCase(caracter);
            char base = esMayuscula ? 'A' : 'a';

            int desplazamiento = Character.toUpperCase(clave.charAt(indiceClave)) - 'A' + 1;
            char caracterOriginal = (char) ((caracter - base - desplazamiento + 26) % 26 + base);

            mensajeDescifrado.append(caracterOriginal);
            indiceClave = (indiceClave + 1) % clave.length();
        } else {
            mensajeDescifrado.append(caracter);
        }
    }

    return mensajeDescifrado.toString();
}

void main() {
    String mensajeOriginal = "Hola Mundo!";
    String clave = "DAM";

    String mensajeCifrado = cifrar(mensajeOriginal, clave);
    String mensajeDescifrado = descifrar(mensajeCifrado, clave);

    IO.println("Mensaje original: " + mensajeOriginal);
    IO.println("Mensaje cifrado: " + mensajeCifrado);
    IO.println("Mensaje descifrado: " + mensajeDescifrado);
}

