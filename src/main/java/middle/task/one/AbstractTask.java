package middle.task.one;

public abstract class AbstractTask implements Task {
    private boolean finished;

    @Override
    public abstract void showTask();

    @Override
    public final void executed() {
        finished = true;
    }

    @Override
    public final boolean isFinished() {
        return finished;
    }
}
