package org.apache.xmlbeans.impl.common;

import A.C0542c0;
import org.apache.xmlbeans.SystemProperties;
import org.xml.sax.EntityResolver;

/* JADX INFO: loaded from: classes7.dex */
public class ResolverUtil {
    private static EntityResolver _entityResolver;
    static /* synthetic */ Class class$java$lang$String;

    static {
        try {
            String property = SystemProperties.getProperty("xmlbean.entityResolver");
            if (property != null) {
                _entityResolver = (EntityResolver) Class.forName(property).newInstance();
            }
        } catch (Exception unused) {
            _entityResolver = null;
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static EntityResolver getGlobalEntityResolver() {
        return _entityResolver;
    }

    public static EntityResolver resolverForCatalog(String str) throws Throwable {
        if (str == null) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("org.apache.xml.resolver.CatalogManager");
            Object objNewInstance = cls.getConstructor(null).newInstance(null);
            Class clsClass$ = class$java$lang$String;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.String");
                class$java$lang$String = clsClass$;
            }
            cls.getMethod("setCatalogFiles", clsClass$).invoke(objNewInstance, str);
            return (EntityResolver) Class.forName("org.apache.xml.resolver.tools.CatalogResolver").getConstructor(cls).newInstance(objNewInstance);
        } catch (Exception unused) {
            return null;
        }
    }
}
