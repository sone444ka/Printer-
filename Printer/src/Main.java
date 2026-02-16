public class Main {

    public static void main(String[] args) {

        MessagePrinter printer = new MessagePrinter();


        MessagePrinter.Message m1 =
                new MessagePrinter.Message("Hello!", "John");
        printer.print(m1);


        MessagePrinter.Message m2 =
                new MessagePrinter.Message("Hi there!", null);
        printer.print(m2);


        MessagePrinter.Message m3 =
                new MessagePrinter.Message(null, null);
        printer.print(m3);
    }
}



class MessagePrinter implements Printer {


    public static class Message {

        private String text;
        private String sender;


        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }


        public String getText() {
            return text;
        }

        public String getSender() {
            return sender;
        }


        public void setText(String text) {
            this.text = text;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }
    }


    @Override
    public void print(Message message) {


        if (message.getText() == null && message.getSender() == null) {


            Printer emptyMessageHandler = new Printer() {
                @Override
                public void print(Message m) {
                    System.out.println(
                            "Processing empty message from anonymous user..."
                    );
                }
            };

            emptyMessageHandler.print(message);
            return;
        }

        
        if (message.getSender() == null || message.getSender().isEmpty()) {
            System.out.println(
                    "Anonymous user sent a message: " + message.getText()
            );
        } else {
            System.out.println(
                    "User " + message.getSender()
                            + " sent a message: " + message.getText()
            );
        }
    }
}
