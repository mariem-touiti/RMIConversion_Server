package rmiClient;

import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            IConversion stub = (IConversion) registry.lookup("conversionService");

            double resultat = stub.convertirMontant(500);

            System.out.println("Montant en DT : " + resultat);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
