package org.apache.poi.hmef;

import A.C0644w3;
import A3.H2;
import V1.A;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.hmef.attribute.MAPIAttribute;
import org.apache.poi.hmef.attribute.MAPIStringAttribute;
import org.apache.poi.hmef.attribute.TNEFAttribute;
import org.apache.poi.hmef.attribute.TNEFMAPIAttribute;
import org.apache.poi.hmef.attribute.TNEFProperty;
import org.apache.poi.hsmf.datatypes.MAPIProperty;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public final class HMEFMessage {
    public static final long HEADER_SIGNATURE = 574529400;
    private int fileId;
    private List<TNEFAttribute> messageAttributes = new ArrayList();
    private List<MAPIAttribute> mapiAttributes = new ArrayList();
    private List<Attachment> attachments = new ArrayList();

    public HMEFMessage(InputStream inputStream) throws IOException {
        long j10 = LittleEndian.readInt(inputStream);
        if (j10 != HEADER_SIGNATURE) {
            throw new IllegalArgumentException(A.c(j10, "TNEF signature not detected in file, expected 574529400 but got "));
        }
        this.fileId = LittleEndian.readUShort(inputStream);
        process(inputStream, 0);
    }

    private String getString(MAPIProperty mAPIProperty) {
        return MAPIStringAttribute.getAsString(getMessageMAPIAttribute(mAPIProperty));
    }

    private void process(InputStream inputStream, int i10) throws IOException {
        int i11 = inputStream.read();
        if (i11 == -1) {
            return;
        }
        TNEFAttribute tNEFAttributeCreate = TNEFAttribute.create(inputStream);
        if (i11 == 1) {
            this.messageAttributes.add(tNEFAttributeCreate);
            if (tNEFAttributeCreate instanceof TNEFMAPIAttribute) {
                this.mapiAttributes.addAll(((TNEFMAPIAttribute) tNEFAttributeCreate).getMAPIAttributes());
            }
        } else {
            if (i11 != 2) {
                throw new IllegalStateException(C0644w3.i("Unhandled level ", i11));
            }
            if (this.attachments.size() == 0 || tNEFAttributeCreate.getProperty() == TNEFProperty.ID_ATTACHRENDERDATA) {
                this.attachments.add(new Attachment());
            }
            ((Attachment) H2.g(1, this.attachments)).addAttribute(tNEFAttributeCreate);
        }
        process(inputStream, i11);
    }

    public List<Attachment> getAttachments() {
        return this.attachments;
    }

    public String getBody() {
        return getString(MAPIProperty.RTF_COMPRESSED);
    }

    public TNEFAttribute getMessageAttribute(TNEFProperty tNEFProperty) {
        for (TNEFAttribute tNEFAttribute : this.messageAttributes) {
            if (tNEFAttribute.getProperty() == tNEFProperty) {
                return tNEFAttribute;
            }
        }
        return null;
    }

    public List<TNEFAttribute> getMessageAttributes() {
        return this.messageAttributes;
    }

    public MAPIAttribute getMessageMAPIAttribute(MAPIProperty mAPIProperty) {
        for (MAPIAttribute mAPIAttribute : this.mapiAttributes) {
            if (mAPIAttribute.getProperty() == mAPIProperty) {
                return mAPIAttribute;
            }
        }
        return null;
    }

    public List<MAPIAttribute> getMessageMAPIAttributes() {
        return this.mapiAttributes;
    }

    public String getSubject() {
        return getString(MAPIProperty.CONVERSATION_TOPIC);
    }
}
