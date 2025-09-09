public class Televisor {

    private int canal;
    private int volume;
    private int canalMin = 1;
    private int canalMax = 100;
    private int volumeMin = 0;
    private int volumeMax = 50;

    public Televisor(int canalInicial, int volumeInicial) {
        if (canalInicial >= canalMin && canalInicial <= canalMax) this.canal = canalInicial;
        else this.canal = canalMin;

        if (volumeInicial >= volumeMin && volumeInicial <= volumeMax) this.volume = volumeInicial;
        else this.volume = volumeMin;
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal >= canalMin && novoCanal <= canalMax) canal = novoCanal;
        else System.out.println("Canal inválido!");
    }

    public void aumentarVolume() {
        if (volume < volumeMax) volume++;
        else System.out.println("Volume no máximo!");
    }

    public void diminuirVolume() {
        if (volume > volumeMin) volume--;
        else System.out.println("Volume no mínimo!");
    }

    public void mostrarStatus() {
        System.out.println("\nCanal: " + canal);
        System.out.println("Volume: " + volume);
    }
}
