package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlRuntimeException;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.common.XPath;
import org.apache.xmlbeans.impl.store.Cur;
import org.apache.xmlbeans.impl.store.Locale;
import org.apache.xmlbeans.impl.store.SaxonXBeansDelegate;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Query {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static HashMap _saxonQueryCache;
    private static boolean _xqrl2002Available;
    private static Method _xqrl2002CompileQuery;
    private static HashMap _xqrl2002QueryCache;
    private static boolean _xqrlAvailable;
    private static Method _xqrlCompileQuery;
    private static HashMap _xqrlQueryCache;
    static /* synthetic */ Class class$java$lang$Boolean;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Query;

    public static final class SaxonQueryImpl extends Query {
        static final /* synthetic */ boolean $assertionsDisabled;
        private SaxonXBeansDelegate.QueryInterface _xqueryImpl;

        public static class SaxonQueryEngine {
            static final /* synthetic */ boolean $assertionsDisabled;
            private Cur _cur;
            private XmlOptions _options;
            private SaxonXBeansDelegate.QueryInterface _saxonImpl;
            private long _version;

            static {
                if (Query.class$org$apache$xmlbeans$impl$store$Query == null) {
                    Query.class$org$apache$xmlbeans$impl$store$Query = Query.class$("org.apache.xmlbeans.impl.store.Query");
                }
                $assertionsDisabled = true;
            }

            public SaxonQueryEngine(SaxonXBeansDelegate.QueryInterface queryInterface, Cur cur, XmlOptions xmlOptions) {
                this._saxonImpl = queryInterface;
                this._version = cur._locale.version();
                this._cur = cur.weakCur(this);
                this._options = xmlOptions;
            }

            private SchemaType getType(Object obj) {
                return obj instanceof Integer ? XmlInteger.type : obj instanceof Double ? XmlDouble.type : obj instanceof Long ? XmlLong.type : obj instanceof Float ? XmlFloat.type : obj instanceof BigDecimal ? XmlDecimal.type : obj instanceof Boolean ? XmlBoolean.type : obj instanceof String ? XmlString.type : obj instanceof Date ? XmlDate.type : XmlAnySimpleType.type;
            }

            private Cur loadNode(Locale locale, Node node) {
                Cur.CurLoadContext curLoadContext = new Cur.CurLoadContext(locale, this._options);
                try {
                    loadNodeHelper(locale, node, curLoadContext);
                    Cur curFinish = curLoadContext.finish();
                    Locale.associateSourceName(curFinish, this._options);
                    Locale.autoTypeDocument(curFinish, null, this._options);
                    return curFinish;
                } catch (Exception e) {
                    throw new XmlRuntimeException(e.getMessage(), e);
                }
            }

            private void loadNodeHelper(Locale locale, Node node, Locale.LoadContext loadContext) {
                if (node.getNodeType() == 2) {
                    loadContext.attr(new QName(node.getNamespaceURI(), node.getLocalName(), node.getPrefix()), node.getNodeValue());
                } else {
                    locale.loadNode(node, loadContext);
                }
            }

            public XmlCursor cursorExecute() {
                Cur cur = this._cur;
                if (cur != null) {
                    cur._locale.version();
                }
                List listExecQuery = this._saxonImpl.execQuery(this._cur.getDom(), (Map) XmlOptions.maskNull(this._options).get(XmlOptions.XQUERY_VARIABLE_MAP));
                if (!$assertionsDisabled && listExecQuery.size() <= -1) {
                    throw new AssertionError();
                }
                Cursor cursor = null;
                this._saxonImpl = null;
                Locale locale = Locale.getLocale(this._cur._locale._schemaTypeLoader, this._options);
                locale.enter();
                Cur.CurLoadContext curLoadContext = new Cur.CurLoadContext(locale, this._options);
                for (int i10 = 0; i10 < listExecQuery.size(); i10++) {
                    try {
                        loadNodeHelper(locale, (Node) listExecQuery.get(i10), curLoadContext);
                    } catch (Exception unused) {
                        locale.exit();
                    } catch (Throwable th2) {
                        locale.exit();
                        throw th2;
                    }
                }
                Cur curFinish = curLoadContext.finish();
                Locale.associateSourceName(curFinish, this._options);
                Locale.autoTypeDocument(curFinish, null, this._options);
                Cursor cursor2 = new Cursor(curFinish);
                locale.exit();
                cursor = cursor2;
                release();
                return cursor;
            }

            public XmlObject[] objectExecute() {
                Cur curLoadNode;
                Cur cur = this._cur;
                if (cur != null) {
                    cur._locale.version();
                }
                List listExecQuery = this._saxonImpl.execQuery(this._cur.getDom(), (Map) XmlOptions.maskNull(this._options).get(XmlOptions.XQUERY_VARIABLE_MAP));
                if (!$assertionsDisabled && listExecQuery.size() <= -1) {
                    throw new AssertionError();
                }
                XmlObject[] xmlObjectArr = new XmlObject[listExecQuery.size()];
                for (int i10 = 0; i10 < listExecQuery.size(); i10++) {
                    Locale locale = Locale.getLocale(this._cur._locale._schemaTypeLoader, this._options);
                    locale.enter();
                    Object obj = listExecQuery.get(i10);
                    try {
                        try {
                            if (obj instanceof Node) {
                                curLoadNode = loadNode(locale, (Node) obj);
                            } else {
                                curLoadNode = locale.load("<xml-fragment/>").tempCur();
                                curLoadNode.setValue(obj.toString());
                                Locale.autoTypeDocument(curLoadNode, getType(obj), null);
                                xmlObjectArr[i10] = curLoadNode.getObject();
                            }
                            xmlObjectArr[i10] = curLoadNode.getObject();
                            locale.exit();
                            curLoadNode.release();
                        } catch (XmlException e) {
                            throw new RuntimeException(e);
                        }
                    } catch (Throwable th2) {
                        locale.exit();
                        throw th2;
                    }
                }
                release();
                this._saxonImpl = null;
                return xmlObjectArr;
            }

            public void release() {
                Cur cur = this._cur;
                if (cur != null) {
                    cur.release();
                    this._cur = null;
                }
            }
        }

        static {
            if (Query.class$org$apache$xmlbeans$impl$store$Query == null) {
                Query.class$org$apache$xmlbeans$impl$store$Query = Query.class$("org.apache.xmlbeans.impl.store.Query");
            }
            $assertionsDisabled = true;
        }

        private SaxonQueryImpl(SaxonXBeansDelegate.QueryInterface queryInterface) {
            this._xqueryImpl = queryInterface;
        }

        public static Query createSaxonCompiledQuery(String str, String str2, int i10) throws Throwable {
            if (!$assertionsDisabled && (str2.startsWith(".") || str2.startsWith(".."))) {
                throw new AssertionError();
            }
            SaxonXBeansDelegate.QueryInterface queryInterfaceCreateQueryInstance = SaxonXBeansDelegate.createQueryInstance(str, str2, i10);
            if (queryInterfaceCreateQueryInstance == null) {
                return null;
            }
            return new SaxonQueryImpl(queryInterfaceCreateQueryInstance);
        }

        @Override // org.apache.xmlbeans.impl.store.Query
        public XmlCursor cursorExecute(Cur cur, XmlOptions xmlOptions) {
            return new SaxonQueryEngine(this._xqueryImpl, cur, xmlOptions).cursorExecute();
        }

        @Override // org.apache.xmlbeans.impl.store.Query
        public XmlObject[] objectExecute(Cur cur, XmlOptions xmlOptions) {
            return new SaxonQueryEngine(this._xqueryImpl, cur, xmlOptions).objectExecute();
        }
    }

    static {
        if (class$org$apache$xmlbeans$impl$store$Query == null) {
            class$org$apache$xmlbeans$impl$store$Query = class$("org.apache.xmlbeans.impl.store.Query");
        }
        $assertionsDisabled = true;
        _saxonQueryCache = new HashMap();
        _xqrlQueryCache = new HashMap();
        _xqrlAvailable = true;
        _xqrl2002QueryCache = new HashMap();
        _xqrl2002Available = true;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static synchronized String compileQuery(String str, XmlOptions xmlOptions) {
        getCompiledQuery(str, xmlOptions);
        return str;
    }

    private static Query createXqrlCompiledQuery(String str, String str2) throws Throwable {
        if (!_xqrlAvailable) {
            return null;
        }
        if (_xqrlCompileQuery == null) {
            try {
                Class<?> cls = Class.forName("org.apache.xmlbeans.impl.store.XqrlImpl");
                Class clsClass$ = class$java$lang$String;
                if (clsClass$ == null) {
                    clsClass$ = class$("java.lang.String");
                    class$java$lang$String = clsClass$;
                }
                Class clsClass$2 = class$java$lang$String;
                if (clsClass$2 == null) {
                    clsClass$2 = class$("java.lang.String");
                    class$java$lang$String = clsClass$2;
                }
                Class clsClass$3 = class$java$lang$Boolean;
                if (clsClass$3 == null) {
                    clsClass$3 = class$("java.lang.Boolean");
                    class$java$lang$Boolean = clsClass$3;
                }
                _xqrlCompileQuery = cls.getDeclaredMethod("compileQuery", clsClass$, clsClass$2, clsClass$3);
            } catch (ClassNotFoundException unused) {
                _xqrlAvailable = false;
                return null;
            } catch (Exception e) {
                _xqrlAvailable = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        try {
            return (Query) _xqrlCompileQuery.invoke(null, str, str2, new Boolean(true));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            throw new RuntimeException(cause.getMessage(), cause);
        }
    }

    public static XmlCursor cursorExecQuery(Cur cur, String str, XmlOptions xmlOptions) {
        return getCompiledQuery(str, xmlOptions).cursorExecute(cur, xmlOptions);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized Query getCompiledQuery(String str, XmlOptions xmlOptions) {
        return getCompiledQuery(str, Path.getCurrentNodeVar(xmlOptions), xmlOptions);
    }

    private static Query getXqrl2002CompiledQuery(String str, String str2) throws Throwable {
        if (_xqrl2002Available && _xqrl2002CompileQuery == null) {
            try {
                Class<?> cls = Class.forName("org.apache.xmlbeans.impl.store.Xqrl2002Impl");
                Class clsClass$ = class$java$lang$String;
                if (clsClass$ == null) {
                    clsClass$ = class$("java.lang.String");
                    class$java$lang$String = clsClass$;
                }
                Class clsClass$2 = class$java$lang$String;
                if (clsClass$2 == null) {
                    clsClass$2 = class$("java.lang.String");
                    class$java$lang$String = clsClass$2;
                }
                Class clsClass$3 = class$java$lang$Boolean;
                if (clsClass$3 == null) {
                    clsClass$3 = class$("java.lang.Boolean");
                    class$java$lang$Boolean = clsClass$3;
                }
                _xqrl2002CompileQuery = cls.getDeclaredMethod("compileQuery", clsClass$, clsClass$2, clsClass$3);
            } catch (ClassNotFoundException unused) {
                _xqrl2002Available = false;
                return null;
            } catch (Exception e) {
                _xqrl2002Available = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        try {
            return (Query) _xqrl2002CompileQuery.invoke(null, str, str2, new Boolean(true));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            throw new RuntimeException(cause.getMessage(), cause);
        }
    }

    public static XmlObject[] objectExecQuery(Cur cur, String str, XmlOptions xmlOptions) {
        return getCompiledQuery(str, xmlOptions).objectExecute(cur, xmlOptions);
    }

    public abstract XmlCursor cursorExecute(Cur cur, XmlOptions xmlOptions);

    public abstract XmlObject[] objectExecute(Cur cur, XmlOptions xmlOptions);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091 A[Catch: all -> 0x0010, TRY_ENTER, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:8:0x000a, B:9:0x000f, B:13:0x0015, B:15:0x001d, B:19:0x0029, B:21:0x002f, B:24:0x0036, B:25:0x003d, B:26:0x003e, B:29:0x0047, B:44:0x0085, B:48:0x0091, B:50:0x0097, B:53:0x009e, B:57:0x00aa, B:59:0x00b0, B:62:0x00b7, B:63:0x00be, B:32:0x0050, B:33:0x0058, B:35:0x005e, B:39:0x0072, B:38:0x0067, B:40:0x0073, B:43:0x007c, B:28:0x0044), top: B:66:0x0003, inners: #1, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized Query getCompiledQuery(String str, String str2, XmlOptions xmlOptions) {
        Integer num;
        Query query;
        try {
            if (!$assertionsDisabled && str == null) {
                throw new AssertionError();
            }
            if (xmlOptions != null && xmlOptions.hasOption(Path._forceXqrl2002ForXpathXQuery)) {
                Query query2 = (Query) _xqrl2002QueryCache.get(str);
                if (query2 != null) {
                    return query2;
                }
                Query xqrl2002CompiledQuery = getXqrl2002CompiledQuery(str, str2);
                if (xqrl2002CompiledQuery == null) {
                    throw new RuntimeException("No 2002 query engine found.");
                }
                _xqrl2002QueryCache.put(str, xqrl2002CompiledQuery);
                return xqrl2002CompiledQuery;
            }
            HashMap map = new HashMap();
            int iIntValue = 0;
            try {
                try {
                    XPath.compileXPath(str, str2, map);
                } catch (XPath.XPathCompileException unused) {
                    if (map.get(XPath._NS_BOUNDARY) != null) {
                        num = (Integer) map.get(XPath._NS_BOUNDARY);
                        iIntValue = num.intValue();
                    }
                }
                if (map.get(XPath._NS_BOUNDARY) == null) {
                    query = (Query) _xqrlQueryCache.get(str);
                    if (query == null) {
                        return query;
                    }
                    Query queryCreateXqrlCompiledQuery = createXqrlCompiledQuery(str, str2);
                    if (queryCreateXqrlCompiledQuery != null) {
                        _xqrlQueryCache.put(str, queryCreateXqrlCompiledQuery);
                        return queryCreateXqrlCompiledQuery;
                    }
                    Query query3 = (Query) _saxonQueryCache.get(str);
                    if (query3 != null) {
                        return query3;
                    }
                    Query queryCreateSaxonCompiledQuery = SaxonQueryImpl.createSaxonCompiledQuery(str, str2, iIntValue);
                    if (queryCreateSaxonCompiledQuery == null) {
                        throw new RuntimeException("No query engine found");
                    }
                    _saxonQueryCache.put(str, queryCreateSaxonCompiledQuery);
                    return queryCreateSaxonCompiledQuery;
                }
                num = (Integer) map.get(XPath._NS_BOUNDARY);
                iIntValue = num.intValue();
                query = (Query) _xqrlQueryCache.get(str);
                if (query == null) {
                }
            } catch (Throwable th2) {
                if (map.get(XPath._NS_BOUNDARY) != null) {
                    ((Integer) map.get(XPath._NS_BOUNDARY)).getClass();
                }
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }
}
