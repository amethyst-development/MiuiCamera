package org.apache.xmlbeans.impl.common;

import javax.xml.stream.Location;

/* JADX INFO: loaded from: classes7.dex */
public class InvalidLexicalValueException extends RuntimeException {
    private Location _location;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InvalidLexicalValueException() {
    }

    public Location getLocation() {
        return this._location;
    }

    public void setLocation(Location location) {
        this._location = location;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public InvalidLexicalValueException(String str) {
        super(str);
    }

    public InvalidLexicalValueException(String str, Throwable th2) {
        super(str, th2);
    }

    public InvalidLexicalValueException(Throwable th2) {
        super(th2);
    }

    public InvalidLexicalValueException(String str, Location location) {
        super(str);
        setLocation(location);
    }

    public InvalidLexicalValueException(String str, Throwable th2, Location location) {
        super(str, th2);
        setLocation(location);
    }

    public InvalidLexicalValueException(Throwable th2, Location location) {
        super(th2);
        setLocation(location);
    }
}
