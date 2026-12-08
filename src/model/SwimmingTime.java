package model;

public class SwimmingTime
{
    public static int parse(String time) {
        if (time == null || !time.matches("[0-9]+:[0-5][0-9][0-9]{2}")) {
            throw new IllegalArgumentException(
                    "Ugyldigt tidsformat. Brug m:ss.hh");
        }

        String[] parts = time.split("[:.]");

        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int hundredths = Integer.parseInt(parts[2]);

        long total = minutes * 6000L
                + seconds * 100L + hundredths;

        if (total <= 0 || total > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("Ugyldig svømmetid.");
        }

        return (int) total;
    }

    public static String format(int time) {
        int minutes = time / 6000;
        int seconds = (time % 6000) / 100;
        int hundredths = time % 100;

        return String.format("%d:%02d.%02d",
                minutes, seconds, hundredths);
    }
}
