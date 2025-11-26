package server;

import interfaces.AlarmInterface;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class AlarmImpl extends UnicastRemoteObject implements AlarmInterface {
    private PoliceStation police = new PoliceStation();
    public AlarmImpl() throws RemoteException {}
    public void receiveImage(String camId, byte[] image) throws RemoteException {
        System.out.println("Received image from CAM " + camId);
        boolean anomaly = detectAnomaly(image);
        if (anomaly) {
            triggerAlarm(camId);
        }
    }
    @Override
    public void triggerAlarm(String camId) throws RemoteException {
        System.out.println("Alarme déclanchée ! Camera " + camId);
        police.alert(camId);
    }
    private boolean detectAnomaly(byte[] image){
        return Math.random() < 0.7;
    }
}
