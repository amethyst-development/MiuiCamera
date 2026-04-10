package org.apache.xmlbeans.impl.common;

import org.apache.xmlbeans.xml.stream.ReferenceResolver;
import org.apache.xmlbeans.xml.stream.XMLEvent;
import org.apache.xmlbeans.xml.stream.XMLInputStream;
import org.apache.xmlbeans.xml.stream.XMLName;
import org.apache.xmlbeans.xml.stream.XMLStreamException;

/* JADX INFO: loaded from: classes7.dex */
public class GenericXmlInputStream implements XMLInputStream {
    private int _elementCount;
    private boolean _initialized;
    private GenericXmlInputStream _master;
    private EventItem _nextEvent;

    public class EventItem {
        final XMLEvent _event;
        EventItem _next;

        public EventItem(XMLEvent xMLEvent) {
            this._event = xMLEvent;
        }

        public XMLName getName() {
            return this._event.getName();
        }

        public int getType() {
            return this._event.getType();
        }

        public boolean hasName() {
            return this._event.hasName();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public GenericXmlInputStream() {
        this._master = this;
        this._elementCount = 1;
    }

    private void ensureInit() {
        GenericXmlInputStream genericXmlInputStream = this._master;
        if (genericXmlInputStream._initialized) {
            return;
        }
        try {
            genericXmlInputStream._nextEvent = getNextEvent();
            this._master._initialized = true;
        } catch (XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }

    private EventItem getNextEvent() throws XMLStreamException {
        XMLEvent xMLEventNextEvent = nextEvent();
        if (xMLEventNextEvent == null) {
            return null;
        }
        return new EventItem(xMLEventNextEvent);
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public void close() throws XMLStreamException {
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public ReferenceResolver getReferenceResolver() {
        ensureInit();
        throw new RuntimeException("Not impl");
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public XMLInputStream getSubStream() throws XMLStreamException {
        ensureInit();
        GenericXmlInputStream genericXmlInputStream = new GenericXmlInputStream(this);
        genericXmlInputStream.skip(2);
        return genericXmlInputStream;
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public boolean hasNext() throws XMLStreamException {
        ensureInit();
        return this._nextEvent != null;
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public XMLEvent next() throws XMLStreamException {
        ensureInit();
        EventItem eventItem = this._nextEvent;
        if (eventItem != null) {
            if (eventItem._next == null) {
                eventItem._next = this._master.getNextEvent();
            }
            this._nextEvent = this._nextEvent._next;
        }
        if (eventItem == null) {
            return null;
        }
        if (eventItem.getType() == 4) {
            int i10 = this._elementCount - 1;
            this._elementCount = i10;
            if (i10 <= 0) {
                this._nextEvent = null;
            }
        } else if (eventItem.getType() == 2) {
            this._elementCount++;
        }
        return eventItem._event;
    }

    public XMLEvent nextEvent() throws XMLStreamException {
        throw new RuntimeException("nextEvent not overridden");
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public XMLEvent peek() throws XMLStreamException {
        ensureInit();
        return this._nextEvent._event;
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public void setReferenceResolver(ReferenceResolver referenceResolver) {
        ensureInit();
        throw new RuntimeException("Not impl");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public void skip() throws XMLStreamException {
        next();
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public void skipElement() throws XMLStreamException {
        ensureInit();
        while (true) {
            EventItem eventItem = this._nextEvent;
            if (eventItem == null || eventItem.getType() == 2) {
                break;
            } else {
                next();
            }
        }
        int i10 = 0;
        while (this._nextEvent != null) {
            int type = next().getType();
            if (type == 2) {
                i10++;
            } else if (type == 4 && i10 - 1 == 0) {
                return;
            }
            next();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public boolean skip(int i10) throws XMLStreamException {
        ensureInit();
        while (true) {
            EventItem eventItem = this._nextEvent;
            if (eventItem == null) {
                return false;
            }
            if (eventItem.getType() == i10) {
                return true;
            }
            next();
        }
    }

    private GenericXmlInputStream(GenericXmlInputStream genericXmlInputStream) {
        this._master = genericXmlInputStream;
        genericXmlInputStream.ensureInit();
        this._nextEvent = genericXmlInputStream._nextEvent;
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public boolean skip(XMLName xMLName) throws XMLStreamException {
        ensureInit();
        while (true) {
            EventItem eventItem = this._nextEvent;
            if (eventItem == null) {
                return false;
            }
            if (eventItem.hasName() && this._nextEvent.getName().equals(xMLName)) {
                return true;
            }
            next();
        }
    }

    @Override // org.apache.xmlbeans.xml.stream.XMLInputStream
    public boolean skip(XMLName xMLName, int i10) throws XMLStreamException {
        ensureInit();
        while (true) {
            EventItem eventItem = this._nextEvent;
            if (eventItem == null) {
                return false;
            }
            if (eventItem.getType() == i10 && this._nextEvent.hasName() && this._nextEvent.getName().equals(xMLName)) {
                return true;
            }
            next();
        }
    }
}
