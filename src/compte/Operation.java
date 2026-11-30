package compte;

public class Operation extends Thread {
	private final Compte compte;

    public Operation(String nom, Compte c) {
        super(nom);
        compte = c;
    }

    public void run() {
        while (true) {
            int i = (int) (Math.random() * 10000);
            compte.ajouter(i);
            compte.retirer(i);
            int s = compte.getSolde();
            if (s != 0) {
                System.out.println(getName() + ": **solde=" + s);
                System.out.println(getName() + ": solde incohérent = " + s);

            }
        }
    }

    public static void main(String[] args) {
        Compte c = new Compte();
        for (int i = 0; i < 20; i++) {
            new Operation("" + (char) ('A' + i), c).start();
        }
    }
}
