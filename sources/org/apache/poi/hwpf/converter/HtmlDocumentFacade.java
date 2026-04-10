package org.apache.poi.hwpf.converter;

import A.B2;
import A.X;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.onetrack.h.d.a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import miuix.smartaction.SmartAction;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Text;

/* JADX INFO: loaded from: classes7.dex */
public class HtmlDocumentFacade {
    protected final Element body;
    protected final Document document;
    protected final Element head;
    protected final Element html;
    private Map<String, Map<String, String>> stylesheet = new LinkedHashMap();
    private Element stylesheetElement;
    protected Element title;
    protected Text titleText;

    public HtmlDocumentFacade(Document document) {
        this.document = document;
        Element elementCreateElement = document.createElement("html");
        this.html = elementCreateElement;
        document.appendChild(elementCreateElement);
        Element elementCreateElement2 = document.createElement(TtmlNode.TAG_BODY);
        this.body = elementCreateElement2;
        Element elementCreateElement3 = document.createElement(TtmlNode.TAG_HEAD);
        this.head = elementCreateElement3;
        Element elementCreateElement4 = document.createElement("style");
        this.stylesheetElement = elementCreateElement4;
        elementCreateElement4.setAttribute("type", "text/css");
        elementCreateElement.appendChild(elementCreateElement3);
        elementCreateElement.appendChild(elementCreateElement2);
        elementCreateElement3.appendChild(this.stylesheetElement);
        addStyleClass(elementCreateElement2, "b", "white-space-collapsing:preserve;");
    }

    public void addAuthor(String str) {
        addMeta("author", str);
    }

    public void addDescription(String str) {
        addMeta("description", str);
    }

    public void addKeywords(String str) {
        addMeta("keywords", str);
    }

    public void addMeta(String str, String str2) {
        Element elementCreateElement = this.document.createElement("meta");
        elementCreateElement.setAttribute("name", str);
        elementCreateElement.setAttribute("content", str2);
        this.head.appendChild(elementCreateElement);
    }

    public void addStyleClass(Element element, String str, String str2) {
        String attribute = element.getAttribute("class");
        String orCreateCssClass = getOrCreateCssClass(str, str2);
        if (!AbstractWordUtils.isEmpty(attribute)) {
            orCreateCssClass = B2.g(attribute, " ", orCreateCssClass);
        }
        element.setAttribute("class", orCreateCssClass);
    }

    public String buildStylesheet(Map<String, Map<String, String>> map) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<Map<String, String>> it = map.values().iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, String> entry : it.next().entrySet()) {
                X.o(sb2, ".", entry.getValue(), "{", entry.getKey());
                sb2.append("}\n");
            }
        }
        return sb2.toString();
    }

    public Element createBlock() {
        return this.document.createElement(TtmlNode.TAG_DIV);
    }

    public Element createBookmark(String str) {
        Element elementCreateElement = this.document.createElement("a");
        elementCreateElement.setAttribute("name", str);
        return elementCreateElement;
    }

    public Element createHeader1() {
        return this.document.createElement("h1");
    }

    public Element createHeader2() {
        return this.document.createElement("h2");
    }

    public Element createHyperlink(String str) {
        Element elementCreateElement = this.document.createElement("a");
        elementCreateElement.setAttribute("href", str);
        return elementCreateElement;
    }

    public Element createImage(String str) {
        Element elementCreateElement = this.document.createElement("img");
        elementCreateElement.setAttribute("src", str);
        return elementCreateElement;
    }

    public Element createLineBreak() {
        return this.document.createElement(TtmlNode.TAG_BR);
    }

    public Element createListItem() {
        return this.document.createElement("li");
    }

    public Element createOption(String str, boolean z4) {
        Element elementCreateElement = this.document.createElement("option");
        elementCreateElement.appendChild(createText(str));
        if (z4) {
            elementCreateElement.setAttribute("selected", "selected");
        }
        return elementCreateElement;
    }

    public Element createParagraph() {
        return this.document.createElement(TtmlNode.TAG_P);
    }

    public Element createSelect() {
        return this.document.createElement(SmartAction.Feature.SELECT);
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

    public Element createTableColumn() {
        return this.document.createElement("col");
    }

    public Element createTableColumnGroup() {
        return this.document.createElement("colgroup");
    }

    public Element createTableHeader() {
        return this.document.createElement("thead");
    }

    public Element createTableHeaderCell() {
        return this.document.createElement("th");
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

    public String getOrCreateCssClass(String str, String str2) {
        if (!this.stylesheet.containsKey(str)) {
            this.stylesheet.put(str, new LinkedHashMap(1));
        }
        Map<String, String> map = this.stylesheet.get(str);
        String str3 = map.get(str2);
        if (str3 != null) {
            return str3;
        }
        StringBuilder sbG = androidx.constraintlayout.core.a.g(str);
        sbG.append(map.size() + 1);
        String string = sbG.toString();
        map.put(str2, string);
        return string;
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

    public void updateStylesheet() {
        this.stylesheetElement.setTextContent(buildStylesheet(this.stylesheet));
    }
}
