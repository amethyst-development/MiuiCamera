package K4;

import java.util.LinkedHashMap;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f4247a;
    public static final LinkedHashMap b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f4248c;
    public static final LinkedHashMap d;
    public static final LinkedHashMap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final LinkedHashMap f4249f;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.I();
        linkedHashMap.put("pref_watermark_key", new e("pref_watermark_key", "attr_watermark", new B9.a(5)));
        linkedHashMap.put("pref_camera_lying_tip_switch_key", new e("pref_camera_lying_tip_switch_key", "attr_lying_tip_switch", new m(0)));
        linkedHashMap.put("pref_camera_high_quality_preferred_key", new e("pref_camera_high_quality_preferred_key", "attr_high_quality_preferred", new D9.b(3)));
        linkedHashMap.put("pref_camera_near_range_key", new e("pref_camera_near_range_key", "attr_near_range_mode", new l(1)));
        linkedHashMap.put("pref_camera_ocr_enabled", new e("pref_camera_ocr_enabled", "attr_ocr", new F9.a(3)));
        linkedHashMap.put("pref_camera_ai_detect_doc", new e("pref_camera_ai_detect_doc", "attr_ai_tip_doc", new k(2)));
        linkedHashMap.put("pref_scan_qrcode_key", new e("pref_scan_qrcode_key", "attr_scan_qrcode", new F9.a(4)));
        linkedHashMap.put("pref_front_mirror_boolean_key", new e("pref_front_mirror_boolean_key", "attr_front_mirror", new i(3)));
        linkedHashMap.put("pref_camera_ultra_wide_ldc_key", new e("pref_camera_ultra_wide_ldc_key", "attr_ultra_wide_ldc", new n(3)));
        linkedHashMap.put("pref_camera_edge_wide_ldc_key", new e("pref_camera_edge_wide_ldc_key", "attr_wide_ldc", new n(0)));
        linkedHashMap.put("pref_camera_crop_preferred_key", new e("pref_camera_crop_preferred_key", "attr_crop", new J9.g(2)));
        linkedHashMap.put("pref_camera_asd_night_key", new e("pref_camera_asd_night_key", "attr_camera_asd_night", new J9.g(2)));
        linkedHashMap.put("pref_camera_depth_expand_key", new e("pref_camera_depth_expand_key", "attr_extended_depth", new J9.g(2)));
        linkedHashMap.put("pref_camera_super_moon_key", new e("pref_camera_super_moon_key", "attr_super_moon", new o(1)));
        linkedHashMap.put("pref_camera_sdsr_key", new e("pref_camera_sdsr_key", "attr_sdsr", new D9.b(4)));
        linkedHashMap.put("pref_camera_image_format_key", new e("pref_camera_image_format_key", "attr_heic_format", new Ed.a(3)));
        linkedHashMap.put("pref_camera_jpegquality_key", new e("pref_camera_jpegquality_key", "attr_jpeg_quality", new f(3)));
        linkedHashMap.put("pref_metering_weight", new e("pref_metering_weight", "attr_metering_weight", new Cd.d(5)));
        linkedHashMap.put("pref_camera_main_back_default_focal", new e("pref_camera_main_back_default_focal", "attr_focal_length", new H9.a(4)));
        linkedHashMap.put("pref_camera_track_focus_key_capture", new e("pref_camera_track_focus_key_capture", "attr_track_focus_photo", new J9.g(1)));
        linkedHashMap.put("pref_camera_tap_shoot_key", new e("pref_camera_tap_shoot_key", "attr_tap_shutter", new D9.b(2)));
        linkedHashMap.put("pref_hand_gesture", new e("pref_hand_gesture", "attr_palm_shutter", new f(0)));
        linkedHashMap.put("pref_speech_shutter", new e("pref_speech_shutter", "attr_speech_shutter", new g(0)));
        linkedHashMap.put("pref_suspend_shutter_button", new e("pref_suspend_shutter_button", "attr_suspend_shutter", new h(0)));
        linkedHashMap.put("pref_beautify_makeup_male_switch", new e("pref_beautify_makeup_male_switch", "attr_man_makeup_switch", new i(0)));
        linkedHashMap.put("pref_beautify_nevus_wipe_switch", new e("pref_beautify_nevus_wipe_switch", "attr_mole_switch", new j(0)));
        f4247a = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("pref_camera_track_focus_key_video", new e("pref_camera_track_focus_key_video", "attr_track_focus_video", new J9.g(2)));
        linkedHashMap2.put("pref_camera_video_tag_key", new e("pref_camera_video_tag_key", "attr_video_tag", new k(0)));
        linkedHashMap2.put("pref_camera_movie_solid_key", new e("pref_camera_movie_solid_key", "attr_movie_solid", new l(0)));
        linkedHashMap2.put("pref_karaoke_key", new e("pref_karaoke_key", "attr_pro_mode_karaoke", new o(0)));
        linkedHashMap2.put("pref_earphone_key", new e("pref_earphone_key", "attr_pro_mode_headset", new Ed.a(1)));
        linkedHashMap2.put("pref_intelligent_noise_reduction_key", new e("pref_intelligent_noise_reduction_key", D.a.b() ? "attr_video_intel_replace_wind_denoise" : "attr_pro_mode_ai_noise_reduction", new Cd.d(2)));
        linkedHashMap2.put("pref_ai_audio_3d", new e("pref_ai_audio_3d", C3593b.d0() ? "attr_video_surround_sound" : "attr_video_3d", new H9.a(1)));
        if (c3593b.e0()) {
        }
        linkedHashMap2.put("pref_video_encoder_key", new e("pref_video_encoder_key", "attr_video_encoder", new F9.a(2)));
        linkedHashMap2.put("pref_hdr10_video_mode_key", new e("pref_hdr10_video_mode_key", "attr_video_hdr10", new H9.c(1)));
        linkedHashMap2.put("pref_hdr10plus_video_mode_key", new e("pref_hdr10plus_video_mode_key", "attr_video_hdr10_plus", new J9.c(1)));
        linkedHashMap2.put("pref_hlg_video_mode_key", new e("pref_hlg_video_mode_key", "attr_video_hlg", new p(0)));
        linkedHashMap2.put("pref_true_colour_video_mode_setting_key", new e("pref_true_colour_video_mode_setting_key", "attr_video_true_colour", new f(1)));
        linkedHashMap2.put("pref_camera_video_cclock", new e("pref_camera_video_cclock", "attr_cinelook", new g(1)));
        linkedHashMap2.put("pref_camera_dynamic_frame_rate_key", new e("pref_camera_dynamic_frame_rate_key", "attr_video_dynamic_frame_rate", new h(1)));
        linkedHashMap2.put("pref_wind_denoise", new e("pref_wind_denoise", "attr_video_wind_denoise", new i(1)));
        linkedHashMap2.put("pref_front_denoise", new e("pref_front_denoise", "attr_video_front_denoise", new j(1)));
        linkedHashMap2.put("pref_camera_pro_video_log_lut_format", new e("pref_camera_pro_video_log_lut_format", "attr_num_of_import_text", new k(1)));
        b = linkedHashMap2;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int i10 = 2;
        linkedHashMap3.put("pref_camera_near_range_fallback_key", new e("pref_camera_near_range_fallback_key", "attr_near_range_fallback", new J9.g(i10)));
        linkedHashMap3.put("pref_camera_tele_fallback_key", new e("pref_camera_tele_fallback_key", "attr_tele_fallback", new J9.g(i10)));
        linkedHashMap3.put("pref_camera_auto_fallback", new e("pref_camera_auto_fallback", "auto_fallback", new J9.g(i10)));
        linkedHashMap3.put("pref_audio_map_key", new e("pref_audio_map_key", "attr_audio_map", new J9.g(i10)));
        linkedHashMap3.put("pref_camera_pro_video_histogram", new e("pref_camera_pro_video_histogram", "attr_histogram", new J9.g(i10)));
        linkedHashMap3.put("pref_camera_auto_hibernation_key", new e("pref_camera_auto_hibernation_key", "attr_auto_hibernation", new J9.g(i10)));
        int i11 = 1;
        linkedHashMap3.put("pref_camera_referenceline_type_key", new e("pref_camera_referenceline_type_key", "attr_reference_line", new m(i11)));
        linkedHashMap3.put("pref_camera_center_mark_key", new e("pref_camera_center_mark_key", "attr_center_mark", new n(i11)));
        int i12 = 2;
        linkedHashMap3.put("pref_camera_gradienter_key", new e("pref_camera_gradienter_key", "attr_gradiente", new Ed.a(i12)));
        linkedHashMap3.put("pref_custom_more_mode", new e("pref_custom_more_mode", "attr_edit_mode_setting", new J9.g(i12)));
        linkedHashMap3.put("pref_open_more_mode_type", new e("pref_open_more_mode_type", "attr_more_mode", new Cd.d(3)));
        linkedHashMap3.put("pref_tint_color", new e("pref_tint_color", "attr_color", new H9.a(2)));
        linkedHashMap3.put("custom_shutter_sound_key", new e("custom_shutter_sound_key", "attr_edit_sound", new B9.a(3)));
        linkedHashMap3.put("pref_shutter_button_type_key", new e("pref_shutter_button_type_key", "attr_shutter_pic", new B9.b(3)));
        int i13 = 2;
        linkedHashMap3.put("pref_camera_recordlocation_key", new e("pref_camera_recordlocation_key", "attr_save_location", new H9.c(i13)));
        linkedHashMap3.put("pref_camerasound_key", new e("pref_camerasound_key", "attr_camera_sound", new J9.c(i13)));
        linkedHashMap3.put("pref_cup_camera_position_key", new e("pref_cup_camera_position_key", "attr_cup_camera_position_hint", new J9.g(i13)));
        linkedHashMap3.put("pref_camera_proximity_lock_key", new e("pref_camera_proximity_lock_key", "attr_camera_proximity_lock", new p(1)));
        linkedHashMap3.put("pref_camera_peak_key", new e("pref_camera_peak_key", "attr_focus_peak", new J9.g(3)));
        int i14 = 2;
        linkedHashMap3.put("pref_camera_exposure_feedback", new e("pref_camera_exposure_feedback", "attr_exposure_feedback", new f(i14)));
        linkedHashMap3.put("pref_camera_pro_video_waveform_graph", new e("pref_camera_pro_video_waveform_graph", "attr_oscillogram", new g(i14)));
        linkedHashMap3.put("pref_retain_camera_mode_key", new e("pref_retain_camera_mode_key", "attr_retain_camera_mode", new h(i14)));
        linkedHashMap3.put("pref_retain_beauty_key", new e("pref_retain_beauty_key", "attr_retain_beauty", new i(i14)));
        linkedHashMap3.put("pref_retain_ai_scene_key", new e("pref_retain_ai_scene_key", "attr_retain_ai_scene", new j(i14)));
        linkedHashMap3.put("pref_retain_live_shot", new e("pref_retain_live_shot", "attr_retain_live_shot", new l(i14)));
        linkedHashMap3.put("pref_retain_camera_status_key", new e("pref_retain_camera_status_key", "attr_retain_camera_status", new J9.g(i14)));
        linkedHashMap3.put("pref_retain_portrait_zoom_key", new e("pref_retain_portrait_zoom_key", "attr_retain_portrait_focal_length", new m(i14)));
        linkedHashMap3.put("pref_retain_filter_key", new e("pref_retain_filter_key", "attr_retain_filter", new n(i14)));
        linkedHashMap3.put("pref_retain_camera_asd_night_key", new e("pref_retain_camera_asd_night_key", "attr_retain_asd_night", new J9.g(i14)));
        linkedHashMap3.put("pref_retain_manually_ev_key", new e("pref_retain_manually_ev_key", "attr_retain_ev", new o(i14)));
        linkedHashMap3.put("pred_retain_pro_params_key", new e("pred_retain_pro_params_key", "attr_retain_manual", new Cd.d(4)));
        linkedHashMap3.put("pref_retain_street_params_key", new e("pref_retain_street_params_key", "attr_retain_street", new H9.a(3)));
        linkedHashMap3.put("pref_retain_ultra_pixel_params_key", new e("pref_retain_ultra_pixel_params_key", "attr_retain_pixel", new B9.a(4)));
        linkedHashMap3.put("pref_camera_antibanding_key", new e("pref_camera_antibanding_key", "attr_antibanding", new B9.b(4)));
        linkedHashMap3.put("pref_video_cast", new e("pref_video_cast", "attr_video_cast", new J9.g(2)));
        if (c3593b.e.S5()) {
            linkedHashMap3.put("pref_feature_auto_download_key", new e("pref_feature_auto_download_key", "attr_feature_auto_download", new H9.c(3)));
        }
        int i15 = 2;
        linkedHashMap3.put("pref_privacy", new e("pref_privacy", "attr_privacy", new J9.g(i15)));
        linkedHashMap3.put("pref_restore", new e("pref_restore", "attr_restore", new J9.g(i15)));
        linkedHashMap3.put("pref_camera_volume_function_key", new e("pref_camera_volume_function_key", "attr_volume_camera_fuction", new J9.c(3)));
        f4248c = linkedHashMap3;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("pref_camera_style_workspace_sum_key", new e("pref_camera_style_workspace_sum_key", "attr_num_of_style_workspace", new p(2)));
        linkedHashMap4.put("pref_camera_manual_workspace_sum_key", new e("pref_camera_manual_workspace_sum_key", "attr_num_of_manual_workspace", new J9.g(4)));
        linkedHashMap4.put("pref_camera_street_workspace_sum_key", new e("pref_camera_street_workspace_sum_key", "attr_num_of_street_workspace", new D9.b(5)));
        d = linkedHashMap4;
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        q qVar = new q(0);
        linkedHashMap5.put("pref_camera_handle_equip_street", new e("pref_camera_handle_equip_street", "attr_equip_street", new h(3)));
        linkedHashMap5.put("pref_camera_handle_snap", new e("pref_camera_handle_snap", "attr_shutter", new r(qVar, 0)));
        linkedHashMap5.put("pref_camera_handle_zoom", new e("pref_camera_handle_zoom", "attr_zoom", new s(qVar, 0)));
        int i16 = 1;
        linkedHashMap5.put("pref_camera_handle_button", new e("pref_camera_handle_button", "attr_custom_button", new C9.a(qVar, i16)));
        linkedHashMap5.put("pref_camera_handle_wheel", new e("pref_camera_handle_wheel", "attr_thumbwheel", new Bg.m(qVar, i16)));
        e = linkedHashMap5;
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (String str : Xe.m.A("pref_video_capture_repeating", "pref_video_dump_ndd", "pref_camera_facedetection_key", "pref_camera_facedetection_auto_hidden_key", "pref_camera_video_show_faceview", "pref_camera_portrait_with_facebeauty_key", "pref_camera_dual_enable_key", "pref_camera_dual_sat_enable_key", "pref_camera_mfnr_sat_enable_key", "pref_camera_sr_enable_key", "pref_camera_parallel_process_enable_key", "pref_camera_quick_shot_anim_enable_key", "pref_camera_video_sat_enable_key", "pref_camera_touch_focus_delay_key", "pref_camera_quick_shot_enable_key", "pref_camera_autoexposure_key", "pref_video_autoexposure_key")) {
            linkedHashMap6.put(str, new e(str, str, new J9.g(2)));
        }
        f4249f = linkedHashMap6;
    }
}
