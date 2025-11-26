package server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerMain {
    public static void main(String[] args) throws Exception {

        AlarmImpl alarm = new AlarmImpl();

        Registry r = LocateRegistry.createRegistry(1099);

        r.rebind("ALARM", alarm);

        System.out.println("Serveur RMI (alarme) en marche...");
    }
}

