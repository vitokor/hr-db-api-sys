package es.soaint.sys.notification.log;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

import java.util.Collections;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustomFilter extends Filter<ILoggingEvent> {

    private String levels;

    public String getLevels() {
        return levels;
    }

    public void setLevels(String levels) {
        this.levels = levels;

        this.set = Stream.of(Optional.ofNullable(levels).map(l -> l.split("\\|")).orElse(new String[0]))
                .map(Level::valueOf).collect(Collectors.toSet());

    }

    private Set<Level> set = Collections.emptySet();

    @Override
    public FilterReply decide(ILoggingEvent arg0) {
        return set.contains(arg0.getLevel())
                ? FilterReply.ACCEPT
                : FilterReply.DENY;
    }

}
