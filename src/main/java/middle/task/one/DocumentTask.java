package middle.task.one;

public class DocumentTask extends AbstractTask {
    private final String content;

    public DocumentTask(String content) {
        this.content = content;
    }

    @Override
    public void showTask() {
        System.out.println("Документ: " + content);
    }
}
