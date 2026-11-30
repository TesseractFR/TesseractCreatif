package onl.tesseract.creative.util;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public final class DurationFormat {

    private DurationFormat() {
    }

    public static String formatTime(Duration duration) {
        long nbDays = duration.toDays();
        int years = (int) (nbDays / 365.25);
        int months = (int) (nbDays / 30.4375) % 12;
        int days = (int) Math.floor(nbDays % 30.4375);
        long hours = duration.toHours() % 24;
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;
        String shours = hours < 10 ? "0" + hours : Long.toString(hours);
        String sminutes = minutes < 10 ? "0" + minutes : Long.toString(minutes);
        String sseconds = seconds < 10 ? "0" + seconds : Long.toString(seconds);
        List<String> parts = new ArrayList<>();
        if (years > 0) parts.add(years + "a");
        if (months > 0 || years > 0) parts.add(months + "mo");
        if (days > 0 || months > 0 || years > 0) parts.add(days + "j");
        if (hours > 0 || days > 0 || months > 0 || years > 0) parts.add(shours + "h");
        if (minutes > 0 || hours > 0 || days > 0 || months > 0 || years > 0) parts.add(sminutes + "m");
        parts.add(sseconds + "s");
        return String.join(" ", parts);
    }
}
