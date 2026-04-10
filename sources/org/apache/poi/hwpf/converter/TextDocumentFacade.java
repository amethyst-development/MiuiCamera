package org.apache.poi.hwpf.converter;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.h.d.a;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class TextDocumentFacade {
    protected final Element body;
    protected final Document document;
    protected final Element head;
    protected final Element root;
    protected Element title;
    protected Text titleText;

    public TextDocumentFacade(Document document) {
        this.document = document;
        Element elementCreateElement = document.createElement("html");
        this.root = elementCreateElement;
        document.appendChild(elementCreateElement);
        Element elementCreateElement2 = document.createElement(TtmlNode.TAG_BODY);
        this.body = elementCreateElement2;
        Element elementCreateElement3 = document.createElement(TtmlNode.TAG_HEAD);
        this.head = elementCreateElement3;
        elementCreateElement.appendChild(elementCreateElement3);
        elementCreateElement.appendChild(elementCreateElement2);
        this.title = document.createElement("title");
        this.titleText = document.createTextNode("");
        elementCreateElement3.appendChild(this.title);
    }

    public void addAuthor(String str) {
        addMeta("Author", str);
    }

    public void addDescription(String str) {
        addMeta("Description", str);
    }

    public void addKeywords(String str) {
        addMeta("Keywords", str);
    }

    public void addMeta(String str, String str2) {
        Element elementCreateElement = this.document.createElement("meta");
        Element elementCreateElement2 = this.document.createElement("name");
        elementCreateElement2.appendChild(this.document.createTextNode(str + ": "));
        elementCreateElement.appendChild(elementCreateElement2);
        Element elementCreateElement3 = this.document.createElement("value");
        elementCreateElement3.appendChild(this.document.createTextNode(str2 + "\n"));
        elementCreateElement.appendChild(elementCreateElement3);
        this.head.appendChild(elementCreateElement);
    }

    public Element createBlock() {
        return this.document.createElement(TtmlNode.TAG_DIV);
    }

    public Element createHeader1() {
        Element elementCreateElement = this.document.createElement("h1");
        elementCreateElement.appendChild(this.document.createTextNode("        "));
        return elementCreateElement;
    }

    public Element createHeader2() {
        Element elementCreateElement = this.document.createElement("h2");
        elementCreateElement.appendChild(this.document.createTextNode("    "));
        return elementCreateElement;
    }

    public Element createParagraph() {
        return this.document.createElement(TtmlNode.TAG_P);
    }

    public Element createTable() {
        return this.document.createElement("table");
    }

    public Element createTableBody() {
        return this.document.createElement("tbody");
    }

    public Element createTableCell() {
        return this.document.createElement("td");
    }

    public Element createTableRow() {
        return this.document.createElement(a.e);
    }

    public Text createText(String str) {
        return this.document.createTextNode(str);
    }

    public Element createUnorderedList() {
        return this.document.createElement("ul");
    }

    public Element getBody() {
        return this.body;
    }

    public Document getDocument() {
        return this.document;
    }

    public Element getHead() {
        return this.head;
    }

    public String getTitle() {
        if (this.title == null) {
            return null;
        }
        return this.titleText.getTextContent();
    }

    public void setTitle(String str) {
        Element element;
        if (AbstractWordUtils.isEmpty(str) && (element = this.title) != null) {
            this.head.removeChild(element);
            this.title = null;
            this.titleText = null;
        }
        if (this.title == null) {
            this.title = this.document.createElement("title");
            Text textCreateTextNode = this.document.createTextNode(str);
            this.titleText = textCreateTextNode;
            this.title.appendChild(textCreateTextNode);
            this.head.appendChild(this.title);
        }
        this.titleText.setData(str);
    }
}
