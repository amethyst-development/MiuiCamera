package org.xml.sax.helpers;

import org.xml.sax.Parser;

/* JADX INFO: loaded from: classes8.dex */
public class ParserFactory {
    private ParserFactory() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Parser makeParser() throws IllegalAccessException, InstantiationException, ClassNotFoundException, ClassCastException, NullPointerException {
        String property = System.getProperty("org.xml.sax.parser");
        if (property != null) {
            return makeParser(property);
        }
        throw new NullPointerException("No value for sax.parser property");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static Parser makeParser(String str) throws IllegalAccessException, InstantiationException, ClassNotFoundException, ClassCastException {
        return (Parser) NewInstance.newInstance(NewInstance.getClassLoader(), str);
    }
}
