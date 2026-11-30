package frontend.utils;

import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import java.awt.Component;
import java.sql.SQLException;
import java.util.concurrent.ExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Runs a database call on a background thread (SwingWorker) so the Swing window never freezes,
 * then hands the result back on the Swing event thread.
 *
 * If the call fails, the real error is written to the log and the user sees a short, friendly
 * message (never raw SQL error text or a stack trace).
 */
public final class DbTask {

    private static final Logger LOG = Logger.getLogger(DbTask.class.getName());

    /** A database call that may throw SQLException. */
    @FunctionalInterface
    public interface Query<T> {
        T run() throws SQLException;
    }

    /** Receives the result on the Swing event thread. */
    @FunctionalInterface
    public interface OnSuccess<T> {
        void accept(T result);
    }

    private DbTask() {
    }

    public static <T> void run(Component parent, String errorMessage, Query<T> query, OnSuccess<T> onSuccess) {
        run(parent, errorMessage, query, onSuccess, null);
    }

    /**
     * @param onFinish optional; runs on the Swing event thread after success or failure
     *                 (for example to re-enable a button). May be null.
     */
    public static <T> void run(Component parent, String errorMessage, Query<T> query,
                               OnSuccess<T> onSuccess, Runnable onFinish) {
        new SwingWorker<T, Void>() {
            @Override
            protected T doInBackground() throws SQLException {
                return query.run();
            }

            @Override
            protected void done() {
                try {
                    T result = get();
                    onSuccess.accept(result);
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException ex) {
                    Throwable cause = ex.getCause() != null ? ex.getCause() : ex;
                    LOG.log(Level.SEVERE, errorMessage, cause);
                    JOptionPane.showMessageDialog(parent,
                        errorMessage + "\nPlease check that MySQL is running and db.properties is correct, then try again.",
                        "Database Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    if (onFinish != null) {
                        onFinish.run();
                    }
                }
            }
        }.execute();
    }
}
