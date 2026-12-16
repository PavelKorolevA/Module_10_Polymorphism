package middle.task.one;

public class TextTask extends AbstractTask {
    private final String content;

    public TextTask(String content) {
        this.content = content;
    }

    @Override
    public void showTask() {
        System.out.println("Текст: " + content);
    }
}
