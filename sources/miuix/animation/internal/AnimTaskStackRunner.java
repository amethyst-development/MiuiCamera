package miuix.animation.internal;

import A.Q;
import V1.A;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.IAnimTarget;
import miuix.animation.ValueTarget;
import miuix.animation.base.AnimConfig;
import miuix.animation.base.AnimSpecialConfig;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.ColorProperty;
import miuix.animation.property.FloatProperty;
import miuix.animation.property.ViewPropertyExt;
import miuix.animation.styles.ForegroundColorStyle;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
class AnimTaskStackRunner {
    static int INIT_RESULT_CODE_FAILED = 1;
    static int INIT_RESULT_CODE_SUCCESS = 0;
    static int INIT_RESULT_CODE_VALUE_INVALID = 2;
    private static final String SECTION_TAG = "Folme.TaskRunner_doFrame";
    static final ThreadLocal<AnimData> animDataLocal = new ThreadLocal<>();
    static final ThreadLocal<List<UpdateInfo>> tempTaskUpdateList = new ThreadLocal<List<UpdateInfo>>() { // from class: miuix.animation.internal.AnimTaskStackRunner.1
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: initialValue()Ljava/lang/Object; */
        @Override // java.lang.ThreadLocal
        @Nullable
        public List<UpdateInfo> initialValue() {
            return new ArrayList();
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:114:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x032c A[Catch: Exception -> 0x02cd, TRY_LEAVE, TryCatch #1 {Exception -> 0x02cd, blocks: (B:121:0x02b5, B:123:0x02bc, B:125:0x02c6, B:128:0x02d2, B:130:0x02d8, B:131:0x02db, B:133:0x02e1, B:139:0x0325, B:141:0x032c), top: B:172:0x02b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x025a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0251  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void doAnimationFrame(AnimTask animTask, long j10, long j11, int i10, double d, boolean z4) {
        AnimData animData;
        AnimScheduler animScheduler;
        List<UpdateInfo> list;
        AnimTask animTask2;
        String str;
        AnimTask animTask3;
        AnimStats animStats;
        TransitionInfo transitionInfo;
        IAnimTarget iAnimTarget;
        boolean zIsNeedSetup;
        int i11;
        int i12;
        boolean z7;
        int i13;
        int i14;
        AnimScheduler animScheduler2;
        String str2;
        AnimTask animTask4;
        String str3;
        UpdateInfo updateInfo;
        int i15;
        IAnimTarget iAnimTarget2;
        String str4;
        TransitionInfo transitionInfo2;
        String str5;
        AnimStats animStats2;
        String str6;
        String str7;
        boolean z10;
        AnimScheduler animScheduler3;
        String str8;
        boolean z11;
        String str9;
        String str10;
        AnimStats animStats3;
        AnimTask animTask5;
        boolean z12;
        AnimTask animTask6 = animTask;
        AnimScheduler animScheduler4 = animTask6.scheduler;
        if (animScheduler4 != null) {
            animData = (AnimData) CommonUtils.getLocal(animScheduler4.mEngine.getObjPool(), animDataLocal, AnimData.class);
        } else {
            ThreadLocal<AnimData> threadLocal = animDataLocal;
            AnimData animData2 = threadLocal.get();
            if (animData2 == null) {
                animData2 = new AnimData();
                threadLocal.set(animData2);
            }
            animData = animData2;
        }
        boolean z13 = LogUtils.isLogDetailEnable() || LogUtils.isLogFrameEnable();
        animData.logEnabled = z13;
        if (z13) {
            Trace.beginSection("Folme.TaskRunner_doFrame " + Thread.currentThread().getId());
        }
        List<UpdateInfo> list2 = tempTaskUpdateList.get();
        boolean z14 = animData.logEnabled;
        String str11 = CommonUtils.TAG;
        if (z14) {
            LogUtils.logThread(CommonUtils.TAG, "↓---- TaskRunner.run start");
        }
        int i16 = 0;
        while (animTask6 != null) {
            AnimTask animTaskRemove = animTask6.remove();
            int i17 = i16 + 1;
            try {
                animStats = animTask6.animStats;
                transitionInfo = animTask6.info;
                iAnimTarget = transitionInfo.target;
                animStats.prepareOnFrameStart();
                zIsNeedSetup = animStats.isNeedSetup();
                int animCount = animTask6.getAnimCount();
                list2.clear();
                list2.addAll(transitionInfo.updateList);
                int i18 = animTask6.startPos;
                i11 = i18 + animCount;
                i12 = i18;
                z7 = false;
            } catch (Exception e) {
                e = e;
                animScheduler = animScheduler4;
                list = list2;
            }
            while (i12 < i11) {
                UpdateInfo updateInfo2 = list2.get(i12);
                if (updateInfo2 == null) {
                    animTask5 = animTask6;
                    animScheduler = animScheduler4;
                    list = list2;
                    i15 = i12;
                    i14 = i11;
                    transitionInfo2 = transitionInfo;
                    iAnimTarget2 = iAnimTarget;
                    animTask2 = animTaskRemove;
                    animStats3 = animStats;
                    str = str11;
                } else {
                    list = list2;
                    if (animData.logEnabled) {
                        try {
                            StringBuilder sb2 = new StringBuilder();
                            i13 = i12;
                            sb2.append("------ data-start: info.id=");
                            sb2.append(transitionInfo.f24401id);
                            sb2.append(" startImmediately=");
                            sb2.append(transitionInfo.config.startImmediately);
                            i14 = i11;
                            sb2.append(", p='" + updateInfo2.property.getName() + "'");
                            sb2.append(" update.op=");
                            sb2.append((int) updateInfo2.animInfo.op);
                            sb2.append(", ");
                            sb2.append(animStats);
                            LogUtils.logThread(str11, sb2.toString());
                        } catch (Exception e2) {
                            e = e2;
                            animScheduler = animScheduler4;
                            animTask2 = animTaskRemove;
                            str = str11;
                            StringBuilder sb3 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                            animTask3 = animTask2;
                            sb3.append(animTask3);
                            sb3.append(" failed: ");
                            sb3.append(Log.getStackTraceString(e));
                            LogUtils.logThread(str, sb3.toString());
                            animTask6 = animTask3;
                            str11 = str;
                            i16 = i17;
                            list2 = list;
                            animScheduler4 = animScheduler;
                        }
                    } else {
                        i13 = i12;
                        i14 = i11;
                    }
                    AnimSpecialConfig specialConfig = transitionInfo.config.getSpecialConfig(updateInfo2.property.getName());
                    animData.from(updateInfo2, transitionInfo.config, specialConfig);
                    if (zIsNeedSetup) {
                        try {
                            animTask4 = animTask6;
                            str3 = ", ";
                            updateInfo = updateInfo2;
                            i15 = i13;
                            animScheduler2 = animScheduler4;
                            iAnimTarget2 = iAnimTarget;
                            str4 = " update.op=";
                            transitionInfo2 = transitionInfo;
                            animTask2 = animTaskRemove;
                            str5 = "'";
                            animStats2 = animStats;
                            str2 = str11;
                            try {
                                setup(animStats, animData, iAnimTarget, transitionInfo.config, specialConfig, j10, j11, transitionInfo.key);
                                if (animData.logEnabled) {
                                    printSetupLog(animData, iAnimTarget2, transitionInfo2, animStats2);
                                }
                            } catch (Exception e4) {
                                e = e4;
                                animScheduler = animScheduler2;
                                str = str2;
                                StringBuilder sb32 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                animTask3 = animTask2;
                                sb32.append(animTask3);
                                sb32.append(" failed: ");
                                sb32.append(Log.getStackTraceString(e));
                                LogUtils.logThread(str, sb32.toString());
                                animTask6 = animTask3;
                                str11 = str;
                                i16 = i17;
                                list2 = list;
                                animScheduler4 = animScheduler;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            animScheduler2 = animScheduler4;
                            animTask2 = animTaskRemove;
                            str2 = str11;
                        }
                    } else {
                        i15 = i13;
                        animTask4 = animTask6;
                        animScheduler2 = animScheduler4;
                        str3 = ", ";
                        updateInfo = updateInfo2;
                        iAnimTarget2 = iAnimTarget;
                        animTask2 = animTaskRemove;
                        str2 = str11;
                        str5 = "'";
                        str4 = " update.op=";
                        transitionInfo2 = transitionInfo;
                        animStats2 = animStats;
                        if (animData.op == 6) {
                            try {
                                reuse(animStats2, animData, iAnimTarget2, transitionInfo2.config, specialConfig, j10, j11);
                                if (animData.logEnabled) {
                                    StringBuilder sb4 = new StringBuilder();
                                    sb4.append("++++++ data.reuse info.id=");
                                    sb4.append(transitionInfo2.f24401id);
                                    String name = updateInfo.property.getName();
                                    StringBuilder sb5 = new StringBuilder();
                                    sb5.append(", p='");
                                    sb5.append(name);
                                    str7 = str5;
                                    sb5.append(str7);
                                    sb4.append(sb5.toString());
                                    sb4.append(" stats=");
                                    sb4.append(animStats2);
                                    str6 = str2;
                                    LogUtils.logThread(str6, sb4.toString());
                                }
                                if (animData.op != 1) {
                                    try {
                                        start(animStats2, animData, iAnimTarget2, j10, j11, transitionInfo2);
                                        AnimInfo animInfo = updateInfo.animInfo;
                                        int i19 = animData.tintMode;
                                        animInfo.tintMode = i19;
                                        if (updateInfo.property == ViewPropertyExt.FOREGROUND) {
                                            try {
                                                ForegroundColorStyle.start(iAnimTarget2, i19);
                                            } catch (Exception e10) {
                                                e = e10;
                                                str = str6;
                                                animScheduler = animScheduler2;
                                                StringBuilder sb322 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                animTask3 = animTask2;
                                                sb322.append(animTask3);
                                                sb322.append(" failed: ");
                                                sb322.append(Log.getStackTraceString(e));
                                                LogUtils.logThread(str, sb322.toString());
                                                animTask6 = animTask3;
                                                str11 = str;
                                                i16 = i17;
                                                list2 = list;
                                                animScheduler4 = animScheduler;
                                            }
                                        }
                                        if (animData.op == 5) {
                                            if (transitionInfo2.hasSendNotifyStart || animScheduler2 == null) {
                                                animScheduler3 = animScheduler2;
                                            } else {
                                                animScheduler3 = animScheduler2;
                                                try {
                                                    animScheduler3.executeNotifyTransitionBegin(transitionInfo2);
                                                } catch (Exception e11) {
                                                    e = e11;
                                                    animScheduler = animScheduler3;
                                                    str = str6;
                                                    StringBuilder sb3222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                    animTask3 = animTask2;
                                                    sb3222.append(animTask3);
                                                    sb3222.append(" failed: ");
                                                    sb3222.append(Log.getStackTraceString(e));
                                                    LogUtils.logThread(str, sb3222.toString());
                                                    animTask6 = animTask3;
                                                    str11 = str;
                                                    i16 = i17;
                                                    list2 = list;
                                                    animScheduler4 = animScheduler;
                                                }
                                            }
                                            try {
                                                if (animStats2.focusCount > 0 && transitionInfo2.config.isFocusPropertyForComplete(updateInfo.property)) {
                                                    z10 = true;
                                                    try {
                                                        animStats2.focusCount--;
                                                    } catch (Exception e12) {
                                                        e = e12;
                                                        animScheduler = animScheduler3;
                                                        str = str6;
                                                        StringBuilder sb32222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                        animTask3 = animTask2;
                                                        sb32222.append(animTask3);
                                                        sb32222.append(" failed: ");
                                                        sb32222.append(Log.getStackTraceString(e));
                                                        LogUtils.logThread(str, sb32222.toString());
                                                        animTask6 = animTask3;
                                                        str11 = str;
                                                        i16 = i17;
                                                        list2 = list;
                                                        animScheduler4 = animScheduler;
                                                    }
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                animScheduler = animScheduler3;
                                                str = str6;
                                                StringBuilder sb322222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                animTask3 = animTask2;
                                                sb322222.append(animTask3);
                                                sb322222.append(" failed: ");
                                                sb322222.append(Log.getStackTraceString(e));
                                                LogUtils.logThread(str, sb322222.toString());
                                                animTask6 = animTask3;
                                                str11 = str;
                                                i16 = i17;
                                                list2 = list;
                                                animScheduler4 = animScheduler;
                                            }
                                        } else {
                                            animScheduler3 = animScheduler2;
                                        }
                                        z10 = true;
                                    } catch (Exception e14) {
                                        e = e14;
                                        animScheduler3 = animScheduler2;
                                    }
                                } else {
                                    z10 = true;
                                    animScheduler3 = animScheduler2;
                                }
                                if (animData.op != 2) {
                                    try {
                                        if (!transitionInfo2.hasSendNotifyStart && animScheduler3 != null) {
                                            animScheduler3.executeNotifyTransitionBegin(transitionInfo2);
                                        }
                                        if (animData.velocity == 0.0d) {
                                            try {
                                                if (transitionInfo2.config.startImmediately) {
                                                    z11 = false;
                                                    try {
                                                        animData.justStart = false;
                                                    } catch (Exception e15) {
                                                        e = e15;
                                                        animScheduler = animScheduler3;
                                                        str = str6;
                                                        StringBuilder sb3222222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                        animTask3 = animTask2;
                                                        sb3222222.append(animTask3);
                                                        sb3222222.append(" failed: ");
                                                        sb3222222.append(Log.getStackTraceString(e));
                                                        LogUtils.logThread(str, sb3222222.toString());
                                                        animTask6 = animTask3;
                                                        str11 = str;
                                                        i16 = i17;
                                                        list2 = list;
                                                        animScheduler4 = animScheduler;
                                                    }
                                                } else {
                                                    z11 = false;
                                                }
                                                try {
                                                    if (animData.logEnabled) {
                                                        LogUtils.logThread(str6, "++++++ data.update start data.justStart=" + animData.justStart);
                                                    }
                                                    animScheduler = animScheduler3;
                                                    str8 = str6;
                                                    str9 = str7;
                                                    str10 = ", p='";
                                                    animStats3 = animStats2;
                                                    try {
                                                        update(animStats2, animData, iAnimTarget2, j10, j11, d, i10, transitionInfo2);
                                                        if (animData.justEnd) {
                                                            if (transitionInfo2.config.isFocusPropertyForComplete(updateInfo.property)) {
                                                                animStats3.focusEndCount++;
                                                            }
                                                            if (animData.property == ViewPropertyExt.FOREGROUND) {
                                                                ForegroundColorStyle.end(iAnimTarget2, updateInfo);
                                                            }
                                                        }
                                                        if (LogUtils.isLogDesignEnable()) {
                                                            Log.i(CommonUtils.D_TAG, String.format("update anim:{name:\"%s\", %s:%.10f, %s }", transitionInfo2.to.getAlias(), updateInfo.property.getName(), Double.valueOf(animData.value), Integer.toHexString((int) animData.value)));
                                                        }
                                                    } catch (Exception e16) {
                                                        e = e16;
                                                        str = str8;
                                                        StringBuilder sb32222222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                                        animTask3 = animTask2;
                                                        sb32222222.append(animTask3);
                                                        sb32222222.append(" failed: ");
                                                        sb32222222.append(Log.getStackTraceString(e));
                                                        LogUtils.logThread(str, sb32222222.toString());
                                                        animTask6 = animTask3;
                                                        str11 = str;
                                                        i16 = i17;
                                                        list2 = list;
                                                        animScheduler4 = animScheduler;
                                                    }
                                                } catch (Exception e17) {
                                                    e = e17;
                                                    animScheduler = animScheduler3;
                                                    str8 = str6;
                                                }
                                            } catch (Exception e18) {
                                                e = e18;
                                                z11 = false;
                                            }
                                        }
                                    } catch (Exception e19) {
                                        e = e19;
                                        animScheduler = animScheduler3;
                                        str8 = str6;
                                    }
                                } else {
                                    str10 = ", p='";
                                    animScheduler = animScheduler3;
                                    str8 = str6;
                                    str9 = str7;
                                    animStats3 = animStats2;
                                }
                                animData.to(updateInfo);
                                if (animData.logEnabled) {
                                    str = str8;
                                } else {
                                    StringBuilder sb6 = new StringBuilder();
                                    sb6.append("------ data-end: info.id=");
                                    sb6.append(transitionInfo2.f24401id);
                                    sb6.append(str10 + updateInfo.property.getName() + str9);
                                    sb6.append(str4);
                                    sb6.append((int) updateInfo.animInfo.op);
                                    sb6.append(str3);
                                    sb6.append(animStats3);
                                    str = str8;
                                    try {
                                        LogUtils.logThread(str, sb6.toString());
                                    } catch (Exception e20) {
                                        e = e20;
                                        StringBuilder sb322222222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                        animTask3 = animTask2;
                                        sb322222222.append(animTask3);
                                        sb322222222.append(" failed: ");
                                        sb322222222.append(Log.getStackTraceString(e));
                                        LogUtils.logThread(str, sb322222222.toString());
                                        animTask6 = animTask3;
                                        str11 = str;
                                        i16 = i17;
                                        list2 = list;
                                        animScheduler4 = animScheduler;
                                    }
                                }
                                if (z4 || !AnimValueUtils.isValid(animData.value)) {
                                    animTask5 = animTask4;
                                } else {
                                    if (iAnimTarget2 instanceof ValueTarget) {
                                        animTask5 = animTask4;
                                        if (!animTask5.runInMainThread) {
                                            z12 = z10;
                                        }
                                        updateInfo.setTargetValue(iAnimTarget2, z12);
                                        z7 = z12;
                                    } else {
                                        animTask5 = animTask4;
                                    }
                                    z12 = z7;
                                    updateInfo.setTargetValue(iAnimTarget2, z12);
                                    z7 = z12;
                                }
                            } catch (Exception e21) {
                                e = e21;
                                str6 = str2;
                                str = str6;
                                animScheduler = animScheduler2;
                                StringBuilder sb3222222222 = new StringBuilder("---- AnimTaskStackRunner.doAnimationFrame task:");
                                animTask3 = animTask2;
                                sb3222222222.append(animTask3);
                                sb3222222222.append(" failed: ");
                                sb3222222222.append(Log.getStackTraceString(e));
                                LogUtils.logThread(str, sb3222222222.toString());
                                animTask6 = animTask3;
                                str11 = str;
                                i16 = i17;
                                list2 = list;
                                animScheduler4 = animScheduler;
                            }
                        }
                        animTask6 = animTask3;
                        str11 = str;
                        i16 = i17;
                        list2 = list;
                        animScheduler4 = animScheduler;
                    }
                    str7 = str5;
                    str6 = str2;
                    if (animData.op != 1) {
                    }
                    if (animData.op != 2) {
                    }
                    animData.to(updateInfo);
                    if (animData.logEnabled) {
                    }
                    if (z4) {
                        animTask5 = animTask4;
                    }
                }
                i12 = i15 + 1;
                iAnimTarget = iAnimTarget2;
                animStats = animStats3;
                animTask6 = animTask5;
                str11 = str;
                transitionInfo = transitionInfo2;
                list2 = list;
                i11 = i14;
                animScheduler4 = animScheduler;
                animTaskRemove = animTask2;
            }
            animScheduler = animScheduler4;
            list = list2;
            str = str11;
            animTask3 = animTaskRemove;
            animTask6 = animTask3;
            str11 = str;
            i16 = i17;
            list2 = list;
            animScheduler4 = animScheduler;
        }
        String str12 = str11;
        if (animData.logEnabled) {
            LogUtils.logThread(str12, "↑---- TaskRunner.run finish taskCount=" + i16);
            Trace.endSection();
        }
    }

    private static void finishProperty(AnimStats animStats, AnimData animData) {
        animData.setOp((byte) 5);
        animStats.failCount++;
    }

    private static int initTask(IAnimTarget iAnimTarget, AnimData animData, long j10, long j11) {
        if ((animData.property instanceof ViewPropertyExt.ForegroundProperty) && !ForegroundColorStyle.isValid(iAnimTarget, animData)) {
            animData.value = animData.targetValue;
            animData.progress = 1.0d;
            return INIT_RESULT_CODE_FAILED;
        }
        if (!setValues(animData)) {
            return INIT_RESULT_CODE_FAILED;
        }
        if (isValueInvalid(animData)) {
            animData.reset();
            animData.value = animData.startValue;
            return INIT_RESULT_CODE_VALUE_INVALID;
        }
        animData.startTime = j10 - j11;
        animData.frameCount = 0;
        animData.setOp((byte) 2);
        return INIT_RESULT_CODE_SUCCESS;
    }

    private static boolean isValueInvalid(AnimData animData) {
        return animData.startValue == animData.targetValue && Math.abs(animData.velocity) < 16.66666603088379d;
    }

    private static void printDelayTaskLog(AnimData animData, Object obj, long j10) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.start:check delay", "tag=" + obj + "@" + obj.hashCode(), Q.e("p='", animData.property.getName(), "'"), "delay=" + animData.delay, "op=" + ((int) animData.op), "initTime=" + animData.initTime, "totalT_ms=" + ((j10 * 1.0d) / 1000000.0d));
    }

    private static void printSetValueFailedLog(AnimData animData, Object obj) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.start:setValueFailed, break", Q.e("p='", animData.property.getName(), "'"), "tag=" + obj + "@" + obj.hashCode(), "op=" + ((int) animData.op), "value=" + animData.value, "start-v=" + animData.startValue, "target-v= " + animData.targetValue);
    }

    private static void printSetupInUpdateLog(AnimData animData, IAnimTarget iAnimTarget, Object obj) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.setup when op is update and no delay: ".concat("p='" + animData.property.getName() + "'"), "tag=" + obj + "@" + obj.hashCode(), "value=" + animData.value, "start-v=" + animData.startValue, "target-v=" + animData.targetValue, "target=" + iAnimTarget, "ease=" + animData.ease, "progress=" + animData.progress, "velocity=" + animData.velocity, "delay=" + animData.delay, "op=" + ((int) animData.op));
    }

    private static void printSetupLog(AnimData animData, IAnimTarget iAnimTarget, TransitionInfo transitionInfo, AnimStats animStats) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.setup: info.id=" + transitionInfo.f24401id, Q.e("p='", animData.property.getName(), "'"), "tag=" + transitionInfo.key + "@" + transitionInfo.key.hashCode(), "value=" + animData.value, "start-v=" + animData.startValue, "target-v=" + animData.targetValue, "progress=" + animData.progress, "animStats=" + animStats, "ease=" + animData.ease, "velocity=" + animData.velocity, "delay=" + animData.delay, "op=" + ((int) animData.op), "target=" + iAnimTarget);
    }

    private static void printStartFinishLog(AnimData animData, IAnimTarget iAnimTarget, Object obj) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.start:finish", Q.e("p='", animData.property.getName(), "'"), "tag=" + obj + "@" + obj.hashCode(), "op=" + ((int) animData.op), "value=" + animData.value, "start-v=" + animData.startValue, "target-v=" + animData.targetValue, "progress=" + animData.progress, "ease=" + animData.ease, "delay=" + animData.delay, "velocity=" + animData.velocity, "target=" + iAnimTarget);
    }

    private static void printUpdateAnimLog(AnimData animData, IAnimTarget iAnimTarget, TransitionInfo transitionInfo, double d) {
        LogUtils.logThread(CommonUtils.TAG, "------ data.update: info.id=" + transitionInfo.f24401id, Q.e("p='", animData.property.getName(), "'"), "tag=" + transitionInfo.key + "@" + transitionInfo.key.hashCode(), "op=" + ((int) animData.op), "frame=" + animData.frameCount, "value=" + animData.value, "start-v=" + animData.startValue, "target-v=" + animData.targetValue, A.b((int) animData.value, new StringBuilder("value_hex=")), "delta_s=" + d, "interval=" + animData.frameInterval, "progress=" + animData.progress, "target=" + iAnimTarget, "justEnd=" + animData.justEnd, "init-t=" + animData.initTime, "start-t=" + animData.startTime, "velocity=" + animData.velocity);
    }

    private static void printValueInvalidFailedLog(AnimData animData, Object obj) {
        LogUtils.logThread(CommonUtils.TAG, "++++++ data.start:valueInvalidFailedLog, start-v equal target-v, so break", Q.e("p='", animData.property.getName(), "'"), "tag=" + obj + "@" + obj.hashCode(), "op=" + ((int) animData.op), "value=" + animData.value, "start-v=" + animData.startValue, "target-v=" + animData.targetValue, "velocity=" + animData.velocity);
    }

    public static void reuse(AnimStats animStats, AnimData animData, IAnimTarget iAnimTarget, AnimConfig animConfig, AnimSpecialConfig animSpecialConfig, long j10, long j11) {
        if (AnimValueUtils.isInvalid(animData.startValue)) {
            animData.startValue = AnimValueUtils.getValue(iAnimTarget, animData.property, animData.startValue);
        }
        animData.initTime = j10 - j11;
        animData.setOp((byte) 1);
        int i10 = animStats.failCount;
        if (i10 > 0) {
            animStats.failCount = i10 - 1;
        }
        if (animStats.focusEndCount > 0 && animConfig.isFocusPropertyForComplete(animData.property)) {
            animStats.focusEndCount--;
        }
        float fromSpeed = AnimConfigUtils.getFromSpeed(animConfig, animSpecialConfig);
        if (fromSpeed != Float.MAX_VALUE) {
            animData.velocity = fromSpeed;
        }
    }

    private static void setStartData(AnimData animData) {
        animData.progress = 0.0d;
        animData.reset();
    }

    private static boolean setValues(AnimData animData) {
        if (AnimValueUtils.isValid(animData.value)) {
            if (AnimValueUtils.isInvalid(animData.startValue)) {
                animData.startValue = animData.value;
            }
            return true;
        }
        if (!AnimValueUtils.isValid(animData.startValue)) {
            return false;
        }
        animData.value = animData.startValue;
        return true;
    }

    public static void setup(AnimStats animStats, AnimData animData, IAnimTarget iAnimTarget, AnimConfig animConfig, AnimSpecialConfig animSpecialConfig, long j10, long j11, Object obj) {
        double d = animData.startValue;
        if (d == Double.MAX_VALUE || d == 3.4028234663852886E38d || d == 2.147483647E9d) {
            animData.startValue = AnimValueUtils.getValue(iAnimTarget, animData.property, d);
        }
        long j12 = j10 - j11;
        animData.initTime = j12;
        animStats.startedCount++;
        if (animData.op != 2 || animData.delay > 0) {
            animData.setOp((byte) 1);
            float fromSpeed = AnimConfigUtils.getFromSpeed(animConfig, animSpecialConfig);
            if (fromSpeed != Float.MAX_VALUE) {
                animData.velocity = fromSpeed;
            }
            if (animData.logEnabled) {
                LogUtils.logThread(CommonUtils.TAG, "++++++ data.setup path0");
                return;
            }
            return;
        }
        animData.startTime = j12;
        animData.delay = 0L;
        float fromSpeed2 = AnimConfigUtils.getFromSpeed(animConfig, animSpecialConfig);
        if (fromSpeed2 != Float.MAX_VALUE) {
            animData.velocity = fromSpeed2;
        }
        animStats.prepareCount--;
        setStartData(animData);
        if (animData.logEnabled) {
            LogUtils.logThread(CommonUtils.TAG, "++++++ data.setup path1");
            printSetupInUpdateLog(animData, iAnimTarget, obj);
        }
    }

    public static void start(AnimStats animStats, AnimData animData, IAnimTarget iAnimTarget, long j10, long j11, TransitionInfo transitionInfo) {
        if (animData.delay > 0) {
            if (animData.logEnabled) {
                printDelayTaskLog(animData, transitionInfo.key, j10);
            }
            if (transitionInfo.currentTime < (animData.delay * 1000000) + transitionInfo.startTime) {
                return;
            }
            double value = AnimValueUtils.getValue(iAnimTarget, animData.property, Double.MAX_VALUE);
            if (value != Double.MAX_VALUE) {
                animData.startValue = value;
            }
            if (animData.logEnabled) {
                LogUtils.logThread(CommonUtils.TAG, "+++++ data.delay-start: time's up", "info.id=" + transitionInfo.f24401id, Q.e("p='", animData.property.getName(), "'"));
            }
        }
        animStats.prepareCount--;
        int iInitTask = initTask(iAnimTarget, animData, j10, j11);
        if (iInitTask == INIT_RESULT_CODE_SUCCESS) {
            setStartData(animData);
            if (animData.logEnabled) {
                printStartFinishLog(animData, iAnimTarget, transitionInfo.key);
                return;
            }
            return;
        }
        finishProperty(animStats, animData);
        if (animData.logEnabled) {
            if (iInitTask == INIT_RESULT_CODE_FAILED) {
                printSetValueFailedLog(animData, transitionInfo.key);
            } else if (iInitTask == INIT_RESULT_CODE_VALUE_INVALID) {
                printValueInvalidFailedLog(animData, transitionInfo.key);
            }
        }
    }

    private static void update(AnimStats animStats, AnimData animData, IAnimTarget iAnimTarget, long j10, long j11, double d, int i10, TransitionInfo transitionInfo) {
        double d10;
        if (animData.velocity == 0.0d && animData.justStart) {
            d10 = 0.0d;
        } else {
            animData.frameCount++;
            d10 = d;
        }
        animStats.updateCount++;
        animData.frameInterval = d10;
        animData.duration += d10;
        FloatProperty floatProperty = animData.property;
        if (floatProperty == ViewPropertyExt.FOREGROUND || floatProperty == ViewPropertyExt.BACKGROUND || (floatProperty instanceof ColorProperty)) {
            FolmeCore.doAnimationFrame(iAnimTarget, true, animData, j10, d10, i10);
        } else {
            FolmeCore.doAnimationFrame(iAnimTarget, false, animData, j10, d10, i10);
            if (animData.logEnabled) {
                LogUtils.logThread(CommonUtils.TAG, "------ data.update doAnimationFrame: info.id=" + transitionInfo.f24401id, Q.e("p='", animData.property.getName(), "'"), "value=" + animData.value, "velocity=" + animData.velocity);
            }
        }
        if (animData.justStart) {
            animData.justStart = false;
        }
        if (animData.op == 3) {
            animData.justEnd = true;
            animStats.endCount++;
        }
        if (animData.logEnabled) {
            printUpdateAnimLog(animData, iAnimTarget, transitionInfo, d10);
        }
    }
}
