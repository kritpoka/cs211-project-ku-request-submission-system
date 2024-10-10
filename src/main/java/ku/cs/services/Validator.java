package ku.cs.services;

import java.util.regex.Pattern;

public class Validator {
    public boolean isThai(String str) {
      return Pattern.matches("[ก-๙]+", str);
    }

    public boolean isAlphaNumber(String str) {
        return Pattern.matches("[a-zA-Z0-9]+", str);
    }

    public boolean isNumber(String str) {
        return Pattern.matches("[0-9]+", str);
    }

    public boolean isEmail(String str) {
        return Pattern.matches("[\\w-\\.]+@([\\w-]+\\.)+[\\w-]+", str);
    }

    public boolean min(String str, int min) {
        return str.length() >= min;
    }

    public boolean length(String str, int length) {
        return str.length() == length;
    }

    public boolean isStudentID(String str) {
        return length(str, 10) && isNumber(str);
    }
}
