package org.apache.poi.hsmf.datatypes;

import androidx.work.WorkRequest;
import java.util.Calendar;
import java.util.TimeZone;
import org.apache.poi.util.LittleEndian;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyValue {
    protected byte[] data;
    private long flags;
    private MAPIProperty property;

    public static class LongLongPropertyValue extends PropertyValue {
        public LongLongPropertyValue(MAPIProperty mAPIProperty, long j10, byte[] bArr) {
            super(mAPIProperty, j10, bArr);
        }

        public void setValue(long j10) {
            if (this.data.length != 8) {
                this.data = new byte[8];
            }
            LittleEndian.putLong(this.data, 0, j10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: getValue()Ljava/lang/Object; */
        @Override // org.apache.poi.hsmf.datatypes.PropertyValue
        public Long getValue() {
            return Long.valueOf(LittleEndian.getLong(this.data));
        }
    }

    public static class TimePropertyValue extends PropertyValue {
        private static final long OFFSET = 11644473600000L;

        public TimePropertyValue(MAPIProperty mAPIProperty, long j10, byte[] bArr) {
            super(mAPIProperty, j10, bArr);
        }

        public void setValue(Calendar calendar) {
            if (this.data.length != 8) {
                this.data = new byte[8];
            }
            LittleEndian.putLong(this.data, 0, (calendar.getTimeInMillis() + 11644473600000L) * WorkRequest.MIN_BACKOFF_MILLIS);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: getValue()Ljava/lang/Object; */
        @Override // org.apache.poi.hsmf.datatypes.PropertyValue
        public Calendar getValue() {
            long j10 = ((LittleEndian.getLong(this.data) / 10) / 1000) - 11644473600000L;
            Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            calendar.setTimeInMillis(j10);
            return calendar;
        }
    }

    public PropertyValue(MAPIProperty mAPIProperty, long j10, byte[] bArr) {
        this.property = mAPIProperty;
        this.flags = j10;
        this.data = bArr;
    }

    public long getFlags() {
        return this.flags;
    }

    public MAPIProperty getProperty() {
        return this.property;
    }

    public Object getValue() {
        return this.data;
    }

    public void setRawValue(byte[] bArr) {
        this.data = bArr;
    }

    public String toString() {
        return this.property + " = " + getValue();
    }
}
