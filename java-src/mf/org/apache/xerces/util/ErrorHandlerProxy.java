package mf.org.apache.xerces.util;

import mf.org.apache.xerces.xni.parser.XMLErrorHandler;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ErrorHandlerProxy implements ErrorHandler {
    protected abstract XMLErrorHandler getErrorHandler();

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException e) throws SAXException {
        XMLErrorHandler eh = getErrorHandler();
        if (eh instanceof ErrorHandlerWrapper) {
            ((ErrorHandlerWrapper) eh).fErrorHandler.error(e);
        } else {
            eh.error("", "", ErrorHandlerWrapper.createXMLParseException(e));
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException e) throws SAXException {
        XMLErrorHandler eh = getErrorHandler();
        if (eh instanceof ErrorHandlerWrapper) {
            ((ErrorHandlerWrapper) eh).fErrorHandler.fatalError(e);
        } else {
            eh.fatalError("", "", ErrorHandlerWrapper.createXMLParseException(e));
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException e) throws SAXException {
        XMLErrorHandler eh = getErrorHandler();
        if (eh instanceof ErrorHandlerWrapper) {
            ((ErrorHandlerWrapper) eh).fErrorHandler.warning(e);
        } else {
            eh.warning("", "", ErrorHandlerWrapper.createXMLParseException(e));
        }
    }
}
