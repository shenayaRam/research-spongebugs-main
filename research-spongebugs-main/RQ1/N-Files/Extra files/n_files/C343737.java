package com.sorald;
public class C343737{
public boolean isLocalizacaoValida(String localizacao) {

    if (localizacao.length() != 3) {
        System.out.println("LocalizaÃ§Ã£o invÃ¡lida!");
        return false;
    }
    if (localizacao.length() == 3) {
        String numero1 = localizacao.substring(0,1);
        int intNumero1 = Integer.parseInt(numero1);
        String numero2 = localizacao.substring(1,2);
        int intNumero2 = Integer.parseInt(numero2);
        String numero3 = localizacao.substring(2);
        int intNumero3 = Integer.parseInt(numero3);

        if ((intNumero1 < 0 && intNumero1 > 1) || (intNumero2 < 0 && intNumero2 > 4) || (intNumero3 < 0 && intNumero3 > 3)) {
            System.out.println("LocalizaÃ§Ã£o invÃ¡lida!");
            return false;
        } else {
            System.out.println("LocalizaÃ§Ã£o vÃ¡lida!");
            return true;
        }
    }
    System.out.println("LocalizaÃ§Ã£o invÃ¡lida!");
    return false;
}

}
