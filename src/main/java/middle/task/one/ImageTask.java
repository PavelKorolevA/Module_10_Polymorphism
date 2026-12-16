package middle.task.one;

public class ImageTask extends AbstractTask {
    private final String content;

    public ImageTask(String content) {
        this.content = content;
    }

    @Override
    public void showTask() {
        System.out.println("Изображение: " + content);
    }
}
