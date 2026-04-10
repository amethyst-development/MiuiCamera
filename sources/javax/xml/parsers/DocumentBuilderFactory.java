package javax.xml.parsers;

import javax.xml.parsers.FactoryFinder;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DocumentBuilderFactory {
    private boolean validating = false;
    private boolean namespaceAware = false;
    private boolean whitespace = false;
    private boolean expandEntityRef = true;
    private boolean ignoreComments = false;
    private boolean coalescing = false;

    public static DocumentBuilderFactory newInstance() throws FactoryConfigurationError {
        try {
            return (DocumentBuilderFactory) FactoryFinder.find("javax.xml.parsers.DocumentBuilderFactory", null);
        } catch (FactoryFinder.ConfigurationError e) {
            throw new FactoryConfigurationError(e.getException(), e.getMessage());
        }
    }

    public abstract Object getAttribute(String str) throws IllegalArgumentException;

    public boolean isCoalescing() {
        return this.coalescing;
    }

    public boolean isExpandEntityReferences() {
        return this.expandEntityRef;
    }

    public boolean isIgnoringComments() {
        return this.ignoreComments;
    }

    public boolean isIgnoringElementContentWhitespace() {
        return this.whitespace;
    }

    public boolean isNamespaceAware() {
        return this.namespaceAware;
    }

    public boolean isValidating() {
        return this.validating;
    }

    public abstract DocumentBuilder newDocumentBuilder() throws ParserConfigurationException;

    public abstract void setAttribute(String str, Object obj) throws IllegalArgumentException;

    public void setCoalescing(boolean z4) {
        this.coalescing = z4;
    }

    public void setExpandEntityReferences(boolean z4) {
        this.expandEntityRef = z4;
    }

    public void setIgnoringComments(boolean z4) {
        this.ignoreComments = z4;
    }

    public void setIgnoringElementContentWhitespace(boolean z4) {
        this.whitespace = z4;
    }

    public void setNamespaceAware(boolean z4) {
        this.namespaceAware = z4;
    }

    public void setValidating(boolean z4) {
        this.validating = z4;
    }
}
