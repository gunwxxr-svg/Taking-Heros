package mf.org.apache.xerces.impl.xpath.regex;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes3.dex */
public class BMPattern {
    final boolean ignoreCase;
    final char[] pattern;
    final int[] shiftTable;

    public BMPattern(String pat, boolean ignoreCase) {
        this(pat, 256, ignoreCase);
    }

    public BMPattern(String pat, int tableSize, boolean ignoreCase) {
        this.pattern = pat.toCharArray();
        this.shiftTable = new int[tableSize];
        this.ignoreCase = ignoreCase;
        int length = this.pattern.length;
        for (int i = 0; i < this.shiftTable.length; i++) {
            this.shiftTable[i] = length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char ch = this.pattern[i2];
            int diff = (length - i2) - 1;
            int index = ch % this.shiftTable.length;
            if (diff < this.shiftTable[index]) {
                this.shiftTable[index] = diff;
            }
            if (this.ignoreCase) {
                char ch2 = Character.toUpperCase(ch);
                int index2 = ch2 % this.shiftTable.length;
                if (diff < this.shiftTable[index2]) {
                    this.shiftTable[index2] = diff;
                }
                int index3 = Character.toLowerCase(ch2) % this.shiftTable.length;
                if (diff < this.shiftTable[index3]) {
                    this.shiftTable[index3] = diff;
                }
            }
        }
    }

    public int matches(CharacterIterator iterator, int start, int limit) {
        char ch;
        if (this.ignoreCase) {
            return matchesIgnoreCase(iterator, start, limit);
        }
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = iterator.setIndex(index);
                    pindex--;
                    if (ch != this.pattern[pindex]) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }

    public int matches(String str, int start, int limit) {
        char ch;
        if (this.ignoreCase) {
            return matchesIgnoreCase(str, start, limit);
        }
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = str.charAt(index);
                    pindex--;
                    if (ch != this.pattern[pindex]) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }

    public int matches(char[] chars, int start, int limit) {
        char ch;
        if (this.ignoreCase) {
            return matchesIgnoreCase(chars, start, limit);
        }
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = chars[index];
                    pindex--;
                    if (ch != this.pattern[pindex]) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }

    int matchesIgnoreCase(CharacterIterator iterator, int start, int limit) {
        char ch;
        char ch1;
        char ch2;
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = iterator.setIndex(index);
                    pindex--;
                    char ch3 = this.pattern[pindex];
                    if (ch != ch3 && (ch1 = Character.toUpperCase(ch)) != (ch2 = Character.toUpperCase(ch3)) && Character.toLowerCase(ch1) != Character.toLowerCase(ch2)) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }

    int matchesIgnoreCase(String text, int start, int limit) {
        char ch;
        char ch1;
        char ch2;
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = text.charAt(index);
                    pindex--;
                    char ch3 = this.pattern[pindex];
                    if (ch != ch3 && (ch1 = Character.toUpperCase(ch)) != (ch2 = Character.toUpperCase(ch3)) && Character.toLowerCase(ch1) != Character.toLowerCase(ch2)) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }

    int matchesIgnoreCase(char[] chars, int start, int limit) {
        char ch;
        char ch1;
        char ch2;
        int plength = this.pattern.length;
        if (plength != 0) {
            int index = start + plength;
            while (index <= limit) {
                int pindex = plength;
                int nindex = index + 1;
                do {
                    index--;
                    ch = chars[index];
                    pindex--;
                    char ch3 = this.pattern[pindex];
                    if (ch != ch3 && (ch1 = Character.toUpperCase(ch)) != (ch2 = Character.toUpperCase(ch3)) && Character.toLowerCase(ch1) != Character.toLowerCase(ch2)) {
                        break;
                    }
                    if (pindex == 0) {
                        return index;
                    }
                } while (pindex > 0);
                index += this.shiftTable[ch % this.shiftTable.length] + 1;
                if (index < nindex) {
                    index = nindex;
                }
            }
            return -1;
        }
        return start;
    }
}
