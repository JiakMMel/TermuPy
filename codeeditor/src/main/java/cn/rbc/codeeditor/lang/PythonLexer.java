package cn.rbc.codeeditor.lang;

import cn.rbc.codeeditor.util.Lexer;
import java.io.IOException;
import java.io.Reader;

/** Small Python lexer for the editor's existing syntax colorizer. */
final class PythonLexer implements Lexer {
    private String source = "";
    private int offset;
    private String token = "";

    PythonLexer(Reader reader) { yyreset(reader); }

    @Override public void yyreset(Reader reader) {
        StringBuilder text = new StringBuilder();
        char[] buffer = new char[2048];
        int count;
        try {
            while ((count = reader.read(buffer)) != -1) text.append(buffer, 0, count);
        } catch (IOException ignored) { }
        source = text.toString();
        offset = 0;
        token = "";
    }

    @Override public int yylex() {
        if (offset >= source.length()) { token = ""; return EOF; }
        int start = offset;
        char c = source.charAt(offset++);
        if (c == '\n' || c == '\r') {
            if (c == '\r' && offset < source.length() && source.charAt(offset) == '\n') offset++;
            return finish(start, NEW_LINE);
        }
        if (Character.isWhitespace(c)) {
            while (offset < source.length() && Character.isWhitespace(source.charAt(offset))
                && source.charAt(offset) != '\n' && source.charAt(offset) != '\r') offset++;
            return finish(start, WHITE_SPACE);
        }
        if (c == '#') {
            while (offset < source.length() && source.charAt(offset) != '\n' && source.charAt(offset) != '\r') offset++;
            return finish(start, COMMENT);
        }
        if (c == '\'' || c == '"') return readString(start, c);
        if (Character.isDigit(c)) {
            boolean floating = false;
            while (offset < source.length()) {
                char next = source.charAt(offset);
                if (Character.isDigit(next) || Character.isLetter(next) || next == '_') offset++;
                else if (next == '.' && !floating) { floating = true; offset++; }
                else break;
            }
            return finish(start, floating ? FLOATING_POINT_LITERAL : INTEGER_LITERAL);
        }
        if (Character.isJavaIdentifierStart(c)) {
            while (offset < source.length() && Character.isJavaIdentifierPart(source.charAt(offset))) offset++;
            token = source.substring(start, offset);
            return LanguagePython.isPythonKeyword(token) ? KEYWORD : IDENTIFIER;
        }
        switch (c) {
            case '(': return finish(start, LPAREN);
            case ')': return finish(start, RPAREN);
            case '[': return finish(start, LBRACK);
            case ']': return finish(start, RBRACK);
            case '{': return finish(start, LBRACE);
            case '}': return finish(start, RBRACE);
            case '.': return finish(start, DOT);
            case ',': return finish(start, COMMA);
            case ';': return finish(start, SEMICOLON);
            default: return finish(start, OPERATOR);
        }
    }

    private int readString(int start, char quote) {
        boolean triple = offset + 1 < source.length() && source.charAt(offset) == quote && source.charAt(offset + 1) == quote;
        if (triple) offset += 2;
        while (offset < source.length()) {
            char c = source.charAt(offset++);
            if (c == '\\' && offset < source.length()) { offset++; continue; }
            if (c == quote) {
                if (!triple) break;
                if (offset + 1 < source.length() && source.charAt(offset) == quote && source.charAt(offset + 1) == quote) {
                    offset += 2;
                    break;
                }
            }
        }
        return finish(start, STRING_LITERAL);
    }

    private int finish(int start, int type) {
        token = source.substring(start, offset);
        return type;
    }

    @Override public int yylength() { return token.length(); }
    @Override public String yytext() { return token; }
}
