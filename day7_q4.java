import java.util.Scanner;

class InvalidHourException extends Exception {
    public InvalidHourException(String message) {
        super(message);
    }
}

class InvalidMinuteException extends Exception {
    public InvalidMinuteException(String message) {
        super(message);
    }
}

class InvalidSecondException extends Exception {
    public InvalidSecondException(String message) {
        super(message);
    }
}

class Time {
    int hours, minutes, seconds;

    void setTime(int h, int m, int s)
            throws InvalidHourException, InvalidMinuteException, InvalidSecondException {

        if (h < 0 || h > 24) {
            throw new InvalidHourException("hour is not greater than 24");
        }
        if (m < 0 || m > 60) {
            throw new InvalidMinuteException("hour is not greater than 60");
        }
        if (s < 0 || s > 60) {
            throw new InvalidSecondException("hour is not greater than 60");
        }

        hours = h;
        minutes = m;
        seconds = s;

        System.out.println("Correct Time-> " + hours + ":" + minutes + ":" + seconds);
    }
}

public class day7_q4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Time t = new Time();

        int h = sc.nextInt();
        int m = sc.nextInt();
        int s = sc.nextInt();

        try {
            t.setTime(h, m, s);
        } catch (InvalidHourException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (InvalidMinuteException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        } catch (InvalidSecondException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}