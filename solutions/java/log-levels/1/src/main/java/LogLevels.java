public class LogLevels {
    
    public static String message(String logLine) {
        String [] partes = logLine.split(":");
        return partes[1].trim();
    }

    public static String logLevel(String logLine) {
        String [] partes = logLine.split(":");
        String logLineCopy = partes[0].replace("[","");
        logLineCopy = logLineCopy.replace("]","");
        return logLineCopy.toLowerCase();
    }

    public static String reformat(String logLine) {
        return message(logLine) + " ("+logLevel(logLine)+")";
    }
}
