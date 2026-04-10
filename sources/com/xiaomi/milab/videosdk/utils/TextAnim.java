package com.xiaomi.milab.videosdk.utils;

import A.Q;
import android.graphics.Point;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class TextAnim {
    public ArrayList<Anim> animList;
    public long duration;
    public int height;
    public int width;

    public class Anim {
        public String alpha;
        public boolean bold;
        public String color;
        public List<Cue> cues;
        public String evaporate;
        public boolean isChangeSize;
        public float letterSpacing;
        public List<Point> pathList;
        public float posX;
        public float posY;
        public String rotate;
        public String scale;
        public float skewX;
        public String text;
        public float textSize;
        public boolean thrutext;
        public String transX;
        public String transY;
        public int type;
        public boolean underline;

        public Anim() {
        }
    }

    public class Cue {
        public long end;
        public String evaporate;
        public long index;
        public boolean isChangeSize;
        public long start;
        public String text;
        public int type;

        public Cue() {
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Cue{index=");
            sb2.append(this.index);
            sb2.append(", start=");
            sb2.append(this.start);
            sb2.append(", end=");
            sb2.append(this.end);
            sb2.append(", text='");
            sb2.append(this.text);
            sb2.append("', type=");
            sb2.append(this.type);
            sb2.append(", evaporate='");
            sb2.append(this.evaporate);
            sb2.append("', isChangeSize=");
            return Q.g(sb2, this.isChangeSize, '}');
        }
    }

    public enum Type {
        OTHER(-1),
        TEXT(0),
        LINE(1),
        PATH(2),
        PNG(3),
        CUE(4);

        private int value;

        Type(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public static Type valueOf(int i10) {
            return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? OTHER : CUE : PNG : PATH : LINE : TEXT;
        }
    }
}
