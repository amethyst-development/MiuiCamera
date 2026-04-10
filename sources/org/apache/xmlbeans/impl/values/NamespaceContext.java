package org.apache.xmlbeans.impl.values;

import A.C0542c0;
import A3.H2;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Map;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.xml.stream.StartElement;

/* JADX INFO: loaded from: classes7.dex */
public class NamespaceContext implements PrefixResolver {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final int MAP = 3;
    private static final int RESOLVER = 5;
    private static final int START_ELEMENT = 4;
    private static final int TYPE_STORE = 1;
    private static final int XML_OBJECT = 2;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$values$NamespaceContext;
    private static ThreadLocal tl_namespaceContextStack;
    private int _code = 3;
    private Object _obj;

    public static final class NamespaceContextStack {
        NamespaceContext current;
        ArrayList stack;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private NamespaceContextStack() {
            this.stack = new ArrayList();
        }

        public final void pop() {
            this.current = (NamespaceContext) H2.f(1, this.stack);
            ArrayList arrayList = this.stack;
            arrayList.remove(arrayList.size() - 1);
        }

        public final void push(NamespaceContext namespaceContext) {
            this.stack.add(this.current);
            this.current = namespaceContext;
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$values$NamespaceContext == null) {
            class$org$apache$xmlbeans$impl$values$NamespaceContext = class$("org.apache.xmlbeans.impl.values.NamespaceContext");
        }
        $assertionsDisabled = true;
        tl_namespaceContextStack = new ThreadLocal();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public NamespaceContext(Map map) {
        this._obj = map;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static PrefixResolver getCurrent() {
        return getNamespaceContextStack().current;
    }

    private static NamespaceContextStack getNamespaceContextStack() {
        NamespaceContextStack namespaceContextStack = (NamespaceContextStack) tl_namespaceContextStack.get();
        if (namespaceContextStack != null) {
            return namespaceContextStack;
        }
        NamespaceContextStack namespaceContextStack2 = new NamespaceContextStack();
        tl_namespaceContextStack.set(namespaceContextStack2);
        return namespaceContextStack2;
    }

    public static void pop() {
        NamespaceContextStack namespaceContextStack = getNamespaceContextStack();
        namespaceContextStack.pop();
        if (namespaceContextStack.stack.size() == 0) {
            tl_namespaceContextStack.set(null);
        }
    }

    public static void push(NamespaceContext namespaceContext) {
        getNamespaceContextStack().push(namespaceContext);
    }

    @Override // org.apache.xmlbeans.impl.common.PrefixResolver
    public String getNamespaceForPrefix(String str) {
        if (str != null && str.equals("xml")) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        int i10 = this._code;
        if (i10 == 1) {
            return ((TypeStore) this._obj).getNamespaceForPrefix(str);
        }
        if (i10 == 2) {
            Object invocationHandler = this._obj;
            if (Proxy.isProxyClass(invocationHandler.getClass())) {
                invocationHandler = Proxy.getInvocationHandler(invocationHandler);
            }
            if (invocationHandler instanceof TypeStoreUser) {
                return ((TypeStoreUser) invocationHandler).get_store().getNamespaceForPrefix(str);
            }
            XmlCursor xmlCursorNewCursor = ((XmlObject) this._obj).newCursor();
            if (xmlCursorNewCursor != null) {
                if (xmlCursorNewCursor.currentTokenType() == XmlCursor.TokenType.ATTR) {
                    xmlCursorNewCursor.toParent();
                }
                try {
                    return xmlCursorNewCursor.namespaceForPrefix(str);
                } finally {
                    xmlCursorNewCursor.dispose();
                }
            }
        } else if (i10 != 3) {
            if (i10 == 4) {
                return ((StartElement) this._obj).getNamespaceUri(str);
            }
            if (i10 == 5) {
                return ((PrefixResolver) this._obj).getNamespaceForPrefix(str);
            }
            if ($assertionsDisabled) {
                return null;
            }
            throw new AssertionError("Improperly initialized NamespaceContext.");
        }
        return (String) ((Map) this._obj).get(str);
    }

    public NamespaceContext(TypeStore typeStore) {
        this._obj = typeStore;
    }

    public NamespaceContext(XmlObject xmlObject) {
        this._obj = xmlObject;
    }

    public NamespaceContext(StartElement startElement) {
        this._obj = startElement;
    }

    public NamespaceContext(PrefixResolver prefixResolver) {
        this._obj = prefixResolver;
    }
}
