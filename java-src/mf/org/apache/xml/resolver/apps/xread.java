package mf.org.apache.xml.resolver.apps;

import java.io.IOException;
import java.util.Date;
import java.util.Vector;
import mf.org.apache.xerces.impl.Constants;
import mf.org.apache.xml.resolver.Catalog;
import mf.org.apache.xml.resolver.CatalogManager;
import mf.org.apache.xml.resolver.helpers.Debug;
import mf.org.apache.xml.resolver.tools.ResolvingXMLReader;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes2.dex */
public class xread {
    private static Debug debug = CatalogManager.getStaticManager().debug;

    public static void main(String[] args) throws IOException {
        String xmlfile = null;
        int maxErrs = 10;
        boolean nsAware = true;
        boolean validating = true;
        boolean useSchema = false;
        boolean showWarnings = 0 > 2;
        Vector catalogFiles = new Vector();
        int i = 0;
        while (i < args.length) {
            if (args[i].equals("-c")) {
                i++;
                catalogFiles.add(args[i]);
            } else if (args[i].equals("-w")) {
                validating = false;
            } else if (args[i].equals("-v")) {
                validating = true;
            } else if (args[i].equals("-s")) {
                useSchema = true;
            } else if (args[i].equals("-n")) {
                nsAware = false;
            } else if (args[i].equals("-N")) {
                nsAware = true;
            } else if (args[i].equals("-d")) {
                i++;
                String debugstr = args[i];
                try {
                    int debuglevel = Integer.parseInt(debugstr);
                    if (debuglevel >= 0) {
                        debug.setDebug(debuglevel);
                        showWarnings = debuglevel > 2;
                    }
                } catch (Exception e) {
                }
            } else if (args[i].equals("-E")) {
                i++;
                String errstr = args[i];
                try {
                    int errs = Integer.parseInt(errstr);
                    if (errs >= 0) {
                        maxErrs = errs;
                    }
                } catch (Exception e2) {
                }
            } else {
                xmlfile = args[i];
            }
            i++;
        }
        if (xmlfile == null) {
            System.out.println("Usage: org.apache.xml.resolver.apps.xread [opts] xmlfile");
            System.exit(1);
        }
        ResolvingXMLReader reader = new ResolvingXMLReader();
        try {
            reader.setFeature("http://xml.org/sax/features/namespaces", nsAware);
            reader.setFeature("http://xml.org/sax/features/validation", validating);
            if (useSchema) {
                reader.setFeature("http://apache.org/xml/features/validation/schema", true);
            }
        } catch (SAXException e3) {
        }
        Catalog catalog = reader.getCatalog();
        for (int count = 0; count < catalogFiles.size(); count++) {
            String file = (String) catalogFiles.elementAt(count);
            catalog.parseCatalog(file);
        }
        XParseError xpe = new XParseError(true, showWarnings);
        xpe.setMaxMessages(maxErrs);
        reader.setErrorHandler(xpe);
        String parseType = validating ? "validating" : Constants.DOM_WELLFORMED;
        String nsType = nsAware ? "namespace-aware" : "namespace-ignorant";
        if (maxErrs > 0) {
            System.out.println("Attempting " + parseType + ", " + nsType + " parse");
        }
        Date startTime = new Date();
        try {
            reader.parse(xmlfile);
        } catch (SAXException sx) {
            System.out.println("SAX Exception: " + sx);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        Date endTime = new Date();
        long millisec = endTime.getTime() - startTime.getTime();
        long secs = 0;
        long mins = 0;
        long hours = 0;
        if (millisec > 1000) {
            secs = millisec / 1000;
            millisec %= 1000;
        }
        if (secs > 60) {
            mins = secs / 60;
            secs %= 60;
        }
        if (mins > 60) {
            hours = mins / 60;
            mins %= 60;
        }
        if (maxErrs > 0) {
            System.out.print("Parse ");
            if (xpe.getFatalCount() > 0) {
                System.out.print("failed ");
            } else {
                System.out.print("succeeded ");
                System.out.print("(");
                if (hours > 0) {
                    System.out.print(String.valueOf(hours) + ":");
                }
                if (hours > 0 || mins > 0) {
                    System.out.print(String.valueOf(mins) + ":");
                }
                System.out.print(String.valueOf(secs) + "." + millisec);
                System.out.print(") ");
            }
            System.out.print("with ");
            int errCount = xpe.getErrorCount();
            int warnCount = xpe.getWarningCount();
            if (errCount > 0) {
                System.out.print(String.valueOf(errCount) + " error");
                System.out.print(errCount > 1 ? "s" : "");
                System.out.print(" and ");
            } else {
                System.out.print("no errors and ");
            }
            if (warnCount > 0) {
                System.out.print(String.valueOf(warnCount) + " warning");
                System.out.print(warnCount > 1 ? "s" : "");
                System.out.print(".");
            } else {
                System.out.print("no warnings.");
            }
            System.out.println("");
        }
        if (xpe.getErrorCount() > 0) {
            System.exit(1);
        }
    }
}
