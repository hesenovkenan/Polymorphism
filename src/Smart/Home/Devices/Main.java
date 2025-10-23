package Smart.Home.Devices;


public class Main {
    public static void main(String[] args) {
//     SmartDevice mySmartDevice = new SmartDevice();
//     SmartDevice myDoorLock = new SmartDoorLock();
//     SmartDevice mySmartLight = new SmartLight();
//     SmartDevice mySmartSpeaker = new SmartSpeaker();
//     mySmartDevice.activate();
//     myDoorLock.activate();

        //1 ci kodu optimallashdirma
       // SmartDevice device = new SmartLight();
       // device.activate();
       // SmartDevice device2 = new SmartDoorLock();
       // device2.activate();
       // SmartDevice device3 = new SmartSpeaker();
      //  device3.activate();


        //2 ci merhele
        SmartDevice[] cihazlar = {new SmartLight(), new SmartDoorLock(), new SmartSpeaker()};

        //indi ise foreach in ichinde yuxaridakilari cagiraq
        for (SmartDevice device : cihazlar) {
            device.activate();
        }
        }




        }

