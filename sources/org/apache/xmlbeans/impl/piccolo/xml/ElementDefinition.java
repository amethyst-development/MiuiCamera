package org.apache.xmlbeans.impl.piccolo.xml;

import Mf.f;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlbeans.impl.piccolo.util.DuplicateKeyException;
import org.apache.xmlbeans.impl.piccolo.util.IndexedObject;
import org.apache.xmlbeans.impl.piccolo.util.IndexedObjectImpl;

/* JADX INFO: loaded from: classes7.dex */
public final class ElementDefinition {
    Map attributeMap;
    AttributeDefinition[] attributes;
    String name;
    int size;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ElementDefinition() {
        this(null);
    }

    public final void addAttribute(AttributeDefinition attributeDefinition) throws DuplicateKeyException {
        Object objPut = this.attributeMap.put(attributeDefinition.getQName(), new IndexedObjectImpl(this.size, attributeDefinition));
        if (objPut != null) {
            this.attributeMap.put(attributeDefinition.getQName(), objPut);
            StringBuffer stringBuffer = new StringBuffer("attribute '");
            stringBuffer.append(attributeDefinition.getQName());
            stringBuffer.append("' is already defined for element '");
            throw new DuplicateKeyException(f.f(stringBuffer, this.name, "'."));
        }
        int i10 = this.size;
        AttributeDefinition[] attributeDefinitionArr = this.attributes;
        if (i10 >= attributeDefinitionArr.length) {
            AttributeDefinition[] attributeDefinitionArr2 = new AttributeDefinition[i10 * 2];
            System.arraycopy(attributeDefinitionArr, 0, attributeDefinitionArr2, 0, i10);
            this.attributes = attributeDefinitionArr2;
        }
        AttributeDefinition[] attributeDefinitionArr3 = this.attributes;
        int i11 = this.size;
        this.size = i11 + 1;
        attributeDefinitionArr3[i11] = attributeDefinition;
    }

    public final AttributeDefinition getAttribute(int i10) {
        return this.attributes[i10];
    }

    public final int getAttributeCount() {
        return this.size;
    }

    public final AttributeDefinition[] getAttributes() {
        return this.attributes;
    }

    public final IndexedObject getIndexedAttribute(String str) {
        return (IndexedObject) this.attributeMap.get(str);
    }

    public final String getName() {
        return this.name;
    }

    public final void setName(String str) {
        this.name = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ElementDefinition(String str) {
        this.size = 0;
        this.name = str;
        this.attributes = new AttributeDefinition[4];
        this.attributeMap = new HashMap();
        this.size = 0;
    }
}
