package middle.task.one;

public class Main {
    public static void main(String[] args) {
        Task text = new TextTask("Составить план");
        Task image = new ImageTask("scheme.png");
        Task document = new DocumentTask("report.pdf");
        TaskList list = new TaskList(new Task[]{text, image, document});
        text.executed();
        document.executed();
        list.showFinishedTasks();
        list.showUnfinishedTasks();
    }
}
