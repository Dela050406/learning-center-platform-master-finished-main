package com.agroflow.irrigation.platform.u201621873.irrigation.interfaces.rest.transform;

import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;

/**
 * Date and time format of the API contract.
 *
 * @author Student Full Name
 */
final class DateTimeFormats {

    /** Strict format: rejects dates such as February 30. */
    static final DateTimeFormatter DATE_TIME =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private DateTimeFormats() {
    }
}
