package org.apache.poi.ddf;

import androidx.constraintlayout.core.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.util.HexDump;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractEscherOptRecord extends EscherRecord {
    protected List<EscherProperty> properties = new ArrayList();

    private int getPropertiesSize() {
        Iterator<EscherProperty> it = this.properties.iterator();
        int propertySize = 0;
        while (it.hasNext()) {
            propertySize += it.next().getPropertySize();
        }
        return propertySize;
    }

    public void addEscherProperty(EscherProperty escherProperty) {
        this.properties.add(escherProperty);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        short instance = EscherRecord.readInstance(bArr, i10);
        this.properties = new EscherPropertyFactory().createProperties(bArr, i10 + 8, instance);
        return header + 8;
    }

    public List<EscherProperty> getEscherProperties() {
        return this.properties;
    }

    public EscherProperty getEscherProperty(int i10) {
        return this.properties.get(i10);
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int getRecordSize() {
        return getPropertiesSize() + 8;
    }

    public <T extends EscherProperty> T lookup(int i10) {
        Iterator<EscherProperty> it = this.properties.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getPropertyNumber() == i10) {
                return t10;
            }
        }
        return null;
    }

    public void removeEscherProperty(int i10) {
        Iterator<EscherProperty> it = getEscherProperties().iterator();
        while (it.hasNext()) {
            if (it.next().getPropertyNumber() == i10) {
                it.remove();
            }
        }
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, getPropertiesSize());
        int iSerializeComplexPart = i10 + 8;
        Iterator<EscherProperty> it = this.properties.iterator();
        while (it.hasNext()) {
            iSerializeComplexPart += it.next().serializeSimplePart(bArr, iSerializeComplexPart);
        }
        Iterator<EscherProperty> it2 = this.properties.iterator();
        while (it2.hasNext()) {
            iSerializeComplexPart += it2.next().serializeComplexPart(bArr, iSerializeComplexPart);
        }
        int i11 = iSerializeComplexPart - i10;
        escherSerializationListener.afterRecordSerialize(iSerializeComplexPart, getRecordId(), i11, this);
        return i11;
    }

    public void setEscherProperty(EscherProperty escherProperty) {
        Iterator<EscherProperty> it = this.properties.iterator();
        while (it.hasNext()) {
            if (it.next().getId() == escherProperty.getId()) {
                it.remove();
            }
        }
        this.properties.add(escherProperty);
        sortProperties();
    }

    public void sortProperties() {
        Collections.sort(this.properties, new Comparator<EscherProperty>() { // from class: org.apache.poi.ddf.AbstractEscherOptRecord.1
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
            @Override // java.util.Comparator
            public int compare(EscherProperty escherProperty, EscherProperty escherProperty2) {
                short propertyNumber = escherProperty.getPropertyNumber();
                short propertyNumber2 = escherProperty2.getPropertyNumber();
                if (propertyNumber < propertyNumber2) {
                    return -1;
                }
                return propertyNumber == propertyNumber2 ? 0 : 1;
            }
        });
    }

    public String toString() {
        String property = System.getProperty("line.separator");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getName());
        sb2.append(":");
        sb2.append(property);
        sb2.append("  isContainer: ");
        sb2.append(isContainerRecord());
        sb2.append(property);
        sb2.append("  version: 0x");
        sb2.append(HexDump.toHex(getVersion()));
        sb2.append(property);
        sb2.append("  instance: 0x");
        sb2.append(HexDump.toHex(getInstance()));
        sb2.append(property);
        sb2.append("  recordId: 0x");
        sb2.append(HexDump.toHex(getRecordId()));
        sb2.append(property);
        sb2.append("  numchildren: ");
        sb2.append(getChildRecords().size());
        sb2.append(property);
        sb2.append("  properties:");
        sb2.append(property);
        Iterator<EscherProperty> it = this.properties.iterator();
        while (it.hasNext()) {
            sb2.append("    " + it.next().toString() + property);
        }
        return sb2.toString();
    }

    @Override // org.apache.poi.ddf.EscherRecord
    public String toXml(String str) {
        StringBuilder sbG = a.g(str);
        sbG.append(formatXmlRecordHeader(getClass().getSimpleName(), HexDump.toHex(getRecordId()), HexDump.toHex(getVersion()), HexDump.toHex(getInstance())));
        Iterator<EscherProperty> it = getEscherProperties().iterator();
        while (it.hasNext()) {
            sbG.append(it.next().toXml(str + "\t"));
        }
        sbG.append(str);
        sbG.append("</");
        sbG.append(getClass().getSimpleName());
        sbG.append(">\n");
        return sbG.toString();
    }
}
