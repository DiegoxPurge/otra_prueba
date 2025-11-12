import java.util.Scanner;

static Scanner sc;

public static void main(String[] args) {
    int opcion;
    utils.sc = new Scanner(System.in);

    do {
        menu();
        opcion = utils.validaInt();
        switch (opcion){
            case 1: //EJ 1
                ej1();
                break;
            case 2: // EJ 2
                ej2();
                break;
            case 3: // EJ 3
                ej3();
                break;
            case 4: // EJ 4
                ej4();
                break;
            case 5: //EJ 5
                ej5();
                break;
            case 6:
                ej6();
                break;
            case 7:
                ej7();
                break;
            case 8:
                ej8();
                break;
            case 9:
                ej9();
                break;
            default: // en otro caso
                System.out.println("ERROR! opcion incorrecta");
        }
    }while (opcion!=9);
}

public static void menu(){
    System.out.println("Que quieres hacer?");
    System.out.println("1. Ejercicio 1");
    System.out.println("2. Ejercicio 2");
    System.out.println("3. Ejercicio 3");
    System.out.println("4. Ejercicio 4");
    System.out.println("5. Ejercicio 5");
    System.out.println("6. Ejercicio 6");
    System.out.println("7. Ejercicio 7");
    System.out.println("8. Ejercicio 8");
    System.out.println("9. Ejercicio 9");


    System.out.print("Introduce opcion valida");


}

public static void ej1(){
/*Realiza un programa que nos pida número enteros hasta que se introduzca el 0,
diciéndonos, para cada número introducido si es primo o no. Hay que recordar
que un número es primo si es divisible por si mismo y por 1. El 1 no es primo por
convenio. Se debe crear una función que pasándole un número entero devuelva
si es primo o no.
*/
    int n;

    do {
        System.out.println("Introduce un numero");
        n = utils.validaInt();
        if (primo(n) == true){
            System.out.println(n+" Es un numero primo");
        }
        else {
            System.out.println(n+" No es numero primo");
        }
    }while (n != 0);
}

public static boolean primo(int a){
    if (a <= 1){ //Numeros menores o iguales a 1 no son primos
        return false;
    }
    if ( a == 2){ //El numero 2 es el unico par primo
        return true;
    }
    if (a % 2 == 0){//Si el numero se divide entre 2 da 0 entonces no es primo
        return false;
    }

    for (int i = 3; i <= Math.sqrt(a); i+= 2) {
        if (a % i == 0){
            return false;
        }
    }
    return true;
}

public static void ej2(){
/*El NIF (o letra asociada a un DNI) se obtiene de la siguiente manera: Se divide el
número de DNI entre 23 y el resto es codificado por una letra según la siguiente
equivalencia:
0: "T", 1: "R", 2: "W", 3: "A", 4: "G", 5: "M", 6: "Y", 7: "F", 8: "P", 9: "D",10:"X", 11: "B", 12: "N",
13: "J", 14: "Z", 15: "S", 16: "Q", 17: "V", 18: "H", 19: "L", 20: "C", 21: "K", 22: "E".
Escribe un programa que pida el DNI y muestre por pantalla la letra asociada.
Para ello se deberá crear una función a la que se le pase el número y devuelva la
letra.
 Ejemplo: para el DNI 56321122 el NIF es ‘X’*/


    System.out.println("introduce numero del DNI");
    int dni = utils.validaInt();

    System.out.print("Para el DNI "+dni+" el NIF es : ");letra(dni);
}

public static void letra(int a){
    int resto = 23;
    int resto1 = a % resto;

    if (resto1==0){
        System.out.println("T");
    }
    if (resto1==1){
        System.out.println("R");
    }
    if (resto1==2){
        System.out.println("W");
    }
    if (resto1==3){
        System.out.println("A");
    }
    if (resto1==4){
        System.out.println("G");
    }
    if (resto1==5){
        System.out.println("M");
    }
    if (resto1==6){
        System.out.println("Y");
    }
    if (resto1==7){
        System.out.println("F");
    }if (resto1==8){
        System.out.println("P");
    }if (resto1==9){
        System.out.println("D");
    }
    if (resto1==10){
        System.out.println("X");
    }
    if (resto1==11){
        System.out.println("B");
    }
    if (resto1==12){
        System.out.println("N");
    }
    if (resto1==13){
        System.out.println("J");
    }
    if (resto1==14){
        System.out.println("Z");
    }
    if (resto1==15){
        System.out.println("S");
    }
    if (resto1==16){
        System.out.println("Q");
    }
    if (resto1==17){
        System.out.println("V");
    }
    if (resto1==18){
        System.out.println("H");
    }
    if (resto1==19){
        System.out.println("L");
    }
    if (resto1==20){
        System.out.println("C");
    }
    if (resto1==21){
        System.out.println("K");
    }
    if (resto1==22){
        System.out.println("E");
    }


}

public static void ej3(){
/* Realiza un programa que permita comprobar si una terna de valores enteros (3
valores) se ajusta a la ecuación de Pitágoras: x ² + y ² = z ². El programa solicita al
usuario los valores x, y, z. Se deberá crear una función a la que se le pase x, y, z y
devuelva si son iguales o no.
Por ejemplo: 3 ² + 4 ² = 5 ².*/

    System.out.println("Introduzca valor x");
    int x = utils.validaInt();
    System.out.println("Introduzca valor y");
    int y = utils.validaInt();
    System.out.println("Introduzca valor z");
    int z = utils.validaInt();

    if (pitagoras(x,y,z)){
        System.out.println("Son iguales");
    }else {
        System.out.println("No es igual");
    }

}

public static boolean pitagoras(int a, int b, int c){
    int a1= a*a;
    int b1= b*b;
    int c1= c*c;

    if ((a1+b1)==c1){
        return true;
    }else {
        return false;
    }


}

public static void ej4(){
/*. Escribe un programa que imprima las tablas de multiplicar del 1 al 10.
Implementa una función que reciba un número entero como parámetro e
imprima su tabla de multiplicar*/
    int n1;

    System.out.println("Introduceun valor");
    n1 = utils.validaInt();

    tabla(n1);
}

public static void tabla(int a){

    for (int i = 1; i <= 10; i++) {
        int mult = i * a;
        System.out.println(mult);
    }


}


public static void ej5(){

    System.out.print("INTRODUCE UNA OPCION :");
    System.out.println();
    int opcion;

    do {
        menu1();
        opcion = utils.validaInt();
        switch (opcion) {
            case 1:
                circunferencia(opcion);
                break;
            case 2:
                area(opcion);
                break;
        }

    }while (opcion != 2) ;

    System.out.println("Introduce el radio");
    double r = utils.validaDouble();
}


public static void menu1(){
    System.out.println("1. Circunferencia");
    System.out.println("2. Area");
}

public static double pideRadio(double r
){

    return r;
}

public static double circunferencia(double r){

    return r;
}

public static double area(double r){

    return r;
}









public static void ej6(){
    System.out.println("introduce un numero");
    int n1 = utils.validaInt();
    int suma = 0;
    for (int i = 0; i < n1; i++) {
        suma += i;

        System.out.println(suma);
    }
}

public static void ej7(){

}

public static void ej8(){

}

public static void ej9(){

}
