package com.pipeline.util

/**
 * Shell — helpers for building `sh` step command lines safely.
 *
 * Values that come from pipeline configuration (URLs, build args, ...) must be
 * quoted before being interpolated into a shell command, otherwise characters
 * such as `'`, `;`, `$(...)` or spaces change the meaning of the command.
 */
class Shell implements Serializable {

    /**
     * Wrap a value in single quotes for POSIX sh, escaping embedded quotes.
     * quote("it's") -> 'it'"'"'s'
     */
    static String quote(Object value) {
        String s = value == null ? '' : value.toString()
        return "'" + s.replace("'", "'\"'\"'") + "'"
    }
}
