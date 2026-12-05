package io.github.zentrixfun.zfun.internal.xzavier.storage.util;

public class NumUtils {
    public static double parseDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
