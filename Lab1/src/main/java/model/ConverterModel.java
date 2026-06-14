package model;

public class ConverterModel {

    public String convert(String value,
                          String from,
                          String to) {

        if (from.equals(to)) {
            return value;
        }

        if (from.equals("RGB") &&
                to.equals("HEX")) {

            return rgbToHex(value);
        }

        if (from.equals("HEX") &&
                to.equals("RGB")) {

            return hexToRgb(value);
        }

        return "Не поддерживается";
    }

    private String rgbToHex(String rgb) {

        String[] parts = rgb.split(",");

        int r = Integer.parseInt(parts[0].trim());
        int g = Integer.parseInt(parts[1].trim());
        int b = Integer.parseInt(parts[2].trim());

        return String.format("#%02X%02X%02X", r, g, b);
    }

    private String hexToRgb(String hex) {

        hex = hex.replace("#", "");

        int r = Integer.parseInt(hex.substring(0, 2), 16);
        int g = Integer.parseInt(hex.substring(2, 4), 16);
        int b = Integer.parseInt(hex.substring(4, 6), 16);

        return r + ", " + g + ", " + b;
    }
}