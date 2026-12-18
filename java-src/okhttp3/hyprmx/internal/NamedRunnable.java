package okhttp3.hyprmx.internal;

/* JADX INFO: loaded from: classes3.dex */
public abstract class NamedRunnable implements Runnable {
    protected final String b;

    public abstract void execute();

    public NamedRunnable(String format, Object... args) {
        this.b = Util.format(format, args);
    }

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.b);
        try {
            execute();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
