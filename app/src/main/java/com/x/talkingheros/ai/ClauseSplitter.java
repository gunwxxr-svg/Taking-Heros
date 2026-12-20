package com.x.talkingheros.ai;

/**
 * Splits streamed LLM text deltas into speakable clauses as early as possible
 * while stripping markdown, emojis, and non-spoken stage symbols.
 */
public final class ClauseSplitter {

    public interface Callback {
        void onClause(String clause);
    }

    private static final int MIN_TERMINAL_CHARS = 3;
    private static final int FIRST_CLAUSE_SOFT_LIMIT = 24;
    private static final int NEXT_CLAUSE_SOFT_LIMIT = 58;
    private static final int HARD_CLAUSE_LIMIT = 110;

    private final Callback callback;
    private final StringBuilder buffer = new StringBuilder(160);
    private boolean emittedAny = false;
    private int parenDepth = 0;

    public ClauseSplitter(Callback callback) {
        this.callback = callback;
    }

    public void append(String delta) {
        if (delta == null || delta.isEmpty()) return;
        for (int i = 0; i < delta.length(); ) {
            int cp = delta.codePointAt(i);
            i += Character.charCount(cp);

            // Drop parenthetical stage directions like (chuckles)
            if (cp == '(' || cp == '[') {
                parenDepth++;
                continue;
            }
            if (cp == ')' || cp == ']') {
                if (parenDepth > 0) parenDepth--;
                continue;
            }
            if (parenDepth > 0) continue;

            if (isDroppedSymbol(cp)) continue;

            if (cp == '\r' || cp == '\n') {
                if (buffer.length() > 0 && buffer.charAt(buffer.length() - 1) != ' ') {
                    buffer.append(' ');
                }
                tryEmit(true);
                continue;
            }

            if (cp == ' ' || cp == '\t') {
                if (buffer.length() > 0 && buffer.charAt(buffer.length() - 1) != ' ') {
                    buffer.append(' ');
                }
                if (buffer.length() >= HARD_CLAUSE_LIMIT) {
                    tryEmit(true);
                }
                continue;
            }

            buffer.appendCodePoint(cp);

            if (isHardTerminator(cp)) {
                // Keep trailing ellipsis dots together if present
                tryEmit(false);
            } else if (isSoftTerminator(cp)) {
                int softLimit = emittedAny ? NEXT_CLAUSE_SOFT_LIMIT : FIRST_CLAUSE_SOFT_LIMIT;
                if (buffer.length() >= softLimit) {
                    tryEmit(true);
                }
            }
        }
    }

    public void finish() {
        tryEmit(true);
    }

    private void tryEmit(boolean allowAnyLength) {
        String candidate = cleanClause(buffer.toString());
        if (candidate.isEmpty()) {
            buffer.setLength(0);
            return;
        }
        int minLen = allowAnyLength ? 1 : MIN_TERMINAL_CHARS;
        if (candidate.length() < minLen) return;
        if (!hasSpeakableChar(candidate)) {
            buffer.setLength(0);
            return;
        }
        buffer.setLength(0);
        emittedAny = true;
        callback.onClause(candidate);
    }

    static String cleanClause(String s) {
        String trimmed = s.replaceAll("\\s+", " ").trim();
        // Trim leading punctuation junk left by stripped emojis/markdown
        int start = 0;
        while (start < trimmed.length()) {
            char c = trimmed.charAt(start);
            if (c == '-' || c == ':' || c == ';' || c == '"' || c == '\'' || c == ',') {
                start++;
            } else {
                break;
            }
        }
        return trimmed.substring(start).trim();
    }

    private static boolean hasSpeakableChar(String s) {
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            if (Character.isLetterOrDigit(cp)) return true;
        }
        return false;
    }

    private static boolean isHardTerminator(int cp) {
        return cp == '।' || cp == '!' || cp == '?' || cp == '.';
    }

    private static boolean isSoftTerminator(int cp) {
        return cp == ',' || cp == ';' || cp == ':' || cp == '—' || cp == '–';
    }

    private static boolean isDroppedSymbol(int cp) {
        // Strip markdown syntax characters
        if (cp == '*' || cp == '#' || cp == '_' || cp == '`' || cp == '~' || cp == '|' || cp == '>' || cp == '<') {
            return true;
        }
        // Strip emojis, pictographs, dingbats, variation selectors, ZWJ
        if (cp == 0x200D || cp == 0xFE0F || cp == 0xFE0E) return true;
        if (cp >= 0x1F000 && cp <= 0x1FFFF) return true;
        if (cp >= 0x2600 && cp <= 0x27BF) return true;
        if (cp >= 0x2300 && cp <= 0x23FF) return true;
        if (cp >= 0x2B00 && cp <= 0x2BFF) return true;
        if (cp >= 0x3000 && cp <= 0x303F) return true;
        return false;
    }
}
