public class NotificationApp {
    private MessageService messageService;

        public NotificationApp(MessageService messageService) {
        this.messageService = messageService;
    }

    public void notify(String message) {
         messageService.send(message);
    }
}