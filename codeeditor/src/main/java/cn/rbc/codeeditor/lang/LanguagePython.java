package cn.rbc.codeeditor.lang;

import cn.rbc.codeeditor.util.CharSeqReader;
import cn.rbc.codeeditor.util.Lexer;

/** Python syntax definition used by the lightweight editor lexer. */
public final class LanguagePython extends Language {
    private static LanguagePython instance;

    private static final String[] KEYWORDS = {
        "False", "None", "True", "and", "as", "assert", "async", "await",
        "break", "class", "continue", "def", "del", "elif", "else", "except",
        "finally", "for", "from", "global", "if", "import", "in", "is",
        "lambda", "nonlocal", "not", "or", "pass", "raise", "return", "try",
        "while", "with", "yield"
    };
    private static final java.util.Set<String> KEYWORD_SET = new java.util.HashSet<String>(java.util.Arrays.asList(KEYWORDS));

    private static final String[] BUILTINS = {
        "__import__", "abs", "all", "any", "ascii", "bin", "bool", "breakpoint",
        "bytearray", "bytes", "callable", "chr", "classmethod", "compile", "complex",
        "delattr", "dict", "dir", "divmod", "enumerate", "eval", "exec", "filter",
        "float", "format", "frozenset", "getattr", "globals", "hasattr", "hash",
        "help", "hex", "id", "input", "int", "isinstance", "issubclass", "iter",
        "len", "list", "locals", "map", "max", "memoryview", "min", "next", "object",
        "oct", "open", "ord", "pow", "print", "property", "range", "repr", "reversed",
        "round", "set", "setattr", "slice", "sorted", "staticmethod", "str", "sum",
        "super", "tuple", "type", "vars", "zip"
    };

    public static LanguagePython getInstance() {
        if (instance == null) instance = new LanguagePython();
        return instance;
    }

    static boolean isPythonKeyword(String word) { return KEYWORD_SET.contains(word); }

    private LanguagePython() {
        setKeywords(KEYWORDS);
        setOperators(new char[]{'(', ')', '{', '}', '.', ',', ':', '=', '+', '-', '/', '*',
            '&', '!', '|', '[', ']', '<', '>', '~', '%', '^', '@'});
        addNames(BUILTINS);
    }

    @Override public Lexer newLexer(CharSeqReader reader) {
        return new PythonLexer(reader);
    }

    @Override public boolean isProgLang() { return true; }
    @Override public boolean isLineAStart(char c) { return false; }
    @Override public boolean isLineBStart(char c) { return c == '#'; }
    @Override public boolean isLineStart(char c0, char c1) { return false; }
    @Override public boolean isMultilineStartDelimiter(char c0, char c1) { return false; }
}
