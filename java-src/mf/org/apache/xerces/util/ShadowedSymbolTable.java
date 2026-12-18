package mf.org.apache.xerces.util;

/* JADX INFO: loaded from: classes2.dex */
public final class ShadowedSymbolTable extends SymbolTable {
    protected SymbolTable fSymbolTable;

    public ShadowedSymbolTable(SymbolTable symbolTable) {
        this.fSymbolTable = symbolTable;
    }

    @Override // mf.org.apache.xerces.util.SymbolTable
    public String addSymbol(String symbol) {
        return this.fSymbolTable.containsSymbol(symbol) ? this.fSymbolTable.addSymbol(symbol) : super.addSymbol(symbol);
    }

    @Override // mf.org.apache.xerces.util.SymbolTable
    public String addSymbol(char[] buffer, int offset, int length) {
        return this.fSymbolTable.containsSymbol(buffer, offset, length) ? this.fSymbolTable.addSymbol(buffer, offset, length) : super.addSymbol(buffer, offset, length);
    }

    @Override // mf.org.apache.xerces.util.SymbolTable
    public int hash(String symbol) {
        return this.fSymbolTable.hash(symbol);
    }

    @Override // mf.org.apache.xerces.util.SymbolTable
    public int hash(char[] buffer, int offset, int length) {
        return this.fSymbolTable.hash(buffer, offset, length);
    }
}
