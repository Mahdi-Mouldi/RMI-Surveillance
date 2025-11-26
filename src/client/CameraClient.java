package client;

import interfaces.AlarmInterface;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CameraClient {

    public static void main(String[] args) throws Exception {

        Registry r = LocateRegistry.getRegistry("localhost", 1099);

        AlarmInterface alarm = (AlarmInterface) r.lookup("ALARM");

        String cameraId = "CAM-1";

        while (true) {
            byte[] fakeImage = new byte[10]; // simulation

            alarm.receiveImage(cameraId, fakeImage);

            System.out.println("Image envoyée...");

            Thread.sleep(10000); // 10 sec
        }
    }
}
