public class smartWatch extends watch {
    private String screenType;
    private boolean isBluetoothEnabled;
    private int stepsTaken;
    private int heartRate;

    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }

    public void setBluetoothEnabled(boolean enabled) {
        this.isBluetoothEnabled = enabled;
    }

    public void trackSteps(int steps) {
        this.stepsTaken = steps;
    }

    public void measureHeartRate(int rate) {
        this.heartRate = rate;
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("Screen Type: " + screenType);
        System.out.println("Bluetooth Enabled: " + isBluetoothEnabled);
        System.out.println("Steps Taken: " + stepsTaken);
        System.out.println("Current Heart Rate: " + heartRate + " bpm");
    }
}
