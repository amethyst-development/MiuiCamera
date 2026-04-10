package org.w3c.dom.css;

import org.w3c.dom.DOMException;
import org.w3c.dom.stylesheets.MediaList;

/* JADX INFO: loaded from: classes8.dex */
public interface CSSMediaRule extends CSSRule {
    void deleteRule(int i10) throws DOMException;

    CSSRuleList getCssRules();

    MediaList getMedia();

    int insertRule(String str, int i10) throws DOMException;
}
