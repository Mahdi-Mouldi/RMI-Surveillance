package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AlarmInterface extends Remote {
    void receiveImage(String camId, byte[] image) throws RemoteException;
    void triggerAlarm(String camId) throws RemoteException; //Déclanche l'alarme

}
