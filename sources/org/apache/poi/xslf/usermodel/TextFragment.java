package org.apache.poi.xslf.usermodel;

import java.awt.Graphics2D;
import java.awt.font.TextLayout;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;

/* JADX INFO: loaded from: classes7.dex */
class TextFragment {
    final TextLayout _layout;
    final AttributedString _str;

    public TextFragment(TextLayout textLayout, AttributedString attributedString) {
        this._layout = textLayout;
        this._str = attributedString;
    }

    public void draw(Graphics2D graphics2D, double d, double d10) {
        if (this._str == null) {
            return;
        }
        double ascent = d10 + ((double) this._layout.getAscent());
        Integer num = (Integer) graphics2D.getRenderingHint(XSLFRenderingHint.TEXT_RENDERING_MODE);
        if (num == null || num.intValue() != 2) {
            graphics2D.drawString(this._str.getIterator(), (float) d, (float) ascent);
        } else {
            this._layout.draw(graphics2D, (float) d, (float) ascent);
        }
    }

    public float getHeight() {
        return (float) (Math.ceil(this._layout.getDescent()) + Math.ceil(this._layout.getAscent()) + ((double) this._layout.getLeading()));
    }

    public String getString() {
        AttributedString attributedString = this._str;
        if (attributedString == null) {
            return "";
        }
        AttributedCharacterIterator iterator = attributedString.getIterator();
        StringBuffer stringBuffer = new StringBuffer();
        for (char cFirst = iterator.first(); cFirst != 65535; cFirst = iterator.next()) {
            stringBuffer.append(cFirst);
        }
        return stringBuffer.toString();
    }

    public float getWidth() {
        return this._layout.getAdvance();
    }

    public String toString() {
        return "[" + getClass().getSimpleName() + "] " + getString();
    }
}
