//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Calendar;
import java.util.Random;

void main() {

    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    //Vehiculo vehiculo1;
    int edad, diaHoy, mesHoy, añoHoy;
    diaHoy = Calendar.getInstance().get(Calendar.DAY_OF_MONTH);
    mesHoy = Calendar.getInstance().get(Calendar.MONTH);
    añoHoy = Calendar.getInstance().get(Calendar.YEAR);
    System.out.println("La fecha de hoy es:" + diaHoy + "/" + mesHoy + "/" + añoHoy);
    Vehiculo vehiculo3;
    Vehiculo vehiculo1 = new Vehiculo("4050 ABJ", "VW", "GTI", "Blanco", 100.0);
    Vehiculo vehiculo2 = new Vehiculo("2345 JVM", "Seat", "León", "Negro");
    MisVehiculos.recibirVehiculoAlquilado(vehiculo2);
    //System.out.println(vehiculo1.color);
    //System.out.println("Matricula: " + vehiculo1.matricula);
    //System.out.println("Marca y modelo: " + vehiculo1.marca + " " + vehiculo1.modelo);
    //System.out.println("color: " + vehiculo1.color);
    //System.out.println("Tarifa: " + vehiculo1.tarifa);


    System.out.println("El objeto vehiculo1 está disponible: " + vehiculo1.getDisponible());
    vehiculo1.setTarifa(90.0);
    System.out.println("Matricula: " + vehiculo1.getMatricula());
    System.out.println("Tarifa: " + vehiculo1.getTarifa());

    if (vehiculo2 == null) {
        System.out.println("vehiculo2 es una referencia null");
    }

    if (vehiculo2 != null) {
        System.out.println("vehiculo2 está instanciado");
    }

    vehiculo3 = vehiculo1;

    System.out.println("Matricula: " + vehiculo3.getMatricula());
    System.out.println("Tarifa: " + vehiculo3.getTarifa());

    vehiculo3.setTarifa(50.0);

    System.out.println("Tarifa: " + vehiculo1.getTarifa());
    System.out.println("Tarifa: " + vehiculo3.getTarifa());

    //invocación del metodo getAtributos para mostrar los datos del objeto vehiculo

    System.out.println("Datos del vehiculo " + vehiculo1.getAtributos());

    MisVehiculos.recibirVehiculoAlquilado(vehiculo1);

    System.out.println("El objeto vehiculo1 está disponible: " + vehiculo1.getDisponible());

    System.out.println("Datos del vehiculo: " + vehiculo1.getAtributos(20.0));
    System.out.println("Datos vehiculo2: " + vehiculo2.getAtributos());

    // Extensión de clases Composición

    Cliente cliente1 = new Cliente("20435624x", "Juna", "Pérez");
    VehiculoAlquilado alquiler1 = new VehiculoAlquilado(cliente1, vehiculo1, 11, 11, 2011, 2);

    System.out.println("Vehiculo alquilado");
    System.out.println("Cliente: " +
            alquiler1.getCliente().getNif() + " " +
            alquiler1.getCliente().getNombre() + " " +
            alquiler1.getCliente().getApellidos());

    System.out.println("Vehiculo: " + alquiler1.getVehiculo().getMatricula());

    //polimorfismo

    //Turismo miTurismo = new Turismo("4060 TUR", "Skoda", "Fabia", "Blanco", 90.0, 2, false);
    Deportivo miDeportivo = new Deportivo("4070 DEP", "Ford", "Mustang", "Rojo", 150.0, 2000);
    Furgoneta miFurgoneta = new Furgoneta("4080 FUR", "Fiat", "Ducato", "Azul", 80.0, 1200, 8);

    System.out.println("Vehiculo: " + vehiculo1.getAtributos());
    //System.out.println("Turismo: " + miTurismo.getAtributos());
    System.out.println("Deportivo: " + miDeportivo.getAtributos());
    System.out.println("Furgoneta: " + miFurgoneta.getAtributos());

    //System.out.println("Turismo: " + miTurismo.getMatricula() + " " + miTurismo.getMarca() + " " + miTurismo.getModelo());

    // Conversión ascendente de tipos
    //Vehiculo miVehiculo = new Turismo("4090 TUR", "Skoda", "Fabia", "Negro", 90.0, 2, true);
    //System.out.println("Vehiculo " + miVehiculo.getAtributos());

    Vehiculo miTurismo = new Turismo("4090 TUR", "Skoda", "Fabia", "Negro", 90.0, 2, true);

    //Vehiculo miVehiculo = miTurismo;
    //System.out.println("Vehículo " + miVehiculo.getAtributos());

    //Conversión descendente de tipos
    Vehiculo miVehiculo = new Turismo("4090 TUR", "Skoda", "Fabia", "Negro", 90.0, 2, true);
    Turismo miNuevoTurismo = (Turismo) miVehiculo;

    System.out.println("El valor de PI ES: " + Circulo.PI);

    Circulo miCirculo = new Circulo(10.0);

    System.out.println("El radio del circulo es " + miCirculo.getRadio() + " SU PERIMETRO ES "
            + miCirculo.calcularPerimetro() + " y su area es " + miCirculo.calcularArea());

    //***********
    // Metodo contructor a partir de un valor de tipo simple
    Character letra = new Character('A');
    Integer numero = new Integer(10);
    System.out.println("metodos" + letra + numero);

    // Metodo constructor que recibe una cadena de texto y la traduce al tipo simple
    Integer numero1 = new Integer("100");
    System.out.println("cadena a tipo simple: " + numero1);


    //Metodo toString que transforma el valor almacenado en una cadena
    Integer numero2 = new Integer("100");
    System.out.println("a una cadena: " + numero2.toString());

    System.out.println("numero1 = numero2 " + numero2.equals(numero1));

    // La clase String
    String nombre = "Juan";
    String apellidos = "Gonzalez López";

    String mensaje = new String("Hola Mundo");

    String hola = new String("Hola");
    String espacio = new String(" ");
    String mundo = new String("Mundo");
    String holaMundo = hola + espacio + mundo;
    System.out.println(holaMundo);

    System.out.println("El texto " + holaMundo + " tiene " + holaMundo.length() + " letras.");

    // Comparar cada ñetra de dos objetos
    String nombre1 = "Angel";
    String nombre2 = "Carlos";

    System.out.println(nombre1.contentEquals(nombre2));

    String año = String.valueOf(2011);

    System.out.println("La primera letra de holamundo es " + holaMundo.charAt(0));

    // estructura de control
    //if
    int calificacion = 10;
    if (calificacion == 10) {
        System.out.println("Matricula de honor");

    }

    //if-else
    int numero4 = 5;
    if (numero4 % 2 == 0)
        System.out.println("El numero es par");
    else
        System.out.println("El número es impar");

    if (numero4 % 2 != 0)
        System.out.println("El numero es impar");
    else
        System.out.println("El número es par");

    // Sentencia if-else

    int calificacion1 = 4;

    if (calificacion1 == 10) {
        System.out.println("Matricula de honor");
    } else {
        if (calificacion1 == 9) {
            System.out.println("Sobresaliente");
        } else {
            if (calificacion1 == 7 || calificacion1 == 8) {
                System.out.println("Notable");
            } else {
                if (calificacion1 == 5) {
                    System.out.println("Aprobado");
                } else {
                    System.out.println("Suspenso");
                }

            }

        }
    }


    // if-else-if
    int calificacion2 = 2;
    if (calificacion2 == 10) {
        System.out.println("Matricula de Honor");
    } else if (calificacion2 == 9) {
        System.out.println("Sobresaliente");
    } else if (calificacion2 >= 7) {
        System.out.println("Notable");
    } else if (calificacion2 == 6) {
        System.out.println("Bien");
    } else if (calificacion2 == 5) {
        System.out.println("Aprobado");
    } else {
        System.out.println("SUspenso");

    }


    // switch
    int calificacion3 = 52;
    int categoria;

    if (calificacion3 < 80) {
        categoria = 1;
    } else if (calificacion3 < 120) {
        categoria = 2;
    } else {
        categoria = 3;
    }

    switch (categoria) {
        case 1:
            System.out.println("La categoria es 'C' de consultor junior");
            break;

        case 2:
            System.out.println("La categoria es 'B' de consultor Senior");
            break;

        case 3:
            System.out.println("La categoria es 'A' de socio");
            break;

        default:
            System.out.println("Categoria no válida");
    }


    int calificacion4 = 11;

    switch (calificacion4) {
        case 0:
        case 1:
        case 2:
        case 3:
        case 4:
            System.out.println("Suspenso");
            break;
        case 5:
            System.out.println("aprobado");
            break;
        case 6:
            System.out.println("Bien");
            break;
        case 7:
        case 8:
            System.out.println("Notable");
            break;
        case 9:
            System.out.println("Sobresaliente");
            break;
        case 10:
            System.out.println("Matricula de Honor");
            break;
        default:
            System.out.println("rt443344444");
            break;
    }

    //el operador condicional

    int edad1 = 16;
    String txt;
    txt = (edad1 >= 18) ? "Mayor de Edad" : "Menor de edad";
    System.out.println(txt);


    //while se debe utilizar cuando no se sabe el numero ed veces que se va ha repetir el bloque de sentencias
    //while
    int n = 5;
    int factorial = 1;
    int i = 1;

    while (i <= n) {
        factorial = factorial * i;
        i++;
    }

    System.out.println(factorial);

    // do-while se debe utilizar cuando el bloque de sentencias se debe ejecutar al menos una vez
    do {
        factorial = factorial * i;
        i++;
    } while (i <= n);

    System.out.println(factorial);

    // for se utiliza cuando se sabe el número de veces que se va ha repetir el bloque de sentencias
    for (int j = 1; j <= n; j++) {
        factorial = factorial * 1;
    }

    System.out.println(factorial);

    for (int k = 1; k <= 5; k++) {
        System.out.println(k);
        for (int l = 2; l <= 4; l++) {
            System.out.println(l);
            for (int m = 3; m <= 6; m++) {
                System.out.println(m);
                System.out.println("HolaMUndo");
            }


        }

    }

    // utilice una estructura while para determinar nediante restas sucesivas si un número entero positivo es par
    int num = 6;
    while (num >= 2) {
        num = num - 2;

    }

    if (num == 0) {
        System.out.println("El numero es par");
    } else {
        System.out.println("El numero es impar");
    }


    Random random = new Random();

    int numRand;
    do {
        numRand = (int) (100 * Math.random());
        System.out.println(numRand);
        if(numRand == 25)
            break;
    } while (numRand != 50);


    //exponente-potecia-base
    //base - exponente - potencia(resultado)
    // potencia = base x base x base x base x base
    int base = 2;
    int exponente = 10;
    int potencia = 1;
    for (int h = 1; h <= exponente; h++ ){
        potencia = potencia * base;
    }

    System.out.println("La potencia es: " + potencia);

    // cuando se ejecuta el break, el flujo del programa continúa en la sentencia
    // inmediatamente posterior a la structura de repetición
    // o al switch
    // cuando se ejecuta el continue, se deja de ejecutar el resto del bloque
    // de sentencias
    // de la estructura iterativa para volver al inicio de esta.

    //desarrolle un programa que cuente con el número de vocales, consonantes, y espacios
    // de una cadena de caracteres
    //utilice un for para comparar cada una de las letras de la frase
    //dentro del for utilice un switch para seleccionar entre vocales,consonantes y espacios
    //las variables vocales, consonantes y espacios se inicializan a cero y se utilizan
    //para contar el número de veces que aparecen en la frase
    //defina una variable letra de tipo char. Almacene la letra correspondiente a la
    // posición i de la cadena de caracteres. Utilice el metodo chartAt(i) de la clase
    // String para copiar el valor de este caracter a la vriable letra

    String frase = "contar el número de veces que aparecen en la frase";
    int vocales = 0;
    int consonantes = 0;
    int espacios = 0;
    char letra1;
    for (int j = 0; j < frase.length(); j++) {
        letra1 = frase.charAt(j);
        switch (letra1){
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
            case 'A':
            case 'E':
            case 'I':
            case 'O':
            case 'U': vocales++;
                      break;
            case ' ': espacios++;
                      break;
            default: consonantes++;
                    break;
        }
    }

    System.out.println("La frase " + frase + " tiene " + vocales + " vocales "
                        + consonantes + " consonantes y " + espacios + " espacios. " );

    // uso del continue en un for
    //Desarrole un programa que muestre por consola los numeros pares entre 2 y 10.
    // Utilice un for para valores de i de 1 a 10 y aplique la sentencia continue
    // para interrunpir la ejecución de las iteraciones impares.

    for (int m = 1; m<= 10; m++){
        if(m % 2 != 0)
            continue;

        System.out.println("Numeros pares: " + m);
    }

    //Estructuras de almacenamiento
    //Arrays permite almacenar muchos objetos de la misma clase e identificarlos
    //con el mismo nombre.


    //int[] numerosEnteros; array de tipo int
    // double[] numerosReales; array de tipo double
    //String[] nombres; array de tipo String
    //Object[] objetos; array de clase object
    // Vehiculo[] vehiculos; array de la clase Vehiculo
    //Turismo[] turismos; array de la clase Turismo

    // además de declarar un array es necesario indicar el números de elementps
    // que va a almacenar
    // antes de hacer referencia a los elementos del array es necesario instanciar el
    // objeto
    // Cunado se instancia un objetos del array  se asigna un espacio de memoria
    // para almacenar los elementos del array
    // es necesario saber el número de elementos que va a almacenar

    // nombres = new String[100];
    // vehiculos = new Vehiculos[50];

    // se puede inicializar al momento de la declaración
    // int numerosEnteros = new int[10];
    // String nombres = new String[100];
    // Vehiculo[] vehiculos = new Vehiculo[50];
    // Turismo[] turismos = new Turismos[50];

    // un array tambien se puiede inicializar indicando la lista de valores que va almacenar

    String[] diasLaborables = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes"};
    int[] enteros1 = {0, 1, 2, 3, 4, 5, 6, 7, 8,9,10};

    // para hacer referencia a cada elemento de un array es necesario indicar
    // la posición que ocupa en la estructura de almacenamiento.


    // el atributo length de un array almacena un valor numérico que se puede consultar
    // pero no se puede modificar. Es una buena práctica de programación utilizar el atributo
    // length para hacer referencia al tamaño del objeto
    int[] notas = {4, 9, 7, 5,10};
    for (int b = 0; b < notas.length - 1; b++)
        System.out.println("notas["+ b +"] es " + notas[b]);

    for (int nota : notas)
        System.out.println(nota);

    for (String dia : diasLaborables)
        System.out.println(dia);


    Vehiculo[] vehiculos = { new Turismo("4060 TUR", "Skoda", "Fabia",
            "Blanco", 30.0, 2, false ),
            new Deportivo("4070 DEP", "Ford", "Mustang", "Rojo",
            150.0, 2000),
            new Furgoneta("4080 FUR", "Fiat", "Ducato", "Azul",
            80.0, 1200, 8) };

}



