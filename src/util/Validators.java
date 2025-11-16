package util;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;
/** Validators - utilidades para validar email, fecha y DNI. */
public class Validators {
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    public static boolean isValidEmail(String email) { if (email==null) return false; return EMAIL.matcher(email).matches(); }
    public static boolean isValidDate(String date) { if (date==null) return false; try { LocalDate.parse(date); return true; } catch (DateTimeParseException ex) { return false; } }
    public static boolean isValidDNI(String dni) { if (dni==null) return false; return dni.matches("\\d{6,10}"); }
}
