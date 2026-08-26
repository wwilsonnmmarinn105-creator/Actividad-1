class Main {

    public static void main(String[] args) {

        // Crear objeto Calculadora
        Calculadora calculadora =
            new Calculadora();

        // Números
        double numero1 = 20;
        double numero2 = 30;

        System.out.println(
            "=================================="
        );

        System.out.println(
            "          CALCULADORA"
        );

        System.out.println(
            "=================================="
        );

        // SUMA
        double resultado =
            calculadora.sumar(
                numero1,
                numero2
            );

        calculadora.mostrarResultado(
            "Suma",
            resultado
        );

        // RESTA
        resultado =
            calculadora.restar(
                numero1,
                numero2
            );

        calculadora.mostrarResultado(
            "Resta",
            resultado
        );

        // MULTIPLICACIÓN
        resultado =
            calculadora.multiplicar(
                numero1,
                numero2
            );

        calculadora.mostrarResultado(
            "Multiplicacion",
            resultado
        );

        // DIVISIÓN
        resultado =
            calculadora.dividir(
                numero1,
                numero2
            );

        calculadora.mostrarResultado(
            "Division",
            resultado
        );
    }
}