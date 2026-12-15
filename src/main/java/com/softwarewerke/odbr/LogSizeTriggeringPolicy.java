package com.softwarewerke.odbr;

import ch.qos.logback.core.rolling.SizeBasedTriggeringPolicy;
import ch.qos.logback.core.util.FileSize;

import java.io.File;

/**
 * Size-based rollover trigger that checks the active file's size on every event.
 * <p>
 * The stock {@link SizeBasedTriggeringPolicy} throttles its size check, so a burst of
 * log events can push the file well past the limit. This policy keeps the limit exact.
 * Configure it in logback-spring.xml with {@code <maxFileSize>}, as for the stock policy.
 */
public class LogSizeTriggeringPolicy<E> extends SizeBasedTriggeringPolicy<E> {

    private long maxBytes = 10L * 1024 * 1024;

    @Override
    public void setMaxFileSize(FileSize maxFileSize) {
        super.setMaxFileSize(maxFileSize);
        this.maxBytes = maxFileSize.getSize();
    }

    @Override
    public boolean isTriggeringEvent(File activeFile, E event) {
        return activeFile.length() >= maxBytes;
    }
}
