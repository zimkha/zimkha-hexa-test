import org.exo.sn.model.Produit;

import java.util.UUID;
import java.util.function.Supplier;

public class Exo1Function {


    private static Produit getProductOrDefault(Produit p, Supplier<Produit> defaultProductSupplier){
        return (p != null) ? p: defaultProductSupplier.get();
    }
    private static void logMessage(String level, Supplier<String> message){
        if("DEBUG".equals(level)) {
            System.out.printf("le log debug: "+ message.get());
        }
    }

    private static void displayWelcomeMessage(boolean isLoggedIn, Supplier<String> welcomeMessageSupplier){
        if(isLoggedIn) {
            System.out.println("BIENVENUE SUR VOTRE PAGE Mr/Mme : " + welcomeMessageSupplier.get());
        } else System.out.println("Bienvenue, invité !");
    }

    private static String generateOrderId() {
        return "Order-"+  UUID.randomUUID();
    }
    private static String fetchUserNameFromExternalService() {
        System.out.println("INFO: Tentative de récupération du nom d'utilisateur depuis un service externe...");
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Interruption inattendue: " + e.getMessage());
        }
        return "Mame Mariama";
    }

    public static void main(String[] args) {
//        String username = "Mame Mariama";
//        displayWelcomeMessage(false, () ->username);
//        System.out.println("--- Test cas 1 : Utilisateur NON connecté ---");
//
//        displayWelcomeMessage(false, Exo1Function::fetchUserNameFromExternalService);
//        System.out.println("Fin du test 1.\n"); // Séparateur pour la lisibilité
//
//        System.out.println("--- Test cas 2 : Utilisateur connecté ---");
//
//        displayWelcomeMessage(true, Exo1Function::fetchUserNameFromExternalService);
//        System.out.println("Fin du test 2.");
//        Supplier<String> orderIdGenerator = Exo1Function::generateOrderId;
//        //System.out.printf(orderIdGenerator.get());
//
//        var produit = new Produit("name",200.0, "cat");
//
//        var p1= getProductOrDefault(null, () -> new Produit("Samsung GS5", 1000.0, "Telephone"));
//
//        var p2 = getProductOrDefault(produit, () ->new Produit("Samsung GS5", 1000.0, "Telephone"));
//
//        System.out.println("--- Test cas 3 : PRODUIT ---");
//
//        System.out.println("Produit1 "+ p1.toString());
//        System.out.println("Produit2 "+ p2.toString());

    }


}
