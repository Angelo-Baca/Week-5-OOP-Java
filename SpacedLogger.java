public class SpacedLogger implements Logger{
    public void log(String message) {
        String spacedMessage = "";

        for (int i=0; i < message.length(); i++) {
            spacedMessage += message.charAt(i);
            spacedMessage += " ";
        }

        System.out.println(spacedMessage.trim());
    }
    public void error(String message) {
        String spacedMessage = "";
        
        for (int i=0; i < message.length(); i++) {
            spacedMessage += message.charAt(i);
            spacedMessage += " ";
        }
        
        System.out.println("ERROR: " + spacedMessage.trim());
    }

}
