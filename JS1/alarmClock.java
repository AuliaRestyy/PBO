public class alarmClock extends watch{
    private String alarmTime;
    private boolean isSnoozeEnabled;

    public void setAlarm(String time) {
        this.alarmTime = time;
        System.out.println("Alarm set for: " + alarmTime);
    }

    public void snooze() {
        if (isSnoozeEnabled) {
            System.out.println("Snooze activated! Extra 5 minutes...");
        } else {
            System.out.println("Snooze feature not available.");
        }
    }

    public void setSnoozeEnabled(boolean enabled) {
        this.isSnoozeEnabled = enabled;
    }

    public void showInfo() {
        super.showInfo();
        System.out.println("Alarm Time: " + alarmTime);
        System.out.println("Snooze Enabled: " + isSnoozeEnabled);
    }
}
