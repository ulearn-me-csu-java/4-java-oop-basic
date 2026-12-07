package com.example.task02;

public class TimeSpan {
    private long hours = 0;
    private long minutes = 0;
    private long seconds = 0;

    public TimeSpan(long hours, long minutes, long seconds) {
        setNormalizedTime(hours, minutes, seconds);
    }

    public long getHours() { return hours; }
    public long getMinutes() { return minutes; }
    public long getSeconds() { return seconds; }

    public void setHours(long hours) {
        setNormalizedTime(hours, this.minutes, this.seconds);
    }

    public void setMinutes(long minutes) {
        setNormalizedTime(this.hours, minutes, this.seconds);
    }

    public void setSeconds(long seconds) {
        setNormalizedTime(this.hours, this.minutes, seconds);
    }

    public void add(TimeSpan time) {
        if (time == null) throw new IllegalArgumentException();

        setNormalizedTime(0, 0, toTotalSeconds() + time.toTotalSeconds());
    }

    public void subtract(TimeSpan time) {
        if (time == null) throw new IllegalArgumentException();

        long current = toTotalSeconds();
        long other   = time.toTotalSeconds();
        if (other > current)
            throw new IllegalArgumentException("Время не может быть отрицательным!");

        setNormalizedTime(0, 0, current - other);
    }

    private void setNormalizedTime(long hours, long minutes, long seconds) {
        if (hours < 0 || minutes < 0 || seconds < 0)
            throw new IllegalArgumentException("Время не может быть отрицательным!");

        long totalSeconds = hours * 3600 + minutes * 60 + seconds;

        this.hours = totalSeconds / 3600;
        this.minutes = (totalSeconds % 3600) / 60;
        this.seconds = totalSeconds % 60;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d:%02d", hours, minutes, seconds);
    }

    private long toTotalSeconds() {
        return hours * 3600 + minutes * 60 + seconds;
    }
}