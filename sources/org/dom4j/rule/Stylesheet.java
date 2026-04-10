package org.dom4j.rule;

import java.util.Iterator;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.XPath;

/* JADX INFO: loaded from: classes7.dex */
public class Stylesheet {
    private String modeName;
    private RuleManager ruleManager = new RuleManager();

    public void addRule(Rule rule) {
        this.ruleManager.addRule(rule);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void applyTemplates(Object obj, XPath xPath) throws Exception {
        applyTemplates(obj, xPath, this.modeName);
    }

    public void clear() {
        this.ruleManager.clear();
    }

    public String getModeName() {
        return this.modeName;
    }

    public Action getValueOfAction() {
        return this.ruleManager.getValueOfAction();
    }

    public void removeRule(Rule rule) {
        this.ruleManager.removeRule(rule);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void run(Object obj) throws Exception {
        run(obj, this.modeName);
    }

    public void setModeName(String str) {
        this.modeName = str;
    }

    public void setValueOfAction(Action action) {
        this.ruleManager.setValueOfAction(action);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void applyTemplates(Object obj, XPath xPath, String str) throws Exception {
        Mode mode = this.ruleManager.getMode(str);
        Iterator it = xPath.selectNodes(obj).iterator();
        while (it.hasNext()) {
            mode.fireRule((Node) it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void run(Object obj, String str) throws Exception {
        if (obj instanceof Node) {
            run((Node) obj, str);
        } else if (obj instanceof List) {
            run((List) obj, str);
        }
    }

    public void run(List list) throws Exception {
        run(list, this.modeName);
    }

    public void run(List list, String str) throws Exception {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Object obj = list.get(i10);
            if (obj instanceof Node) {
                run((Node) obj, str);
            }
        }
    }

    public void applyTemplates(Object obj, org.jaxen.XPath xPath) throws Exception {
        applyTemplates(obj, xPath, this.modeName);
    }

    public void applyTemplates(Object obj, org.jaxen.XPath xPath, String str) throws Exception {
        Mode mode = this.ruleManager.getMode(str);
        Iterator it = xPath.selectNodes(obj).iterator();
        while (it.hasNext()) {
            mode.fireRule((Node) it.next());
        }
    }

    public void run(Node node) throws Exception {
        run(node, this.modeName);
    }

    public void run(Node node, String str) throws Exception {
        this.ruleManager.getMode(str).fireRule(node);
    }

    public void applyTemplates(Object obj) throws Exception {
        applyTemplates(obj, this.modeName);
    }

    public void applyTemplates(Object obj, String str) throws Exception {
        Mode mode = this.ruleManager.getMode(str);
        int i10 = 0;
        if (obj instanceof Element) {
            Element element = (Element) obj;
            int iNodeCount = element.nodeCount();
            while (i10 < iNodeCount) {
                mode.fireRule(element.node(i10));
                i10++;
            }
            return;
        }
        if (obj instanceof Document) {
            Document document = (Document) obj;
            int iNodeCount2 = document.nodeCount();
            while (i10 < iNodeCount2) {
                mode.fireRule(document.node(i10));
                i10++;
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            int size = list.size();
            while (i10 < size) {
                Object obj2 = list.get(i10);
                if (obj2 instanceof Element) {
                    applyTemplates((Element) obj2, str);
                } else if (obj2 instanceof Document) {
                    applyTemplates((Document) obj2, str);
                }
                i10++;
            }
        }
    }
}
