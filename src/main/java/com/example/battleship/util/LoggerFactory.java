package com.example.battleship.util;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.logging.*;

public final class LoggerFactory {

    // Для консольного UI — WARNING, чтобы не мешать вводу
    private static final Level DEFAULT_LEVEL = Level.WARNING;
    private static boolean configured = false;

    private LoggerFactory() {
    }

    public static Logger getLogger(Class<?> cls) {
        configureRootLogger();
        return Logger.getLogger(cls.getName());
    }

    private static synchronized void configureRootLogger() {
        if (configured) return;

        Logger root = Logger.getLogger("");

        // Убираем стандартные хендлеры, чтобы не было дублей
        for (Handler h : root.getHandlers()) {
            root.removeHandler(h);
        }

        ConsoleHandler handler = new ConsoleHandler();
        handler.setLevel(Level.ALL); // Хендлер принимает всё, фильтрует root logger

        handler.setFormatter(new SimpleFormatter() {
            private static final String FORMAT = "[%1$tT] [%2$-7s] [%3$s] %4$s%n";

            @Override
            public synchronized String format(LogRecord r) {
                StringBuilder sb = new StringBuilder();

                sb.append(String.format(
                        FORMAT,
                        r.getMillis(),
                        r.getLevel().getName(),
                        r.getLoggerName(),
                        r.getMessage()
                ));

                // Добавляем stack trace, если есть исключение
                if (r.getThrown() != null) {
                    try {
                        StringWriter sw = new StringWriter();
                        PrintWriter pw = new PrintWriter(sw);
                        r.getThrown().printStackTrace(pw);
                        pw.close();
                        sb.append(sw);
                    } catch (Exception ignored) {
                    }
                }

                return sb.toString();
            }
        });

        root.addHandler(handler);
        root.setLevel(DEFAULT_LEVEL);

        configured = true;
    }
}
