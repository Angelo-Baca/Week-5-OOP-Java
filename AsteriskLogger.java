public class AsteriskLogger implements Logger{

    @Override
    public void log(String message) {
        //if simply logging message
        System.out.println("***" + message + "***");
    }

    @Override
    public void error(String message) {
        int charLength = 0;
        // "***Error: (text)***" is a minimum of 14 characters
        //so we need message.length + 14
        charLength = message.length() + 13;
        String boundaries = "";
        for (int i = 0; i < charLength; i++) {
            boundaries += "*";
        }
        System.out.println(boundaries);
        System.out.println("***Error: " + message + "***");
        System.out.println(boundaries);
    }
}
