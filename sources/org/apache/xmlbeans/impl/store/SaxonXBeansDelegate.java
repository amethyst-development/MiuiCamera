package org.apache.xmlbeans.impl.store;

import A.C0542c0;
import java.lang.reflect.Constructor;
import java.util.List;
import java.util.Map;
import org.apache.xmlbeans.impl.common.XPath;

/* JADX INFO: loaded from: classes7.dex */
public final class SaxonXBeansDelegate {
    private static Constructor _constructor = null;
    protected static boolean _saxonAvailable = true;
    private static Constructor _xqConstructor;
    static /* synthetic */ Class class$java$lang$Integer;
    static /* synthetic */ Class class$java$lang$String;
    static /* synthetic */ Class class$java$util$Map;

    public interface QueryInterface {
        List execQuery(Object obj, Map map);
    }

    public interface SelectPathInterface {
        List selectPath(Object obj);
    }

    private SaxonXBeansDelegate() {
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static SelectPathInterface createInstance(String str, String str2, Map map) throws Throwable {
        if (_saxonAvailable && _constructor == null) {
            init();
        }
        if (_constructor == null) {
            return null;
        }
        try {
            Object obj = map.get(XPath._DEFAULT_ELT_NS);
            if (obj != null) {
                map.remove(XPath._DEFAULT_ELT_NS);
            }
            return (SelectPathInterface) _constructor.newInstance(str, str2, map, (String) obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static QueryInterface createQueryInstance(String str, String str2, int i10) throws Throwable {
        if (_saxonAvailable && _xqConstructor == null) {
            init();
        }
        Constructor constructor = _xqConstructor;
        if (constructor == null) {
            return null;
        }
        try {
            return (QueryInterface) constructor.newInstance(str, str2, new Integer(i10));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void init() throws Throwable {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("org.apache.xmlbeans.impl.xpath.saxon.XBeansXPath");
            try {
                cls2 = Class.forName("org.apache.xmlbeans.impl.xquery.saxon.XBeansXQuery");
            } catch (ClassNotFoundException unused) {
                _saxonAvailable = false;
            } catch (NoClassDefFoundError unused2) {
                _saxonAvailable = false;
            }
        } catch (ClassNotFoundException unused3) {
            cls = null;
        } catch (NoClassDefFoundError unused4) {
            cls = null;
        }
        if (_saxonAvailable) {
            try {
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
                Class clsClass$3 = class$java$util$Map;
                if (clsClass$3 == null) {
                    clsClass$3 = class$("java.util.Map");
                    class$java$util$Map = clsClass$3;
                }
                Class clsClass$4 = class$java$lang$String;
                if (clsClass$4 == null) {
                    clsClass$4 = class$("java.lang.String");
                    class$java$lang$String = clsClass$4;
                }
                _constructor = cls.getConstructor(clsClass$, clsClass$2, clsClass$3, clsClass$4);
                Class clsClass$5 = class$java$lang$String;
                if (clsClass$5 == null) {
                    clsClass$5 = class$("java.lang.String");
                    class$java$lang$String = clsClass$5;
                }
                Class clsClass$6 = class$java$lang$String;
                if (clsClass$6 == null) {
                    clsClass$6 = class$("java.lang.String");
                    class$java$lang$String = clsClass$6;
                }
                Class clsClass$7 = class$java$lang$Integer;
                if (clsClass$7 == null) {
                    clsClass$7 = class$("java.lang.Integer");
                    class$java$lang$Integer = clsClass$7;
                }
                _xqConstructor = cls2.getConstructor(clsClass$5, clsClass$6, clsClass$7);
            } catch (Exception e) {
                _saxonAvailable = false;
                throw new RuntimeException(e);
            }
        }
    }
}
