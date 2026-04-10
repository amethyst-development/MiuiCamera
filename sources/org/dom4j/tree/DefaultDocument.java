package org.dom4j.tree;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.IllegalAddException;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.xml.sax.EntityResolver;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultDocument extends AbstractDocument {
    protected static final Iterator EMPTY_ITERATOR;
    protected static final List EMPTY_LIST;
    private List content;
    private DocumentType docType;
    private DocumentFactory documentFactory = DocumentFactory.getInstance();
    private transient EntityResolver entityResolver;
    private String name;
    private Element rootElement;

    static {
        List list = Collections.EMPTY_LIST;
        EMPTY_LIST = list;
        EMPTY_ITERATOR = list.iterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DefaultDocument() {
    }

    @Override // org.dom4j.Document
    public Document addDocType(String str, String str2, String str3) {
        setDocType(getDocumentFactory().createDocType(str, str2, str3));
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(Node node) {
        if (node != null) {
            Document document = node.getDocument();
            if (document == null || document == this) {
                contentList().add(node);
                childAdded(node);
            } else {
                StringBuffer stringBuffer = new StringBuffer("The Node already has an existing document: ");
                stringBuffer.append(document);
                throw new IllegalAddException(this, node, stringBuffer.toString());
            }
        }
    }

    @Override // org.dom4j.Branch
    public void clearContent() {
        contentRemoved();
        this.content = null;
        this.rootElement = null;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public Object clone() {
        DefaultDocument defaultDocument = (DefaultDocument) super.clone();
        defaultDocument.rootElement = null;
        defaultDocument.content = null;
        defaultDocument.appendContent(this);
        return defaultDocument;
    }

    @Override // org.dom4j.tree.AbstractBranch
    public List contentList() {
        if (this.content == null) {
            List listCreateContentList = createContentList();
            this.content = listCreateContentList;
            Element element = this.rootElement;
            if (element != null) {
                listCreateContentList.add(element);
            }
        }
        return this.content;
    }

    @Override // org.dom4j.Document
    public DocumentType getDocType() {
        return this.docType;
    }

    @Override // org.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }

    @Override // org.dom4j.Document
    public EntityResolver getEntityResolver() {
        return this.entityResolver;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public String getName() {
        return this.name;
    }

    @Override // org.dom4j.Document
    public Element getRootElement() {
        return this.rootElement;
    }

    @Override // org.dom4j.tree.AbstractDocument, org.dom4j.Document
    public String getXMLEncoding() {
        return this.encoding;
    }

    @Override // org.dom4j.Branch
    public ProcessingInstruction processingInstruction(String str) {
        List listContentList = contentList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                if (str.equals(processingInstruction.getName())) {
                    return processingInstruction;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.dom4j.Branch
    public List processingInstructions() {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                backedListCreateResultList.add(obj);
            }
        }
        return backedListCreateResultList;
    }

    @Override // org.dom4j.tree.AbstractBranch
    public boolean removeNode(Node node) {
        if (node == this.rootElement) {
            this.rootElement = null;
        }
        if (!contentList().remove(node)) {
            return false;
        }
        childRemoved(node);
        return true;
    }

    @Override // org.dom4j.Branch
    public boolean removeProcessingInstruction(String str) {
        Iterator it = contentList().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if ((next instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) next).getName())) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    @Override // org.dom4j.tree.AbstractDocument
    public void rootElementAdded(Element element) {
        this.rootElement = element;
        element.setDocument(this);
    }

    @Override // org.dom4j.Branch
    public void setContent(List list) {
        this.rootElement = null;
        contentRemoved();
        if (list instanceof ContentListFacade) {
            list = ((ContentListFacade) list).getBackingList();
        }
        if (list == null) {
            this.content = null;
            return;
        }
        int size = list.size();
        List listCreateContentList = createContentList(size);
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof Node) {
                Node node = (Node) obj;
                Document document = node.getDocument();
                if (document != null && document != this) {
                    node = (Node) node.clone();
                }
                if (node instanceof Element) {
                    if (this.rootElement != null) {
                        StringBuffer stringBuffer = new StringBuffer("A document may only contain one root element: ");
                        stringBuffer.append(list);
                        throw new IllegalAddException(stringBuffer.toString());
                    }
                    this.rootElement = (Element) node;
                }
                listCreateContentList.add(node);
                childAdded(node);
            }
        }
        this.content = listCreateContentList;
    }

    @Override // org.dom4j.Document
    public void setDocType(DocumentType documentType) {
        this.docType = documentType;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    @Override // org.dom4j.Document
    public void setEntityResolver(EntityResolver entityResolver) {
        this.entityResolver = entityResolver;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.Node
    public void setName(String str) {
        this.name = str;
    }

    public DefaultDocument(String str) {
        this.name = str;
    }

    public DefaultDocument(Element element) {
        this.rootElement = element;
    }

    @Override // org.dom4j.tree.AbstractBranch
    public void addNode(int i10, Node node) {
        if (node != null) {
            Document document = node.getDocument();
            if (document != null && document != this) {
                StringBuffer stringBuffer = new StringBuffer("The Node already has an existing document: ");
                stringBuffer.append(document);
                throw new IllegalAddException(this, node, stringBuffer.toString());
            }
            contentList().add(i10, node);
            childAdded(node);
        }
    }

    @Override // org.dom4j.Branch
    public List processingInstructions(String str) {
        List listContentList = contentList();
        BackedList backedListCreateResultList = createResultList();
        int size = listContentList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = listContentList.get(i10);
            if (obj instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) obj;
                if (str.equals(processingInstruction.getName())) {
                    backedListCreateResultList.add(processingInstruction);
                }
            }
        }
        return backedListCreateResultList;
    }

    public DefaultDocument(DocumentType documentType) {
        this.docType = documentType;
    }

    public DefaultDocument(Element element, DocumentType documentType) {
        this.rootElement = element;
        this.docType = documentType;
    }

    public DefaultDocument(String str, Element element, DocumentType documentType) {
        this.name = str;
        this.rootElement = element;
        this.docType = documentType;
    }
}
