package br.edu.infnet.app;

public class ValidadorCodigo {
    public static void main(String[] args) {
        String codigoPedido = "abc1234";
        String codigoPedido1 = "@ab1234 ";
        String codigoPedido2 = " abs1234 ";

        String normalizada = normalizarCodigo(codigoPedido);
        System.out.println("Origanal: '" + codigoPedido + "'-> Normalizado: " + normalizada + "'| Válido:" + codigoValido(normalizada));

        String normalizada1 = normalizarCodigo(codigoPedido1);
        System.out.println("Original: " + codigoPedido1 + "-> Normalizado: " + normalizada1 + "'| Válido:" + codigoValido(normalizada1));

        String normalizada2 = normalizarCodigo(codigoPedido2);
        System.out.println("Original: " + codigoPedido2 + "-> Normalizado: " + normalizada2+ "'| Válido:" + codigoValido(normalizada2));

        System.out.println();
        System.out.println("==== Teste em Lote ====");
        String [] lote = {"abc1234", "  xyz9876  ", "@ab1234", "1234567"};
        boolean[] resultadosLote = codigoValido(lote);

        for (int i = 0; i < lote.length; i++) {
            System.out.println("Código: " + lote[i] + " -> Válido: " + resultadosLote[i]);
        }

        }



//
public static String normalizarCodigo(String codigo) {
    if (codigo == null) {

        return "";

    } else {

        return codigo.trim().toUpperCase();
    }
    

}

//
public static boolean codigoValido(String codigo) {
    if(codigo == null || codigo.length() !=7 ) {
        return false;
    }
    for(int i = 0; i < 3; i++) {
        char c = codigo.charAt(i);
        if (!Character.isLetter(c) || c < 'A' || c > 'Z'){
            return false;
        }
    }

    for (int i = 3; i < 7; i++) {
        char c = codigo.charAt(i);
        if (!Character.isDigit(c)) {
            return false;
            }
        } 

    return true;

    }

    public static boolean [] codigoValido(String[] codigos) {
        if(codigos == null) {
            return new boolean[0];
        }

        boolean[] resultados = new boolean[codigos.length];
        for(int i = 0; i < codigos.length; i++) {
            String normalizado = normalizarCodigo(codigos[i]);
            resultados[i] = codigoValido(normalizado);
        }

        return resultados;
    }

}

