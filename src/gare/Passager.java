package tp.threads.gare;

public class Passager implements Runnable {

    private final String nom;
    private final Gare gare;

    public Passager(String nom, Gare gare) {
        this.nom = nom;
        this.gare = gare;
    }

    @Override
    public void run() {
        try {
            // Appeler la méthode attendreTrain
            gare.attendreTrain(nom);

        } catch (InterruptedException e) {
            // Rétablir le flag d'interruption
            Thread.currentThread().interrupt();
        }
    }
}