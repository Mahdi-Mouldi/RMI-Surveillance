package interfaces;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CameraInterface extends Remote {
    void sendMessage(byte[] data) throws RemoteException;

}
