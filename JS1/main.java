public class main {
    public static void main(String[] args) {
        // smartWatch
        smartWatch sw = new smartWatch();
        sw.setBrand("Apple");
        sw.setColor("Black");
        sw.setScreenType("AMOLED");
        sw.setBluetoothEnabled(true);
        sw.trackSteps(3560);
        sw.measureHeartRate(78);
        sw.showInfo();

        System.out.println("------------------------------------------------");

        // alarmClock
        alarmClock ac = new alarmClock();
        ac.setBrand("Casio");
        ac.setColor("White");
        ac.setAlarm("06:30 AM");
        ac.setSnoozeEnabled(true);
        ac.snooze();
        ac.showInfo();

        System.out.println("------------------------------------------------");

        // camera
        camera cam = new camera(48, "Wide-Angle");
        cam.capturePhoto();
        cam.recordVideo();
        cam.showInfo();

        System.out.println("------------------------------------------------");

        // headphone
        headphone hp = new headphone("Sony", true);
        hp.playMusic();
        hp.stopMusic();
        hp.showInfo();
    }
}
