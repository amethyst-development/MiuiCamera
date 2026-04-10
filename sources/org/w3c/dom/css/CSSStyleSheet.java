package org.w3c.dom.css;

import org.w3c.dom.DOMException;
import org.w3c.dom.stylesheets.StyleSheet;

/* JADX INFO: loaded from: classes8.dex */
public interface CSSStyleSheet extends StyleSheet {
    void deleteRule(int i10) throws DOMException;

    CSSRuleList getCssRules();

    CSSRule getOwnerRule();

    int insertRule(String str, int i10) throws DOMException;
}
