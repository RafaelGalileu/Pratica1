import java.text.Normalizer;

public enum Casa {

    GRIFINORIA("Grifinória"),
    SONSERINA("Sonserina"),
    CORVINAL("Corvinal"),
    LUFA_LUFA("Lufa-Lufa");

    private String nome;

    Casa(String nome) {

        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public static Casa buscar(String texto) {

        String procurado = simplificar(texto);

        for (Casa casa : Casa.values()) {

            if (simplificar(casa.getNome()).equals(procurado)) {

                return casa;
            }
        }

        return null;
    }

    private static String simplificar(String texto) {

        String semAcento = Normalizer.normalize(texto, Normalizer.Form.NFD).replaceAll("\\p{M}", "");

        return semAcento.toUpperCase().replaceAll("[^A-Z]", "");
    }
}
