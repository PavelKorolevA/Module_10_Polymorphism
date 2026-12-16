package middle.task.one;

public class TaskList {
    private final Task[] tasks;

    public TaskList(Task[] tasks) {
        this.tasks = tasks.clone();
    }

    public void showFinishedTasks() {
        System.out.println("Завершённые дела:");
        showTasks(true);
    }

    public void showUnfinishedTasks() {
        System.out.println("Незавершённые дела:");
        showTasks(false);
    }

    private void showTasks(boolean finished) {
        for (Task task : tasks) {
            if (task.isFinished() == finished) {
                task.showTask();
            }
        }
    }
}
