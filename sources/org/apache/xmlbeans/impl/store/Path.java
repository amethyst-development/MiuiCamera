package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ConcurrentModificationException;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDate;
import org.apache.xmlbeans.XmlDecimal;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInteger;
import org.apache.xmlbeans.XmlLong;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.impl.common.XPath;
import org.apache.xmlbeans.impl.store.DomImpl;
import org.apache.xmlbeans.impl.store.SaxonXBeansDelegate;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Path {
    private static final int USE_SAXON = 4;
    private static final int USE_XBEAN = 1;
    private static final int USE_XQRL = 2;
    private static final int USE_XQRL2002 = 8;
    public static String _forceXqrl2002ForXpathXQuery = "use xqrl-2002 for xpath";
    public static String _useXbeanForXpath = "use xbean for xpath";
    public static String _useXqrlForXpath = "use xqrl for xpath";
    private static Method _xqrl2002CompilePath;
    private static Method _xqrlCompilePath;
    static /* synthetic */ Class class$java$lang$Boolean;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$store$Path;
    protected final String _pathKey;
    private static Map _xbeanPathCache = new HashMap();
    private static Map _xqrlPathCache = new HashMap();
    private static Map _xqrl2002PathCache = new HashMap();
    private static boolean _xqrlAvailable = true;
    private static boolean _xqrl2002Available = true;

    public interface PathEngine {
        boolean next(Cur cur);

        void release();
    }

    public static final class SaxonPathImpl extends Path {
        static final /* synthetic */ boolean $assertionsDisabled;
        private SaxonXBeansDelegate.SelectPathInterface _xpathImpl;

        public static class SaxonPathEngine extends XPath.ExecutionContext implements PathEngine {
            static final /* synthetic */ boolean $assertionsDisabled;
            private Cur _cur;
            private boolean _firstCall = true;
            private SaxonXBeansDelegate.SelectPathInterface _saxonXpathImpl;
            private long _version;

            static {
                if (Path.class$org$apache$xmlbeans$impl$store$Path == null) {
                    Path.class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path");
                }
                $assertionsDisabled = true;
            }

            public SaxonPathEngine(SaxonXBeansDelegate.SelectPathInterface selectPathInterface, Cur cur) {
                this._saxonXpathImpl = selectPathInterface;
                this._version = cur._locale.version();
                this._cur = cur.weakCur(this);
            }

            private SchemaType getType(Object obj) {
                return obj instanceof Integer ? XmlInteger.type : obj instanceof Double ? XmlDouble.type : obj instanceof Long ? XmlLong.type : obj instanceof Float ? XmlFloat.type : obj instanceof BigDecimal ? XmlDecimal.type : obj instanceof Boolean ? XmlBoolean.type : obj instanceof String ? XmlString.type : obj instanceof Date ? XmlDate.type : XmlAnySimpleType.type;
            }

            @Override // org.apache.xmlbeans.impl.store.Path.PathEngine
            public boolean next(Cur cur) {
                Cur curTempCur;
                if (!this._firstCall) {
                    return false;
                }
                this._firstCall = false;
                Cur cur2 = this._cur;
                if (cur2 != null && this._version != cur2._locale.version()) {
                    throw new ConcurrentModificationException("Document changed during select");
                }
                List listSelectPath = this._saxonXpathImpl.selectPath(this._cur.getDom());
                for (int i10 = 0; i10 < listSelectPath.size(); i10++) {
                    Object obj = listSelectPath.get(i10);
                    if (!(obj instanceof Node)) {
                        String string = listSelectPath.get(i10).toString();
                        try {
                            curTempCur = cur._locale.load("<xml-fragment/>").tempCur();
                            curTempCur.setValue(string);
                            Locale.autoTypeDocument(curTempCur, getType(obj), null);
                            curTempCur.next();
                        } catch (Exception e) {
                            throw new RuntimeException(e);
                        }
                    } else {
                        if (!$assertionsDisabled && !(obj instanceof DomImpl.Dom)) {
                            throw new AssertionError("New object created in XPATH!");
                        }
                        curTempCur = ((DomImpl.Dom) obj).tempCur();
                    }
                    cur.addToSelection(curTempCur);
                    curTempCur.release();
                }
                release();
                this._saxonXpathImpl = null;
                return true;
            }

            @Override // org.apache.xmlbeans.impl.store.Path.PathEngine
            public void release() {
                Cur cur = this._cur;
                if (cur != null) {
                    cur.release();
                    this._cur = null;
                }
            }
        }

        static {
            if (Path.class$org$apache$xmlbeans$impl$store$Path == null) {
                Path.class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path");
            }
            $assertionsDisabled = true;
        }

        private SaxonPathImpl(SaxonXBeansDelegate.SelectPathInterface selectPathInterface, String str) {
            super(str);
            this._xpathImpl = selectPathInterface;
        }

        public static Path create(String str, String str2, Map map) throws Throwable {
            if (!$assertionsDisabled && str2.startsWith("$")) {
                throw new AssertionError();
            }
            SaxonXBeansDelegate.SelectPathInterface selectPathInterfaceCreateInstance = SaxonXBeansDelegate.createInstance(str, str2, map);
            if (selectPathInterfaceCreateInstance == null) {
                return null;
            }
            return new SaxonPathImpl(selectPathInterfaceCreateInstance, str);
        }

        @Override // org.apache.xmlbeans.impl.store.Path
        public PathEngine execute(Cur cur, XmlOptions xmlOptions) {
            return new SaxonPathEngine(this._xpathImpl, cur);
        }
    }

    public static final class XbeanPath extends Path {
        private final XPath _compiledPath;
        private final String _currentVar;
        public Map namespaces;

        private XbeanPath(String str, String str2, XPath xPath) {
            super(str);
            this._currentVar = str2;
            this._compiledPath = xPath;
        }

        public static Path create(String str, String str2, Map map) {
            try {
                return new XbeanPath(str, str2, XPath.compileXPath(str, str2, map));
            } catch (XPath.XPathCompileException unused) {
                return null;
            }
        }

        @Override // org.apache.xmlbeans.impl.store.Path
        public PathEngine execute(Cur cur, XmlOptions xmlOptions) {
            return (!cur.isContainer() || this._compiledPath.sawDeepDot()) ? Path.getCompiledPath(this._pathKey, 6, this._currentVar).execute(cur, xmlOptions) : new XbeanPathEngine(this._compiledPath, cur);
        }
    }

    public static final class XbeanPathEngine extends XPath.ExecutionContext implements PathEngine {
        static final /* synthetic */ boolean $assertionsDisabled;
        private Cur _cur;
        private final long _version;

        static {
            if (Path.class$org$apache$xmlbeans$impl$store$Path == null) {
                Path.class$org$apache$xmlbeans$impl$store$Path = Path.class$("org.apache.xmlbeans.impl.store.Path");
            }
            $assertionsDisabled = true;
        }

        public XbeanPathEngine(XPath xPath, Cur cur) {
            if (!$assertionsDisabled && !cur.isContainer()) {
                throw new AssertionError();
            }
            this._version = cur._locale.version();
            Cur curWeakCur = cur.weakCur(this);
            this._cur = curWeakCur;
            curWeakCur.push();
            init(xPath);
            int iStart = start();
            if ((iStart & 1) != 0) {
                cur.addToSelection();
            }
            doAttrs(iStart, cur);
            if ((iStart & 2) == 0 || !Locale.toFirstChildElement(this._cur)) {
                release();
            }
        }

        private void advance(Cur cur) {
            if (!$assertionsDisabled && this._cur == null) {
                throw new AssertionError();
            }
            if (this._cur.isFinish()) {
                if (this._cur.isAtEndOfLastPush()) {
                    release();
                    return;
                } else {
                    end();
                    this._cur.next();
                    return;
                }
            }
            if (!this._cur.isElem()) {
                do {
                    this._cur.next();
                } while (!this._cur.isContainerOrFinish());
                return;
            }
            int iElement = element(this._cur.getName());
            if ((iElement & 1) != 0) {
                cur.addToSelection(this._cur);
            }
            doAttrs(iElement, cur);
            if ((iElement & 2) == 0 || !Locale.toFirstChildElement(this._cur)) {
                end();
                this._cur.skip();
            }
        }

        private void doAttrs(int i10, Cur cur) {
            if (!$assertionsDisabled && !this._cur.isContainer()) {
                throw new AssertionError();
            }
            if ((i10 & 4) == 0 || !this._cur.toFirstAttr()) {
                return;
            }
            do {
                if (attr(this._cur.getName())) {
                    cur.addToSelection(this._cur);
                }
            } while (this._cur.toNextAttr());
            this._cur.toParent();
        }

        @Override // org.apache.xmlbeans.impl.store.Path.PathEngine
        public boolean next(Cur cur) {
            Cur cur2 = this._cur;
            if (cur2 != null && this._version != cur2._locale.version()) {
                throw new ConcurrentModificationException("Document changed during select");
            }
            int iSelectionCount = cur.selectionCount();
            while (this._cur != null) {
                advance(cur);
                if (iSelectionCount != cur.selectionCount()) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.apache.xmlbeans.impl.store.Path.PathEngine
        public void release() {
            Cur cur = this._cur;
            if (cur != null) {
                cur.release();
                this._cur = null;
            }
        }
    }

    public Path(String str) {
        this._pathKey = str;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static synchronized String compilePath(String str, XmlOptions xmlOptions) {
        return getCompiledPath(str, xmlOptions)._pathKey;
    }

    private static Path createXqrl2002CompiledPath(String str, String str2) throws Throwable {
        if (!_xqrl2002Available) {
            return null;
        }
        if (_xqrl2002CompilePath == null) {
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
                _xqrl2002CompilePath = cls.getDeclaredMethod("compilePath", clsClass$, clsClass$2, clsClass$3);
            } catch (ClassNotFoundException unused) {
                _xqrl2002Available = false;
                return null;
            } catch (Exception e) {
                _xqrl2002Available = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        try {
            return (Path) _xqrl2002CompilePath.invoke(null, str, str2, new Boolean(true));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            throw new RuntimeException(cause.getMessage(), cause);
        }
    }

    private static Path createXqrlCompiledPath(String str, String str2) throws Throwable {
        if (!_xqrlAvailable) {
            return null;
        }
        if (_xqrlCompilePath == null) {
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
                _xqrlCompilePath = cls.getDeclaredMethod("compilePath", clsClass$, clsClass$2, clsClass$3);
            } catch (ClassNotFoundException unused) {
                _xqrlAvailable = false;
                return null;
            } catch (Exception e) {
                _xqrlAvailable = false;
                throw new RuntimeException(e.getMessage(), e);
            }
        }
        try {
            return (Path) _xqrlCompilePath.invoke(null, str, str2, new Boolean(true));
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2.getMessage(), e2);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            throw new RuntimeException(cause.getMessage(), cause);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Path getCompiledPath(String str, XmlOptions xmlOptions) {
        XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
        return getCompiledPath(str, xmlOptionsMaskNull.hasOption(_useXqrlForXpath) ? 2 : xmlOptionsMaskNull.hasOption(_useXbeanForXpath) ? 1 : xmlOptionsMaskNull.hasOption(_forceXqrl2002ForXpathXQuery) ? 8 : 7, getCurrentNodeVar(xmlOptionsMaskNull));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x001a A[Catch: all -> 0x000b, TryCatch #0 {, blocks: (B:5:0x0005, B:9:0x000d, B:10:0x0010, B:14:0x0026, B:13:0x001a), top: B:20:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static synchronized Path getCompiledPathSaxon(String str, String str2, Map map) {
        int iIntValue;
        if (map == null) {
            map = new HashMap();
            try {
                XPath.compileXPath(str, str2, map);
            } catch (XPath.XPathCompileException unused) {
            }
            iIntValue = map.get(XPath._NS_BOUNDARY) != null ? 0 : ((Integer) map.get(XPath._NS_BOUNDARY)).intValue();
            map.remove(XPath._NS_BOUNDARY);
        } else {
            XPath.compileXPath(str, str2, map);
            if (map.get(XPath._NS_BOUNDARY) != null) {
            }
            map.remove(XPath._NS_BOUNDARY);
        }
        return SaxonPathImpl.create(str.substring(iIntValue), str2, map);
    }

    private static synchronized Path getCompiledPathXbean(String str, String str2, Map map) {
        Path pathCreate;
        pathCreate = XbeanPath.create(str, str2, map);
        if (pathCreate != null) {
            _xbeanPathCache.put(pathCreate._pathKey, pathCreate);
        }
        return pathCreate;
    }

    private static synchronized Path getCompiledPathXqrl(String str, String str2) {
        Path pathCreateXqrlCompiledPath;
        pathCreateXqrlCompiledPath = createXqrlCompiledPath(str, str2);
        if (pathCreateXqrlCompiledPath != null) {
            _xqrlPathCache.put(pathCreateXqrlCompiledPath._pathKey, pathCreateXqrlCompiledPath);
        }
        return pathCreateXqrlCompiledPath;
    }

    private static synchronized Path getCompiledPathXqrl2002(String str, String str2) {
        Path pathCreateXqrl2002CompiledPath;
        pathCreateXqrl2002CompiledPath = createXqrl2002CompiledPath(str, str2);
        if (pathCreateXqrl2002CompiledPath != null) {
            _xqrl2002PathCache.put(pathCreateXqrl2002CompiledPath._pathKey, pathCreateXqrl2002CompiledPath);
        }
        return pathCreateXqrl2002CompiledPath;
    }

    public static String getCurrentNodeVar(XmlOptions xmlOptions) {
        XmlOptions xmlOptionsMaskNull = XmlOptions.maskNull(xmlOptions);
        if (!xmlOptionsMaskNull.hasOption(XmlOptions.XQUERY_CURRENT_NODE_VAR)) {
            return "this";
        }
        String str = (String) xmlOptionsMaskNull.get(XmlOptions.XQUERY_CURRENT_NODE_VAR);
        if (str.startsWith("$")) {
            throw new IllegalArgumentException("Omit the '$' prefix for the current node variable");
        }
        return str;
    }

    public abstract PathEngine execute(Cur cur, XmlOptions xmlOptions);

    public static synchronized Path getCompiledPath(String str, int i10, String str2) {
        HashMap map;
        int i11 = i10 & 4;
        if (i11 != 0) {
            try {
                map = new HashMap();
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            map = null;
        }
        int i12 = i10 & 1;
        Path compiledPathXqrl2002 = i12 != 0 ? (Path) _xbeanPathCache.get(str) : null;
        if (compiledPathXqrl2002 == null && (i10 & 2) != 0) {
            compiledPathXqrl2002 = (Path) _xqrlPathCache.get(str);
        }
        if (compiledPathXqrl2002 == null && (i10 & 8) != 0) {
            compiledPathXqrl2002 = (Path) _xqrl2002PathCache.get(str);
        }
        if (compiledPathXqrl2002 != null) {
            return compiledPathXqrl2002;
        }
        if (i12 != 0) {
            compiledPathXqrl2002 = getCompiledPathXbean(str, str2, map);
        }
        if (compiledPathXqrl2002 == null && (i10 & 2) != 0) {
            compiledPathXqrl2002 = getCompiledPathXqrl(str, str2);
        }
        if (compiledPathXqrl2002 == null && i11 != 0) {
            compiledPathXqrl2002 = getCompiledPathSaxon(str, str2, map);
        }
        if (compiledPathXqrl2002 == null && (i10 & 8) != 0) {
            compiledPathXqrl2002 = getCompiledPathXqrl2002(str, str2);
        }
        if (compiledPathXqrl2002 != null) {
            return compiledPathXqrl2002;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (i12 != 0) {
            stringBuffer.append(" Trying XBeans path engine...");
        }
        if ((i10 & 2) != 0) {
            stringBuffer.append(" Trying XQRL...");
        }
        if (i11 != 0) {
            stringBuffer.append(" Trying Saxon...");
        }
        if ((i10 & 8) != 0) {
            stringBuffer.append(" Trying XQRL2002...");
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(stringBuffer.toString());
        stringBuffer2.append(" FAILED on ");
        stringBuffer2.append(str);
        throw new RuntimeException(stringBuffer2.toString());
    }
}
