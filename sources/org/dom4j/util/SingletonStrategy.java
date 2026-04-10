package org.dom4j.util;

/* JADX INFO: loaded from: classes7.dex */
public interface SingletonStrategy {
    Object instance();

    void reset();

    void setSingletonClassName(String str);
}
