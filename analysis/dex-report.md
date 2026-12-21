# Likee DEX analysis report

Java files scanned: 9471
Files with auth/email/birthday matches: 143

## DEX inputs

- /tmp/likee-dex/classes10.dex
- /tmp/likee-dex/classes11.dex
- /tmp/likee-dex/classes12.dex
- /tmp/likee-dex/classes13.dex
- /tmp/likee-dex/classes14.dex
- /tmp/likee-dex/classes15.dex
- /tmp/likee-dex/classes17.dex
- /tmp/likee-dex/classes18.dex
- /tmp/likee-dex/classes19.dex
- /tmp/likee-dex/classes20.dex
- /tmp/likee-dex/classes21.dex
- /tmp/likee-dex/classes22.dex
- /tmp/likee-dex/classes23.dex
- /tmp/likee-dex/classes24.dex
- /tmp/likee-dex/classes25.dex
- /tmp/likee-dex/classes26.dex
- /tmp/likee-dex/classes27.dex
- /tmp/likee-dex/classes28.dex
- /tmp/likee-dex/classes29.dex
- /tmp/likee-dex/classes30.dex
- /tmp/likee-dex/classes31.dex
- /tmp/likee-dex/classes32.dex
- /tmp/likee-dex/classes34.dex
- /tmp/likee-dex/classes35.dex
- /tmp/likee-dex/classes36.dex
- /tmp/likee-dex/classes37.dex
- /tmp/likee-dex/classes41.dex
- /tmp/likee-dex/classes9.dex

## Matching source excerpts

### `com/bytedance/creativex/mediaimport/repository/internal/cursor/AbstractMediaCursorParser.java`

...
253:             /* renamed from: invoke, reason: collision with other method in class */
254:             public /* bridge */ /* synthetic */ Object m22364invoke() {
255:                 return Integer.valueOf(invoke());
256:             }
257:         });
258:         this.f629i = x.y(new Function0<Integer>() { // from class: com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser$rootPathLength$2
259:             public final int invoke() {
260:                 StringBuilder sb = new StringBuilder();
261:                 File externalStorageDirectory = Environment.getExternalStorageDirectory();
262:                 Intrinsics.checkNotNullExpressionValue(externalStorageDirectory, "Environment.getExternalStorageDirectory()");
263:                 sb.append(externalStorageDirectory.getPath());
264:                 sb.append(File.separator);

### `com/bytedance/ies/nle/editor_jni/NLEEditorJniJNI.java`

...
3989: 
3990:     public static final native void NLETrack_setVolume(long j, NLETrack nLETrack, float f);
3991: 
3992:     public static final native long NLETrack_split(long j, NLETrack nLETrack, long j2);
3993: 
3994:     public static final native long NLETrack_splitGetBackSlotPair(long j, NLETrack nLETrack, long j2);
3995: 
3996:     public static final native long NLETrack_splitInSpecificSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);
3997: 
3998:     public static final native long NLETrack_splitSegCurvePointInSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);
3999: 
4000:     public static final native long NLETrack_splitSeqCurvePointInSlot(long j, NLETrack nLETrack, long j2, long j3, NLETrackSlot nLETrackSlot);

### `com/bytedance/ies/nle/editor_jni/NLETrack.java`

...
313:             return null;
314:         }
315:         return new NLETrackSlot(jNLETrack_split, true);
316:     }
317: 
318:     public PairSlotSlot splitGetBackSlotPair(long j) {
319:         return new PairSlotSlot(NLEEditorJniJNI.NLETrack_splitGetBackSlotPair(this.swigCPtr, this, j), true);
320:     }
321: 
322:     public PairSlotSlot splitInSpecificSlot(long j, NLETrackSlot nLETrackSlot) {
323:         return new PairSlotSlot(NLEEditorJniJNI.NLETrack_splitInSpecificSlot(this.swigCPtr, this, j, NLETrackSlot.getCPtr(nLETrackSlot), nLETrackSlot), true);
324:     }
325: 

### `com/bytedance/ies/nle/mediapublic/util/MediaUtils.java`

...
333:                         int i11 = videoFileInfo.bitrate;
334:                         int i12 = videoFileInfo.fps;
335:                         int i13 = videoFileInfo.codec;
336:                         int i14 = videoFileInfo.duration;
337:                         String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i13);
338:                         Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "VEUtils.getVideoEncodeTypeByID(veInfo.codec)");
339:                         videoMetaDataInfo = new VideoMetaDataInfo(str, i7, i8, i9, i10, i11, i12, i13, i14, videoEncodeTypeByID);
340:                     }
341:                 }
342:                 REAL_VIDEO_INFO_CACHE.put(str, videoMetaDataInfo);
343:             }
344:         } catch (Throwable th2) {

### `com/bytedance/ies/nle/mediapublic/util/NLE2VEUtilsKt.java`

...
281:         return nLEClipAlgorithmParam;
282:     }
283: 
284:     @NotNull
285:     public static final NLE_ENCODE_BITRATE_MODE toNLEEncodeBitrateMode(@NotNull VEVideoEncodeSettings.ENCODE_BITRATE_MODE encode_bitrate_mode) {
286:         Intrinsics.checkNotNullParameter(encode_bitrate_mode, "$this$toNLEEncodeBitrateMode");
287:         int i = WhenMappings.$EnumSwitchMapping$8[encode_bitrate_mode.ordinal()];
288:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF : NLE_ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
289:     }
290: 
291:     @NotNull
292:     public static final NLE_ENCODE_PRESET toNLEEncodePreset(@NotNull VEVideoEncodeSettings.ENCODE_PRESET encode_preset) {
293:         Intrinsics.checkNotNullParameter(encode_preset, "$this$toNLEEncodePreset");
294:         switch (WhenMappings.$EnumSwitchMapping$11[encode_preset.ordinal()]) {
295:             case 1:
296:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FAST;
297:             case 2:
298:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FASTER;
299:             case 3:
...
317:         }
318:     }
319: 
320:     @NotNull
321:     public static final NLE_ENCODE_PRESET toNLEEncodePreset(@NotNull VEVideoEncodePreset vEVideoEncodePreset) {
322:         Intrinsics.checkNotNullParameter(vEVideoEncodePreset, "$this$toNLEEncodePreset");
323:         switch (WhenMappings.$EnumSwitchMapping$10[vEVideoEncodePreset.ordinal()]) {
324:             case 1:
325:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FAST;
326:             case 2:
327:                 return NLE_ENCODE_PRESET.ENCODE_LEVEL_FASTER;
328:             case 3:
...
346:         }
347:     }
348: 
349:     @NotNull
350:     public static final NLE_ENCODE_STANDARD toNLEEncodeStandard(@NotNull VEVideoEncodeSettings.ENCODE_STANDARD encode_standard) {
351:         Intrinsics.checkNotNullParameter(encode_standard, "$this$toNLEEncodeStandard");
352:         int i = WhenMappings.$EnumSwitchMapping$4[encode_standard.ordinal()];
353:         return i != 1 ? i != 2 ? i != 3 ? NLE_ENCODE_STANDARD.ENCODE_STANDARD_H264 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_MPEG4 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1 : NLE_ENCODE_STANDARD.ENCODE_STANDARD_H264;
354:     }
355: 
356:     @NotNull
357:     public static final NLE_GET_FRAME_FLAGS toNLEGetFrameFlags(@NotNull VEEditor.GET_FRAMES_FLAGS get_frames_flags) throws Exception {
...
476:         return 180.0f;
477:     }
478: 
479:     @NotNull
480:     public static final NLEVideoCompileEncodeSettings toNLEVideoCompileEncodeSettings(@NotNull VEVideoCompileEncodeSettings vEVideoCompileEncodeSettings) {
481:         Intrinsics.checkNotNullParameter(vEVideoCompileEncodeSettings, "$this$toNLEVideoCompileEncodeSettings");
482:         NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings = new NLEVideoCompileEncodeSettings();
483:         nLEVideoCompileEncodeSettings.setUseHWEncoder(vEVideoCompileEncodeSettings.useHWEncoder);
484:         nLEVideoCompileEncodeSettings.setEnableHwBufferEncode(vEVideoCompileEncodeSettings.enableHwBufferEncode);
485:         nLEVideoCompileEncodeSettings.setIsSupportHWEncoder(vEVideoCompileEncodeSettings.isSupportHWEncoder);
486:         VEVideoHWEncodeSettings vEVideoHWEncodeSettings = vEVideoCompileEncodeSettings.mHWEncodeSetting;
487:         Intrinsics.checkNotNullExpressionValue(vEVideoHWEncodeSettings, "mHWEncodeSetting");
488:         nLEVideoCompileEncodeSettings.setMHWEncodeSetting(toNLEVideoHWEncodeSettings(vEVideoHWEncodeSettings));
489:         VEVideoSWEncodeSettings vEVideoSWEncodeSettings = vEVideoCompileEncodeSettings.mSWEncodeSetting;
490:         Intrinsics.checkNotNullExpressionValue(vEVideoSWEncodeSettings, "mSWEncodeSetting");
491:         nLEVideoCompileEncodeSettings.setMSWEncodeSetting(toNLEVideoSWEncodeSettings(vEVideoSWEncodeSettings));
492:         return nLEVideoCompileEncodeSettings;
493:     }
494: 
495:     @NotNull
496:     public static final NLE_ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull VEVideoEncodeSettings.ENCODE_PROFILE encode_profile) {
497:         Intrinsics.checkNotNullParameter(encode_profile, "$this$toNLEVideoEncodeProfile");
498:         int i = WhenMappings.$EnumSwitchMapping$6[encode_profile.ordinal()];
499:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_MAIN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_HIGH : NLE_ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
500:     }
501: 
502:     @NotNull
503:     public static final NLE_ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull VEVideoEncodeProfile vEVideoEncodeProfile) {
504:         Intrinsics.checkNotNullParameter(vEVideoEncodeProfile, "$this$toNLEVideoEncodeProfile");
505:         int i = WhenMappings.$EnumSwitchMapping$5[vEVideoEncodeProfile.ordinal()];
506:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_MAIN : NLE_ENCODE_PROFILE.ENCODE_PROFILE_HIGH : NLE_ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : NLE_ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
507:     }
508: 
509:     @NotNull
510:     public static final VEVideoEncodeSettings.ENCODE_PROFILE toNLEVideoEncodeProfile(@NotNull NLE_ENCODE_PROFILE nle_encode_profile) {
511:         Intrinsics.checkNotNullParameter(nle_encode_profile, "$this$toNLEVideoEncodeProfile");
512:         int i = WhenMappings.$EnumSwitchMapping$7[nle_encode_profile.ordinal()];
513:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_MAIN : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_HIGH : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_BASELINE : VEVideoEncodeSettings.ENCODE_PROFILE.ENCODE_PROFILE_UNKNOWN;
514:     }
515: 
516:     /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
517:     @NotNull
518:     /*
519:         Code decompiled incorrectly, please refer to instructions dump.
520:     */
521:     public static final NLEVideoEncodeSettings toNLEVideoEncodeSettings(@NotNull VEVideoEncodeSettings vEVideoEncodeSettings) {
522:         NLE_COMPILE_TYPE nle_compile_type;
523:         Intrinsics.checkNotNullParameter(vEVideoEncodeSettings, "$this$toNLEVideoEncodeSettings");
524:         NLEVideoEncodeSettings nLEVideoEncodeSettings = new NLEVideoEncodeSettings();
525:         VEVideoEncodeSettings.COMPILE_TYPE compile_type = vEVideoEncodeSettings.compileType;
526:         if (compile_type != null) {
527:             switch (WhenMappings.$EnumSwitchMapping$16[compile_type.ordinal()]) {
528:                 case 1:
529:                     nle_compile_type = NLE_COMPILE_TYPE.COMPILE_TYPE_MP4;
...
583:             Intrinsics.checkNotNullExpressionValue(watermarkParam, "watermarkParam");
584:             nLEVideoEncodeSettings.setMWatermarkParam(toNLEWatermarkParam(watermarkParam));
585:         }
586:         if (vEVideoEncodeSettings.getWatermarkCompileEncodeSetting() != null) {
587:             VEVideoCompileEncodeSettings watermarkCompileEncodeSetting = vEVideoEncodeSettings.getWatermarkCompileEncodeSetting();
588:             Intrinsics.checkNotNullExpressionValue(watermarkCompileEncodeSetting, "watermarkCompileEncodeSetting");
589:             nLEVideoEncodeSettings.setMVideoWatermarkCompileEncodeSetting(toNLEVideoCompileEncodeSettings(watermarkCompileEncodeSetting));
590:         }
591:         if (vEVideoEncodeSettings.getVideoCompileEncodeSetting() != null) {
592:             VEVideoCompileEncodeSettings videoCompileEncodeSetting = vEVideoEncodeSettings.getVideoCompileEncodeSetting();
593:             Intrinsics.checkNotNullExpressionValue(videoCompileEncodeSetting, "videoCompileEncodeSetting");
594:             nLEVideoEncodeSettings.setMVideoCompileEncodeSetting(toNLEVideoCompileEncodeSettings(videoCompileEncodeSetting));
595:         }
596:         nLEVideoEncodeSettings.setMOptRemuxWithCopy(vEVideoEncodeSettings.isOptRemuxWithCopy());
597:         if (vEVideoEncodeSettings.getDescription() != null) {
598:             nLEVideoEncodeSettings.setMDescription(vEVideoEncodeSettings.getDescription());
599:         }
...
623:         return nLEVideoEncodeSettings;
624:     }
625: 
626:     @NotNull
627:     public static final NLEVideoHWEncodeSettings toNLEVideoHWEncodeSettings(@NotNull VEVideoHWEncodeSettings vEVideoHWEncodeSettings) {
628:         Intrinsics.checkNotNullParameter(vEVideoHWEncodeSettings, "$this$toNLEVideoHWEncodeSettings");
629:         NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings = new NLEVideoHWEncodeSettings();
630:         nLEVideoHWEncodeSettings.setMBitrate(vEVideoHWEncodeSettings.mBitrate);
631:         nLEVideoHWEncodeSettings.setMProfile(toNLEVideoEncodeProfile(VEVideoEncodeProfile.values()[vEVideoHWEncodeSettings.mProfile]));
632:         nLEVideoHWEncodeSettings.setMHp_bitrate_ratio((float) vEVideoHWEncodeSettings.mHp_bitrate_ratio);
633:         nLEVideoHWEncodeSettings.setMFullHd_bitrate_ratio((float) vEVideoHWEncodeSettings.mFullHd_bitrate_ratio);
634:         nLEVideoHWEncodeSettings.setMSd_bitrate_ratio((float) vEVideoHWEncodeSettings.mSd_bitrate_ratio);
...
660:         return nLEVideoInvisibleWatermark;
661:     }
662: 
663:     @NotNull
664:     public static final NLEVideoSWEncodeSettings toNLEVideoSWEncodeSettings(@NotNull VEVideoSWEncodeSettings vEVideoSWEncodeSettings) {
665:         Intrinsics.checkNotNullParameter(vEVideoSWEncodeSettings, "$this$toNLEVideoSWEncodeSettings");
666:         NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings = new NLEVideoSWEncodeSettings();
667:         nLEVideoSWEncodeSettings.setMCrf(vEVideoSWEncodeSettings.mCrf);
668:         nLEVideoSWEncodeSettings.setMQPOffset(vEVideoSWEncodeSettings.mQPOffset);
669:         nLEVideoSWEncodeSettings.setMBps(vEVideoSWEncodeSettings.mBps);
670:         nLEVideoSWEncodeSettings.setMBitrateMode(toNLEEncodeBitrateMode(VEVideoEncodeSettings.ENCODE_BITRATE_MODE.values()[vEVideoSWEncodeSettings.mBitrateMode]));
671:         nLEVideoSWEncodeSettings.setMPreset(toNLEEncodePreset(VEVideoEncodePreset.values()[vEVideoSWEncodeSettings.mPreset]));
...
766:         return nLEWatermarkParam;
767:     }
768: 
769:     @NotNull
770:     public static final VEVideoEncodeSettings.ENCODE_BITRATE_MODE toVEBitrateMode(@NotNull NLE_ENCODE_BITRATE_MODE nle_encode_bitrate_mode) {
771:         Intrinsics.checkNotNullParameter(nle_encode_bitrate_mode, "$this$toVEBitrateMode");
772:         int i = WhenMappings.$EnumSwitchMapping$9[nle_encode_bitrate_mode.ordinal()];
773:         return i != 1 ? i != 2 ? i != 3 ? i != 4 ? VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_VBR : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_QP : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_CRF : VEVideoEncodeSettings.ENCODE_BITRATE_MODE.ENCODE_BITRATE_ABR;
774:     }
775: 
776:     @NotNull
777:     public static final VEClipAlgorithmParam toVEClipAlgorithmParam(@NotNull NLEClipAlgorithmParam nLEClipAlgorithmParam) {
...
786:         return vEClipAlgorithmParam;
787:     }
788: 
789:     @NotNull
790:     public static final VEVideoEncodeSettings.ENCODE_STANDARD toVEEncodeStandard(@NotNull NLE_ENCODE_STANDARD nle_encode_standard) {
791:         Intrinsics.checkNotNullParameter(nle_encode_standard, "$this$toVEEncodeStandard");
792:         int i = WhenMappings.$EnumSwitchMapping$3[nle_encode_standard.ordinal()];
793:         return i != 1 ? i != 2 ? i != 3 ? VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_MPEG4 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_ByteVC1 : VEVideoEncodeSettings.ENCODE_STANDARD.ENCODE_STANDARD_H264;
794:     }
795: 
796:     @NotNull
797:     public static final VEEditor.GET_FRAMES_FLAGS toVEGetFrameFlags(@NotNull NLE_GET_FRAME_FLAGS nle_get_frame_flags) {
...
895:         return 0;
896:     }
897: 
898:     @NotNull
899:     public static final VEVideoEncodePreset toVEVideoEncodePreset(@NotNull NLE_ENCODE_PRESET nle_encode_preset) {
900:         Intrinsics.checkNotNullParameter(nle_encode_preset, "$this$toVEVideoEncodePreset");
901:         switch (WhenMappings.$EnumSwitchMapping$12[nle_encode_preset.ordinal()]) {
902:             case 1:
903:                 return VEVideoEncodePreset.ENCODE_LEVEL_FAST;
904:             case 2:
905:                 return VEVideoEncodePreset.ENCODE_LEVEL_FASTER;
906:             case 3:
...
930:     /*
931:         Code decompiled incorrectly, please refer to instructions dump.
932:     */
933:     public static final VEVideoEncodeSettings toVEVideoEncodeSettings(@NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @Nullable PlayerScene playerScene) throws JSONException {
934:         VEVideoEncodeSettings.COMPILE_TYPE compile_type;
935:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "$this$toVEVideoEncodeSettings");
936:         VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(2);
937:         NLE_COMPILE_TYPE compileType = nLEVideoEncodeSettings.getCompileType();
938:         if (compileType != null) {
939:             switch (WhenMappings.$EnumSwitchMapping$17[compileType.ordinal()]) {
940:                 case 1:
941:                     compile_type = VEVideoEncodeSettings.COMPILE_TYPE.COMPILE_TYPE_MP4;
...
988:         VEVideoEncodeSettings.Builder gopSize = watermarkVideoRes.setVideoBitrateMode(toVEBitrateMode(bitrateMode2)).setFps(nLEVideoEncodeSettings.getFps()).setGopSize(nLEVideoEncodeSettings.getGopSize());
989:         NLE_ENCODE_PRESET swPreset = nLEVideoEncodeSettings.getSwPreset();
990:         Intrinsics.checkNotNullExpressionValue(swPreset, "swPreset");
991:         VEVideoEncodeSettings.Builder encodePreset = gopSize.setEncodePreset(toVEVideoEncodeSettingsPreset(swPreset));
992:         NLE_ENCODE_STANDARD encodeStandard = nLEVideoEncodeSettings.getEncodeStandard();
993:         Intrinsics.checkNotNullExpressionValue(encodeStandard, "encodeStandard");
994:         VEVideoEncodeSettings.Builder encodeStandard2 = encodePreset.setEncodeStandard(toVEEncodeStandard(encodeStandard));
995:         NLE_ENCODE_PROFILE encodeProfile = nLEVideoEncodeSettings.getEncodeProfile();
996:         Intrinsics.checkNotNullExpressionValue(encodeProfile, "encodeProfile");
997:         VEVideoEncodeSettings.Builder enableRemuxVideoForShoot = encodeStandard2.setEncodeProfile(toNLEVideoEncodeProfile(encodeProfile)).setSwMaxrate(nLEVideoEncodeSettings.getSwMaxrate()).setSupportHwEnc(nLEVideoEncodeSettings.getIsSupportHWEncoder()).setHwBufferEnc(nLEVideoEncodeSettings.getEnableHwBufferEncode()).setEnableRemuxVideoForByteVC(nLEVideoEncodeSettings.getEnableByteVCRemuxVideo()).setEnableRemuxVideo(nLEVideoEncodeSettings.getEnableRemuxVideo()).setEnableRemuxVideoForRotation(nLE
998:         NLEWatermarkParam mWatermarkParam = nLEVideoEncodeSettings.getMWatermarkParam();
999:         Intrinsics.checkNotNullExpressionValue(mWatermarkParam, "mWatermarkParam");
1000:         VEVideoEncodeSettings.Builder resolutionAlignment = enableRemuxVideoForShoot.setWatermarkParam(toVEWatermarkParam(mWatermarkParam)).opRemuxWithCopying(nLEVideoEncodeSettings.getMOptRemuxWithCopy()).setMetaDescription(nLEVideoEncodeSettings.getMDescription()).setMetaComment(nLEVideoEncodeSettings.getMComment()).setCompileSoftInfo(nLEVideoEncodeSettings.getMCompileSoftInfo()).enableRecordingMp4(nLEVideoEncodeSettings.getMRecordingMp4()).enableReEncodeOpt(nLEVideoEncodeSettings.getMReEncode
1001:         VecInt mKeyFramePoints = nLEVideoEncodeSettings.getMKeyFramePoints();
1002:         Intrinsics.checkNotNullExpressionValue(mKeyFramePoints, "mKeyFramePoints");
1003:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = resolutionAlignment.setKeyFramePoints(CollectionsKt.E0(mKeyFramePoints)).setExternalSettings(nLEVideoEncodeSettings.getExternalSettingsJsonStr()).setEnableAvInterLeave(nLEVideoEncodeSettings.getEnableAvInterleave()).enableHdr10BitEncode(nLEVideoEncodeSettings.getEnableHdr10BitEncode()).setVideoInvisibleWatermarkSettings(toVEVideoInvisibleWatermark(nLEVideoEncodeSettings.getMVideoInvisibleWatermark())).build();
1004:         Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "it");
1005:         vEVideoEncodeSettingsBuild.setEnableRemuxVideoRes(nLEVideoEncodeSettings.getEnableRemuxVideoRes());
1006:         vEVideoEncodeSettingsBuild.setEnableInterLeave(nLEVideoEncodeSettings.getEnableInterLeave());
1007:         vEVideoEncodeSettingsBuild.setImageCompileQuality(nLEVideoEncodeSettings.getImageQuality());
1008:         Intrinsics.checkNotNullExpressionValue(vEVideoEncodeSettingsBuild, "VEVideoEncodeSettings.Bu…= imageQuality\n\n        }");
1009:         return vEVideoEncodeSettingsBuild;
1010:     }
1011: 
1012:     public static /* synthetic */ VEVideoEncodeSettings toVEVideoEncodeSettings$default(NLEVideoEncodeSettings nLEVideoEncodeSettings, PlayerScene playerScene, int i, Object obj) {
1013:         if ((i & 1) != 0) {
1014:             playerScene = null;
...
1016:         return toVEVideoEncodeSettings(nLEVideoEncodeSettings, playerScene);
1017:     }
1018: 
1019:     @NotNull
1020:     public static final VEVideoEncodeSettings.ENCODE_PRESET toVEVideoEncodeSettingsPreset(@NotNull NLE_ENCODE_PRESET nle_encode_preset) {
1021:         Intrinsics.checkNotNullParameter(nle_encode_preset, "$this$toVEVideoEncodeSettingsPreset");
1022:         switch (WhenMappings.$EnumSwitchMapping$13[nle_encode_preset.ordinal()]) {
1023:             case 1:
1024:                 return VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_FAST;
1025:             case 2:
1026:                 return VEVideoEncodeSettings.ENCODE_PRESET.ENCODE_LEVEL_FASTER;
1027:             case 3:

### `com/bytedance/ies/nle/mediapublic/util/VideoMetaDataInfo.java`

...
77:         this(null, 0, 0, 0, 0, 0, 0, 0, 0, null, 1023, null);
78:     }
79: 
80:     public VideoMetaDataInfo(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str2) {
81:         Intrinsics.checkNotNullParameter(str, MAP_KEY_PATH);
82:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
83:         this.path = str;
84:         this.width = i;
85:         this.height = i2;
86:         this.rotation = i3;
87:         this.duration = i4;
88:         this.bitrate = i5;
...
156:     }
157: 
158:     @NotNull
159:     public final VideoMetaDataInfo copy(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @NotNull String str2) {
160:         Intrinsics.checkNotNullParameter(str, MAP_KEY_PATH);
161:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
162:         return new VideoMetaDataInfo(str, i, i2, i3, i4, i5, i6, i7, i8, str2);
163:     }
164: 
165:     public boolean equals(@Nullable Object obj) {
166:         if (this == obj) {
167:             return true;

### `com/bytedance/ies/nleeditor/NLEExtKt.java`

...
34: 
35:     @NotNull
36:     public static final String IS_SCENE_CANVAS_DMT = "IS_SCENE_CANVAS_DMT";
37: 
38:     public static final int absHashCode(@NotNull String str) {
39:         Intrinsics.checkParameterIsNotNull(str, "$this$absHashCode");
40:         return Math.abs(str.hashCode());
41:     }
42: 
43:     @Nullable
44:     public static final NLESegmentVideo findNLESegmentVideoByCropFilterIndex(@NotNull NLEModel nLEModel, int i) {
45:         NLESegmentVideo nLESegmentVideo;
...
185:         }
186:         return null;
187:     }
188: 
189:     @Nullable
190:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair(@NotNull NLEModel nLEModel, int i) {
191:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
192:         VecNLETrackSPtr tracks = nLEModel.getTracks();
193:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
194:         for (NLETrack nLETrack : tracks) {
195:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");
196:             VecNLETrackSlotSPtr slots = nLETrack.getSlots();
...
206:         }
207:         return null;
208:     }
209: 
210:     @Nullable
211:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair(@NotNull NLEModel nLEModel, @NotNull String str) {
212:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
213:         Intrinsics.checkParameterIsNotNull(str, "slotName");
214:         VecNLETrackSPtr tracks = nLEModel.getTracks();
215:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
216:         for (NLETrack nLETrack : tracks) {
217:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");
...
226:         }
227:         return null;
228:     }
229: 
230:     @Nullable
231:     public static final Pair<NLETrack, NLETrackSlot> findNLETrackSlotPair2(@NotNull NLEModel nLEModel, @NotNull String str) {
232:         Intrinsics.checkParameterIsNotNull(nLEModel, "workingModel");
233:         Intrinsics.checkParameterIsNotNull(str, "uuid");
234:         VecNLETrackSPtr tracks = nLEModel.getTracks();
235:         Intrinsics.checkExpressionValueIsNotNull(tracks, "workingModel.tracks");
236:         for (NLETrack nLETrack : tracks) {
237:             Intrinsics.checkExpressionValueIsNotNull(nLETrack, "track");

### `com/p002o/zzz/imchat/chat/viewholder/ShareLiveViewHolderV2.java`

...
1070:         if (bGLiveShareMessage3 == null) {
1071:             return;
1072:         }
1073:         gva gvaVarV2 = gva.v(104);
1074:         gvaVarV2.k(shareLiveViewHolderV2.f1716B);
1075:         gvaVarV2.with("source", Integer.valueOf(gva.w())).with("to_uid", Integer.valueOf((int) ((BigoMessage) bGLiveShareMessage3).chatId)).with("directional_msgid", Integer.valueOf((int) (((BigoMessage) bGLiveShareMessage3).sendSeq >> 32))).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m1551u(bGLiveShareMessage3))).with("is_multi_game_share", BGLiveShareMessage.isMultiGameLiveShareMsg(shareLiveViewHolderV2.f1716B) ? "1" : MakeCommonException.ERROR_CODE_OTHER).with("multi_game_type", Integer.va
1076:     }
1077: 
1078:     @Override // video.like.dab
1079:     /* renamed from: a */
1080:     public final void mo1526a(@Nullable CountDownTimer countDownTimer) {
1081:         this.f1717C = countDownTimer;

### `com/p002o/zzz/imchat/groupchat/invite/p005vm/GroupInviteFriendsViewModelImpl$inviteFriends$1.java`

...
94:                 if (this.this$0.mo2143e() == 4) {
95:                     likeBaseReporterWith.with("create_source", new Integer(this.this$0.mo2155v8()));
96:                 }
97:                 likeBaseReporterWith.report();
98:             } else {
99:                 hrp.x("GroupInviteFriendsViewModel", "inviteFriends " + ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getSendFailUidsList() + " error " + ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getResCode());
100:                 if (this.$uids.size() == 1 || (sendFailUidsList = ((GroupChatInvitation.GroupChatInvitationRes) yVar.z()).getSendFailUidsList()) == null || sendFailUidsList.isEmpty()) {
101:                     this.this$0.m2144e9(new AbstractC0822z.a(this.$uids, this.$name));
102:                 } else {
103:                     ArrayList arrayList = new ArrayList();
104:                     ArrayList arrayList2 = new ArrayList();
105:                     List<Uid> list2 = this.$uids;

### `com/p002o/zzz/imchat/inbox/C0988w.java`

...
253:             }
254:             wb2.y yVar = (wb2) objZ;
255:             pyr.z().d("TAG", "");
256:             if (yVar instanceof wb2.z) {
257:                 pyr.z().e("VideoStatusLet", "fetchPrivateAccountContentStatus error");
258:             } else if ((yVar instanceof wb2.y) && ((GetFavoriteVideoList.CheckUnseePriAccountPostResponse) yVar.z()).getResCode() == 0) {
259:                 Map unseeStatusMap = ((GetFavoriteVideoList.CheckUnseePriAccountPostResponse) yVar.z()).getUnseeStatusMap();
260:                 Intrinsics.checkNotNullExpressionValue(unseeStatusMap, "getUnseeStatusMap(...)");
261:                 for (Map.Entry entry : unseeStatusMap.entrySet()) {
262:                     Long l = (Long) entry.getKey();
263:                     Boolean bool = (Boolean) entry.getValue();
264:                     HashMap<Long, Boolean> map = f2921x;

### `com/p002o/zzz/imchat/picture/picloader/PicFileLoader.java`

...
162: 
163:         @Nullable
164:         /* renamed from: z */
165:         public final f43 m2830z(@NotNull nz6 nz6Var, int i, @NotNull vdl vdlVar, @NotNull eob eobVar) {
166:             Bitmap bitmapU;
167:             Intrinsics.checkNotNullParameter(nz6Var, "encodedImage");
168:             Intrinsics.checkNotNullParameter(vdlVar, "qualityInfo");
169:             Intrinsics.checkNotNullParameter(eobVar, "options");
170:             try {
171:                 bitmapU = u02.u(nz6Var, this.f3035z, this.f3034y);
172:             } catch (Throwable th) {
173:                 tjf.x("PicFileLoader", "AllPicImageDecode decode err: " + th.getMessage());

### `com/p007ss/android/ttve/mediacodec/TEAvcEncoder.java`

...
1417:         this.m_lastCodecData = codecDataPoll;
1418:         if (codecDataPoll != null) {
1419:             length = codecDataPoll.data.length;
1420:             this.mPicSendCount++;
1421:         }
1422:         VELogUtil.m2957d(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
1423:         return length;
1424:     }
1425: 
1426:     /* JADX WARN: Code restructure failed: missing block: B:198:0x058a, code lost:
1427:     
1428:         if (r30.configByte != null) goto L205;
...
1906:                 length = codecDataPoll.data.length;
1907:                 this.mPicSendCount++;
1908:             } else {
1909:                 length = 0;
1910:             }
1911:             VELogUtil.m2957d(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
1912:             return length;
1913:         } catch (Exception e5) {
1914:             VELogUtil.m2960e(TAG, VELogUtil.formatLog(TAG, "drainOutputBuffer exception:" + e5.getMessage(), new VELogUtil.LogData[0]));
1915:             return VEResult.TER_MEDIA_CODEC_DEQUEUE_OUTPUT_BUFFER_EXCEPTION;
1916:         }
1917:     }
...
2134:     public void releaseEncoder() throws JSONException {
2135:         TEMonitor.perfLong(0, TEMonitorNewKeys.TE_RECORD_IS_STOP_BEFORE_EXTRA_DATA, this.configByte == null ? 1L : 0L);
2136:         StringBuilder sb = new StringBuilder("TE_RECORD_IS_STOP_BEFORE_EXTRA_DATA: ");
2137:         sb.append(this.configByte == null);
2138:         VELogUtil.m2962i(TAG, sb.toString());
2139:         VELogUtil.m2962i(TAG, "HW_ENCODE AVCQueue = " + this.AVCQueue.size() + ", mPicSendCount = " + this.mPicSendCount + ", mPicBufferCount = " + this.mPicBufferCount + ", mPicEncodeCount = " + this.mPicEncodeCount);
2140:         VELogUtil.m2957d(TAG, "HW_ENCODE releaseEncoder");
2141:         stopEncoder();
2142:         reportEncInfo();
2143:         VELogUtil.m2962i(TAG, "releaseEncoder");
2144:         if (this.mSmartCodec != null) {
2145:             VELogUtil.m2960e(TAG, "release SmartCodec");

### `com/p007ss/android/ttve/mediacodec/TEMediaCodecResourceManager.java`

...
53:                 return true;
54:             }
55:             int i5 = sUsedCodecBlocksSize;
56:             int i6 = i * i2 * i3;
57:             if (i5 + i6 > i4) {
58:                 VELogUtil.m2957d(TAG, "checkCanFastImport is false, sUsedCodecBlocksSize: " + sUsedCodecBlocksSize + ", width: " + i + ", height: " + i2 + ", fps: " + i3);
59:                 return false;
60:             }
61:             if (i5 > 0) {
62:                 int i7 = sSafeLimitSize;
63:                 if (i4 - i7 > 0 && i5 + i6 > i4 - i7) {
64:                     VELogUtil.m2957d(TAG, "checkCanFastImport is false, sUsedCodecBlocksSize: " + sUsedCodecBlocksSize + ", width: " + i + ", height: " + i2 + ", fps: " + i3);
65:                     return false;
66:                 }
67:             }
68:             VELogUtil.m2957d(TAG, "checkCanFastImport is true");
69:             return true;
70:         } catch (Throwable th) {

### `com/p007ss/android/ttve/nativePort/TERecorderInterface.java`

...
149: 
150:     private native int nativeSetSubSurface(long j, Surface surface, int i, int i2);
151: 
152:     private native void nativeSetWaterMark(long j, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);
153: 
154:     private native int nativeStartFollowingShotPreview(long j);
155: 
156:     private native int nativeStartPrePlay(long j);
157: 
158:     private native int nativeStartPreview(long j, Surface surface);
159: 
160:     private native int nativeStartRecord(long j, float f);
161: 
162:     private native int nativeStartRender(long j);
163: 
164:     private native void nativeStopFollowShowRender(long j, boolean z);
165: 
166:     private native int nativeStopFollowingShotPreview(long j);
167: 
168:     private native int nativeStopPrePlay(long j);
169: 
170:     private native int nativeStopPreview(long j, long j2);
171: 
172:     private native int nativeStopPreviewParallel(long j);
...
536:             return;
537:         }
538:         nativeSetWaterMark(j, vEWatermarkParam.waterMarkBitmap, vEWatermarkParam.width, vEWatermarkParam.height, vEWatermarkParam.xOffset, vEWatermarkParam.yOffset, vEWatermarkParam.position.ordinal(), vEWatermarkParam.rotation);
539:     }
540: 
541:     public int startFollowingShotPreview() {
542:         long j = this.mHandle;
543:         if (j == 0) {
544:             return -112;
545:         }
546:         return nativeStartFollowingShotPreview(j);
547:     }
548: 
549:     public int startPrePlay() {
550:         return nativeStartPrePlay(this.mHandle);
551:     }
552: 
...
568:             return;
569:         }
570:         nativeStopFollowShowRender(j, z);
571:     }
572: 
573:     public void stopFollowingShotPreview() {
574:         long j = this.mHandle;
575:         if (j == 0) {
576:             return;
577:         }
578:         nativeStopFollowingShotPreview(j);
579:     }
580: 
581:     public int stopPrePlay() {
582:         return nativeStopPrePlay(this.mHandle);
583:     }
584: 

### `com/p007ss/android/ugc/aweme/mediachoose/VideoCheckInfo.java`

...
48:         if ((i2 & 8) != 0) {
49:             str2 = videoCheckInfo.fileSuffix;
50:         }
51:         String str5 = str2;
52:         if ((i2 & 16) != 0) {
53:             i = videoCheckInfo.errorCode;
54:         }
55:         int i3 = i;
56:         if ((i2 & 32) != 0) {
57:             str3 = videoCheckInfo.errorMsg;
58:         }
59:         return videoCheckInfo.copy(z, str4, j2, str5, i3, str3);
...
100:         }
101:         if (!(obj instanceof VideoCheckInfo)) {
102:             return false;
103:         }
104:         VideoCheckInfo videoCheckInfo = (VideoCheckInfo) obj;
105:         return this.success == videoCheckInfo.success && Intrinsics.areEqual(this.checkerType, videoCheckInfo.checkerType) && this.costTime == videoCheckInfo.costTime && Intrinsics.areEqual(this.fileSuffix, videoCheckInfo.fileSuffix) && this.errorCode == videoCheckInfo.errorCode && Intrinsics.areEqual(this.errorMsg, videoCheckInfo.errorMsg);
106:     }
107: 
108:     /* JADX WARN: Multi-variable type inference failed */
109:     /* JADX WARN: Type inference failed for: r0v1, types: [int] */
110:     /* JADX WARN: Type inference failed for: r0v12 */
111:     /* JADX WARN: Type inference failed for: r0v13 */
...
126:         return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
127:     }
128: 
129:     @NotNull
130:     public String toString() {
131:         return "VideoCheckInfo(success=" + this.success + ", checkerType=" + this.checkerType + ", costTime=" + this.costTime + ", fileSuffix=" + this.fileSuffix + ", errorCode=" + this.errorCode + ", errorMsg=" + this.errorMsg + ")";
132:     }
133: }

### `com/p007ss/android/vesdk/TERecorder.java`

...
707:         } catch (NumberFormatException unused) {
708:             return null;
709:         }
710:     }
711: 
712:     private void _checkForceOutputSize(VEVideoEncodeSettings vEVideoEncodeSettings) {
713:         synchronized (this.mFuncLock) {
714:             try {
715:                 TEFuncProxy tEFuncProxy = this.mFuncProxy;
716:                 if (tEFuncProxy != null && (tEFuncProxy instanceof TEDuetV2Proxy)) {
717:                     VESize outputSize = ((TEDuetV2Proxy) tEFuncProxy).getOutputSize();
718:                     if (outputSize.isValid()) {
...
839:     private void changeVideoOutputSizeViaInner(int i, int i2) throws JSONException {
840:         int nAlign = TEUtils.getNAlign(i, 16, true);
841:         int nAlign2 = TEUtils.getNAlign(i2, 16, true);
842:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings).setVideoRes(nAlign, nAlign2).build();
843:         this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
844:         _checkForceOutputSize(vEVideoEncodeSettingsBuild);
845:         this.mRecorder.changeVideoEncodeSettings(this.mVideoEncodeSettings);
846:         VELogUtil.m2962i(TAG, "changeVideoOutputSizeViaInner: width=" + nAlign + ", height=" + nAlign2);
847:     }
848: 
849:     private void checkDisplaySettings(VEDisplaySettings vEDisplaySettings) {
850:         if (VEConfigCenter.getInstance().getValue(VEConfigKeys.KEY_ENABLE_RECORD_CANVAS_SIZE_OPT, false).booleanValue()) {
...
1870:     }
1871: 
1872:     @Override // com.p007ss.android.vesdk.TERecorderBase
1873:     public void changeVideoEncodeSettings(VEVideoEncodeSettings vEVideoEncodeSettings) {
1874:         this.mVideoEncodeSettings = vEVideoEncodeSettings;
1875:         _checkForceOutputSize(vEVideoEncodeSettings);
1876:         this.mRecorder.changeVideoEncodeSettings(vEVideoEncodeSettings);
1877:     }
1878: 
1879:     @Override // com.p007ss.android.vesdk.TERecorderBase
1880:     public void changeVideoOutputSize(int i, int i2) throws JSONException {
1881:         VELogUtil.m2962i(TAG, "changeOutputVideoSize: width=" + i + ", height=" + i2);
...
1888:                 return;
1889:             }
1890:         }
1891:         VEVideoEncodeSettings vEVideoEncodeSettingsBuild = new VEVideoEncodeSettings.Builder(1, this.mVideoEncodeSettings).setVideoRes(i, i2).build();
1892:         this.mVideoEncodeSettings = vEVideoEncodeSettingsBuild;
1893:         _checkForceOutputSize(vEVideoEncodeSettingsBuild);
1894:         this.mRecorder.changeVideoEncodeSettings(this.mVideoEncodeSettings);
1895:     }
1896: 
1897:     @Override // com.p007ss.android.vesdk.TERecorderBase
1898:     public int[] checkComposerNodeExclusion(String str, String str2) {
1899:         return this.mEffect.checkComposerNodeExclusion(str, str2);
...
5507:             _startCameraPreview(this.mCameraPreview, true);
5508:         }
5509:     }
5510: 
5511:     @Override // com.p007ss.android.vesdk.TERecorderBase
5512:     public int startFollowingShotPreview() {
5513:         return this.mRecorder.startFollowingShotPreview();
5514:     }
5515: 
5516:     @Override // com.p007ss.android.vesdk.TERecorderBase
5517:     public int startPlayTrack(int i, int i2) {
5518:         return this.mRecorder.setPlayTrackStatus(i, i2, 0, -1L, false);
5519:     }
...
5719:     public void stopFollowShowRender(boolean z) {
5720:         this.mRecorder.stopFollowShowRender(z);
5721:     }
5722: 
5723:     @Override // com.p007ss.android.vesdk.TERecorderBase
5724:     public void stopFollowingShotPreview() {
5725:         this.mRecorder.stopFollowingShotPreview();
5726:     }
5727: 
5728:     @Override // com.p007ss.android.vesdk.TERecorderBase
5729:     public int stopPrePlay(VEListener.VECallListener vECallListener) {
5730:         this.mCanSetBgm = true;
5731:         return stopPrePlay(vECallListener, new VEPrePlayStopParams.Builder().setSync(false).build());

### `com/p007ss/android/vesdk/TERecorderBase.java`

...
1582:     }
1583: 
1584:     public void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
1585:     }
1586: 
1587:     public int startFollowingShotPreview() {
1588:         return 0;
1589:     }
1590: 
1591:     public void startMediaRecord(@NonNull String str, @NonNull ICameraCapture iCameraCapture) throws IOException {
1592:     }
1593: 
...
1651:     }
1652: 
1653:     public void stopFollowShowRender(boolean z) {
1654:     }
1655: 
1656:     public void stopFollowingShotPreview() {
1657:     }
1658: 
1659:     public void stopMediaRecord(@NonNull ICameraCapture iCameraCapture) {
1660:     }
1661: 
1662:     public int stopPrePlay(VEListener.VECallListener vECallListener) {

### `com/p007ss/android/vesdk/VEEditor.java`

...
3738:         vEEditor.miFrameCount = i;
3739:         return i;
3740:     }
3741: 
3742:     private void addCopyright() throws NoSuchAlgorithmException {
3743:         String strGenerateMd5Checkcode = DigestUtils.generateMd5Checkcode(Build.MODEL.toLowerCase());
3744:         VELogUtil.m2967w(TAG, "addCopyright... ");
3745:         this.mVideoEditor.addMetaData("copyright", strGenerateMd5Checkcode);
3746:     }
3747: 
3748:     private String addFileInfoCache(String str) {
3749:         synchronized (this) {
3750:             try {
3751:                 if (TextUtils.isEmpty(str)) {
...
4252:                 jSONObject.put("aTrimOut", iArr4 != null ? Arrays.toString(iArr4) : "");
4253:                 jSONObject.put("videoSpeed", fArr != null ? Arrays.toString(fArr) : "");
4254:                 jSONObject.put("audioSpeed", fArr2 != null ? Arrays.toString(fArr2) : "");
4255:                 jSONObject.put("rotate", rotate_degreeArr != null ? Arrays.toString(rotate_degreeArr) : "");
4256:                 jSONObject.put("videoOutRes", video_ratio.name());
4257:                 jSONObject.put("cacheCheckTime", MakeCommonException.ERROR_CODE_OTHER);
4258:                 jSONObject.put("createSceneTime", "" + (System.currentTimeMillis() - this.mlInitTimeMS));
4259:                 StringBuilder sb = new StringBuilder("");
4260:                 sb.append(this.miCacheHitCount / (this.miCacheMissCount + r7));
4261:                 jSONObject.put("hitRate", sb.toString());
4262:                 jSONObject.put(ApplogUtils.VESDK_EVENT_RESULT_CODE_KEY, iInitVideoEditor2);
4263:                 ApplogUtils.onEvent(ApplogUtils.VESDK_EVENT_EDITOR_INIT_VIDEO, jSONObject, ApplogUtils.EVENT_TYPE_BUSINESS);
...
6373:                 jSONObject.put("aTrimOut", "");
6374:                 jSONObject.put("videoSpeed", "");
6375:                 jSONObject.put("audioSpeed", "");
6376:                 jSONObject.put("rotate", "");
6377:                 jSONObject.put("videoOutRes", video_ratio.name());
6378:                 jSONObject.put("cacheCheckTime", MakeCommonException.ERROR_CODE_OTHER);
6379:                 jSONObject.put("createSceneTime", "" + (System.currentTimeMillis() - this.mlInitTimeMS));
6380:                 StringBuilder sb = new StringBuilder("");
6381:                 sb.append(this.miCacheHitCount / (this.miCacheMissCount + r6));
6382:                 jSONObject.put("hitRate", sb.toString());
6383:                 jSONObject.put(ApplogUtils.VESDK_EVENT_RESULT_CODE_KEY, iInitVideoEditor);
6384:                 ApplogUtils.onEvent(ApplogUtils.VESDK_EVENT_EDITOR_INIT_VIDEO, jSONObject, ApplogUtils.EVENT_TYPE_BUSINESS);

### `com/p007ss/android/vesdk/VERecorder.java`

...
3413: 
3414:     public void startCameraPreview(ICameraPreview iCameraPreview, boolean z) {
3415:         this.mRecorder.startCameraPreview(iCameraPreview, z);
3416:     }
3417: 
3418:     public int startFollowingShotPreview() {
3419:         return this.mRecorder.startFollowingShotPreview();
3420:     }
3421: 
3422:     public void startMediaRecord(@NonNull String str, @NonNull ICameraCapture iCameraCapture) throws IOException {
3423:         this.mRecorder.startMediaRecord(str, iCameraCapture);
3424:     }
3425: 
...
3555: 
3556:     public void stopFollowShowRender(boolean z) {
3557:         this.mRecorder.stopFollowShowRender(z);
3558:     }
3559: 
3560:     public void stopFollowingShotPreview() {
3561:         this.mRecorder.stopFollowingShotPreview();
3562:     }
3563: 
3564:     @RequiresApi(api = 18)
3565:     public void stopMediaRecord(ICameraCapture iCameraCapture) {
3566:         this.mRecorder.stopMediaRecord(iCameraCapture);
3567:     }

### `com/p007ss/android/vesdk/utils/DigestUtils.java`

...
17:             return false;
18:         }
19:         return (str2.substring(0, 12) + md5Hex(str2.substring(0, 12) + str).substring(12, 32)).equals(str2);
20:     }
21: 
22:     public static String generateMd5Checkcode(String str) throws NoSuchAlgorithmException {
23:         String strMd5Hex = md5Hex(System.currentTimeMillis() + "");
24:         return strMd5Hex.substring(0, 12) + md5Hex(strMd5Hex.substring(0, 12) + str).substring(12, 32);
25:     }
26: 
27:     public static byte[] hexStringToBytes(String str) throws IllegalArgumentException {
28:         if (str == null || str.length() % 2 == 1) {

### `com/p007ss/ugc/android/editor/track/control/MultiTrackController.java`

...
68: import video.like.msp;
69: import video.like.mtp;
70: import video.like.nk8;
71: import video.like.ntp;
72: import video.like.oho;
73: import video.like.otp;
74: import video.like.pl5;
75: import video.like.ptp;
76: import video.like.pv4;
77: import video.like.smm;
78: import video.like.ueh;
79: import video.like.vom;
...
905:                 }
906:                 this.this$0.m3066k().refreshUI();
907:             }
908:         }, 1));
909:         g gVarM19539gk = ptpVar.m19539gk();
910:         final Function1<otp, Unit> function1 = new Function1<otp, Unit>() { // from class: com.ss.ugc.android.editor.track.control.MultiTrackController$initObserve$2
911:             {
912:                 super(1);
913:             }
914: 
915:             public /* bridge */ /* synthetic */ Object invoke(Object obj) {
916:                 invoke((otp) obj);
917:                 return Unit.z;
918:             }
919: 
920:             public final void invoke(otp otpVar) {
921:                 jkf jkfVar = jkf.f18769z;
922:                 MultiTrackController.m3052e(this.this$0);
923:                 jkf.m17815z("MultiTrackController", "maxTimeState changed: " + otpVar);
924:                 this.this$0.m3066k().setTimeState(otpVar.m19174y(), otpVar.m19175z());
925:                 this.this$0.m3066k().tryRefreshLimitBg(otpVar.m19174y() / ((long) 1000));
926:                 long jM19174y = otpVar.m19174y() - otpVar.m19175z();
927:                 C1626y c1626y = this.this$0.f3342u;
928:                 if (c1626y == null) {
929:                     Intrinsics.throwUninitializedPropertyAccessException("mainTrackController");
930:                     c1626y = null;
931:                 }
932:                 c1626y.m3117w(jM19174y);
...
1008:                     if (dropFrameRequest3 != null) {
1009:                         dropFrameRequest3.m3539u(listM16311y);
1010:                     }
1011:                     TrackPanel trackPanelM3066k = multiTrackController.m3066k();
1012:                     MultiTrackController.C1624z c1624z = multiTrackController.f3336j;
1013:                     otp otpVar = (otp) multiTrackController.m3067l().m19539gk().getValue();
1014:                     trackPanelM3066k.setDropTrack(listM16311y, c1624z, otpVar != null ? otpVar.m19174y() : 0L);
1015:                     multiTrackController.f3343v.m3427Yj(false);
1016:                 }
1017:             }
1018:         };
1019:         uehVarM19536dk.observe(fragmentActivity, new g1i() { // from class: video.like.f5h
1020:             public final void onChanged(Object obj) {

### `com/p007ss/ugc/android/editor/track/utils/MediaUtil.java`

...
346:                         int i14 = iArr[6];
347:                         int i15 = iArr[7];
348:                         int i16 = iArr[8];
349:                         int i17 = iArr[3];
350:                         String videoEncodeTypeByID = VEUtils.getVideoEncodeTypeByID(i16);
351:                         Intrinsics.checkNotNullExpressionValue(videoEncodeTypeByID, "getVideoEncodeTypeByID(...)");
352:                         g8rVar = new g8r(str, i, i2, i11, i3, i12, i13, i14, i15, i16, i17, videoEncodeTypeByID, iArr[9]);
353:                     }
354:                 }
355:                 f3899y.put(str, g8rVar);
356:             }
357:         } finally {

### `com/volcengine/auth/api/EOAuthErrCode.java`

...
24:     public static final EOAuthErrCode EO_AUTH_SUBFILE_INVALID = new EOAuthErrCode("EO_AUTH_SUBFILE_INVALID", 7, 7);
25:     public static final EOAuthErrCode EO_AUTH_ID_NOT_MATCH = new EOAuthErrCode("EO_AUTH_ID_NOT_MATCH", 8, 8);
26:     public static final EOAuthErrCode EO_AUTH_NO_FUNC = new EOAuthErrCode("EO_AUTH_NO_FUNC", 9, 9);
27:     public static final EOAuthErrCode EO_AUTH_NETWORK_ERROR = new EOAuthErrCode("EO_AUTH_NETWORK_ERROR", 10, 10);
28:     public static final EOAuthErrCode EO_AUTH_GET_AUTHMSG_ERROR = new EOAuthErrCode("EO_AUTH_GET_AUTHMSG_ERROR", 11, 11);
29:     public static final EOAuthErrCode EO_AUTH_MD5_CHECK_FAILED = new EOAuthErrCode("EO_AUTH_MD5_CHECK_FAILED", 12, 12);
30:     public static final EOAuthErrCode EO_AUTH_DL_FILE_ERR = new EOAuthErrCode("EO_AUTH_DL_FILE_ERR", 13, 13);
31:     public static final EOAuthErrCode EO_AUTH_UNKNOWN = new EOAuthErrCode("EO_AUTH_UNKNOWN", 14, 14);
32:     public static final EOAuthErrCode EO_AUTH_PARSE_EXCEPTION = new EOAuthErrCode("EO_AUTH_PARSE_EXCEPTION", 15, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD);
33: 
34:     private static final /* synthetic */ EOAuthErrCode[] $values() {
35:         return new EOAuthErrCode[]{EO_SUCCESS, EO_AUTH_CONFIG_INCORRECT, EO_AUTH_FILE_NOT_FOUND, EO_AUTH_FILE_TYPE_INCORRECT, EO_AUTH_FILE_VERSION_NOT_SUPPORT, EO_AUTH_FILE_CONTENT_INCOMPLETE, EO_AUTH_EXPIRED, EO_AUTH_SUBFILE_INVALID, EO_AUTH_ID_NOT_MATCH, EO_AUTH_NO_FUNC, EO_AUTH_NETWORK_ERROR, EO_AUTH_GET_AUTHMSG_ERROR, EO_AUTH_MD5_CHECK_FAILED, EO_AUTH_DL_FILE_ERR, EO_AUTH_UNKNOWN, EO_AUTH_PARSE_EXCEPTION};

### `com/volcengine/auth/core/EOAuthManager.java`

...
162:         /* renamed from: z */
163:         @NotNull
164:         private final EOAuthErrCode f4376z;
165: 
166:         public C1747z(@NotNull EOAuthErrCode eOAuthErrCode, @NotNull String str) {
167:             Intrinsics.checkNotNullParameter(eOAuthErrCode, "errCode");
168:             Intrinsics.checkNotNullParameter(str, "msg");
169:             this.f4376z = eOAuthErrCode;
170:             this.f4375y = str;
171:         }
172: 
173:         public final boolean equals(@Nullable Object obj) {

### `com/volcengine/easyeditor/impl/C1781y.java`

...
31: /* loaded from: /tmp/likee-dex/classes21.dex */
32: public final class C1781y extends go1 implements sxa {
33:     @Override // video.like.sxa
34:     /* renamed from: R */
35:     public final void mo3768R(@NotNull ch6 ch6Var) {
36:         Intrinsics.checkNotNullParameter(ch6Var, "encoderLisenter");
37:         m16981w1().getMediaRuntimeApi().setEncoderListener(ch6Var);
38:     }
39: 
40:     /* renamed from: T0 */
41:     public final void m3769T0(@NotNull final String str, @Nullable final Long l, int i, int i2, @Nullable final Function2 function2) {
42:         Intrinsics.checkNotNullParameter(str, "savePath");

### `com/volcengine/easyeditor/impl/ImportImpl.java`

...
95:         return (NLETrack) this.f4439v.getValue();
96:     }
97: 
98:     /* renamed from: B1 */
99:     private final ArrayList m3762B1(long j, ArrayList arrayList) {
100:         NLETrackSlot nLETrackSlotPrevious;
101:         nz0 nz0VarM20199v;
102:         bdb bdbVarM3718I;
103:         bdb bdbVarM3718I2;
104:         jkf jkfVar = jkf.f18769z;
105:         jkf.m17813x(m16982x1(), "importMedias begin......");
106:         NLEModel model = m16980v1().getModel();
...
118:         VecNLETrackSlotSPtr sortedSlots2 = m3761A1().getSortedSlots();
119:         Intrinsics.checkNotNullExpressionValue(sortedSlots2, "getSortedSlots(...)");
120:         ListIterator<NLETrackSlot> listIterator = sortedSlots2.listIterator(sortedSlots2.size());
121:         while (true) {
122:             if (!listIterator.hasPrevious()) {
123:                 nLETrackSlotPrevious = null;
124:                 break;
125:             }
126:             nLETrackSlotPrevious = listIterator.previous();
127:             if (nLETrackSlotPrevious.getEndTime() <= j) {
128:                 break;
129:             }
130:         }
131:         NLETrackSlot nLETrackSlot2 = nLETrackSlotPrevious;
132:         Iterator it = arrayList.iterator();
133:         long endTime = j;
134:         while (it.hasNext()) {
135:             Object next = it.next();
136:             int i2 = i + 1;
137:             if (i < 0) {

### `com/volcengine/effectone/editorui/external/EOExportManager.java`

...
250:         this.eoExporter.m4236j(str, th6Var, rhaVar);
251:     }
252: 
253:     public final void exportVideoWithNleSetting(@NotNull String str, @NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @Nullable rha rhaVar) {
254:         Intrinsics.checkNotNullParameter(str, "outputPath");
255:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "nleVideoEncodeSettings");
256:         this.eoExporter.m4237k(str, nLEVideoEncodeSettings, rhaVar);
257:     }
258: 
259:     @Nullable
260:     public final EOExportModel getEOExportModel() {
261:         return this.eoExporter.m4240n();

### `com/volcengine/effectone/editorui/external/impl/EOExportManagerImpl.java`

...
798:         sxa mediaRuntimeApi;
799:         EditorManager editorManager;
800:         Unit unit;
801:         INLEMediaRuntime mediaRuntimeApi2;
802:         Intrinsics.checkNotNullParameter(str, "outputPath");
803:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "nleVideoEncodeSettings");
804:         jkf jkfVar = jkf.f18769z;
805:         jkf.m17815z("EOEditorManagerImpl", "export bps is " + nLEVideoEncodeSettings.getBps());
806:         File file = new File(str);
807:         if (file.exists()) {
808:             boolean zCanWrite = file.canWrite();
809:             boolean z = !zCanWrite;

### `com/volcengine/effectone/editorui/sticker/album/CropImageActivityNew.java`

...
115:                     if (cropImageView3 == null) {
116:                         Intrinsics.throwUninitializedPropertyAccessException("cropImageView");
117:                     } else {
118:                         cropImageView = cropImageView3;
119:                     }
120:                     Intrinsics.checkNotNull(bitmapDecodeStream);
121:                     cropImageView.setImageBitmap(bitmapDecodeStream);
122:                 } catch (Throwable th) {
123:                     th = th;
124:                     inputStream = inputStreamOpenInputStream;
125:                     try {
126:                         jkf jkfVar = jkf.f18769z;

### `io/reactivex/internal/operators/parallel/ParallelReduceFull$ParallelReduceFullMainSubscriber.java`

...
10: import video.like.rio;
11: 
12: /* loaded from: /tmp/likee-dex/classes21.dex */
13: final class ParallelReduceFull$ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
14:     private static final long serialVersionUID = -5370107872170712765L;
15:     final AtomicReference<ParallelReduceFull$SlotPair<T>> current;
16:     final AtomicReference<Throwable> error;
17:     final or1<T, T, T> reducer;
18:     final AtomicInteger remaining;
19:     final ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] subscribers;
20: 
21:     ParallelReduceFull$ParallelReduceFullMainSubscriber(rio<? super T> rioVar, int i, or1<T, T, T> or1Var) {
...
30:         this.subscribers = parallelReduceFull$ParallelReduceFullInnerSubscriberArr;
31:         this.reducer = or1Var;
32:         this.remaining.lazySet(i);
33:     }
34: 
35:     ParallelReduceFull$SlotPair<T> addValue(T t) {
36:         ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair;
37:         int iTryAcquireSlot;
38:         while (true) {
39:             parallelReduceFull$SlotPair = this.current.get();
40:             if (parallelReduceFull$SlotPair == null) {
41:                 ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair2 = new ParallelReduceFull$SlotPair<>();
42:                 AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference = this.current;
43:                 while (!atomicReference.compareAndSet(null, parallelReduceFull$SlotPair2)) {
44:                     if (atomicReference.get() != null) {
45:                         break;
46:                     }
47:                 }
48:                 parallelReduceFull$SlotPair = parallelReduceFull$SlotPair2;
49:             }
50:             iTryAcquireSlot = parallelReduceFull$SlotPair.tryAcquireSlot();
51:             if (iTryAcquireSlot >= 0) {
52:                 break;
53:             }
54:             AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference2 = this.current;
55:             while (!atomicReference2.compareAndSet(parallelReduceFull$SlotPair, null) && atomicReference2.get() == parallelReduceFull$SlotPair) {
56:             }
57:         }
58:         if (iTryAcquireSlot == 0) {
59:             parallelReduceFull$SlotPair.first = t;
60:         } else {
61:             parallelReduceFull$SlotPair.second = t;
62:         }
63:         if (!parallelReduceFull$SlotPair.releaseSlot()) {
64:             return null;
65:         }
66:         AtomicReference<ParallelReduceFull$SlotPair<T>> atomicReference3 = this.current;
67:         while (!atomicReference3.compareAndSet(parallelReduceFull$SlotPair, null) && atomicReference3.get() == parallelReduceFull$SlotPair) {
68:         }
69:         return parallelReduceFull$SlotPair;
70:     }
71: 
72:     @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, video.like.zio
73:     public void cancel() {
74:         for (ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> parallelReduceFull$ParallelReduceFullInnerSubscriber : this.subscribers) {
75:             parallelReduceFull$ParallelReduceFullInnerSubscriber.cancel();
...
77:     }
78: 
79:     void innerComplete(T t) {
80:         if (t != null) {
81:             while (true) {
82:                 ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPairAddValue = addValue(t);
83:                 if (parallelReduceFull$SlotPairAddValue == null) {
84:                     break;
85:                 }
86:                 try {
87:                     t = this.reducer.apply(parallelReduceFull$SlotPairAddValue.first, parallelReduceFull$SlotPairAddValue.second);
88:                     c0i.m15783x(t, "The reducer returned a null value");
89:                 } catch (Throwable th) {
90:                     kel.m17981w(th);
91:                     innerError(th);
92:                     return;
93:                 }
94:             }
95:         }
96:         if (this.remaining.decrementAndGet() == 0) {
97:             ParallelReduceFull$SlotPair<T> parallelReduceFull$SlotPair = this.current.get();
98:             this.current.lazySet(null);
99:             if (parallelReduceFull$SlotPair != null) {
100:                 complete(parallelReduceFull$SlotPair.first);
101:             } else {
102:                 this.downstream.onComplete();
103:             }
104:         }
105:     }
106: 

### `io/reactivex/internal/operators/parallel/ParallelReduceFull$SlotPair.java`

...
1: package io.reactivex.internal.operators.parallel;
2: 
3: import java.util.concurrent.atomic.AtomicInteger;
4: 
5: /* loaded from: /tmp/likee-dex/classes21.dex */
6: final class ParallelReduceFull$SlotPair<T> extends AtomicInteger {
7:     private static final long serialVersionUID = 473971317683868662L;
8:     T first;
9:     final AtomicInteger releaseIndex = new AtomicInteger();
10:     T second;
11: 
12:     ParallelReduceFull$SlotPair() {
13:     }
14: 
15:     boolean releaseSlot() {
16:         return this.releaseIndex.incrementAndGet() == 2;
17:     }
18: 

### `p018s/p019b/p020p/ProfileMoreDialog.java`

...
711:         if (mg5Var23 == null) {
712:             Intrinsics.throwUninitializedPropertyAccessException("binding");
713:             mg5Var23 = null;
714:         }
715:         ConstraintLayout constraintLayout15 = mg5Var23.u;
716:         Intrinsics.checkNotNullExpressionValue(constraintLayout15, "layoutQrCode");
717:         constraintLayout15.setOnClickListener(new ViewOnClickListenerC3323b(constraintLayout15, 200L, this));
718:         mg5 mg5Var24 = this.binding;
719:         if (mg5Var24 == null) {
720:             Intrinsics.throwUninitializedPropertyAccessException("binding");
721:         } else {
722:             mg5Var2 = mg5Var24;

### `p018s/p019b/p020p/decoration/UserDecorationRepository$checkVideoPropsSwitch$1.java`

...
79:                 }
80:                 u.y(obj);
81:                 yVar = (wb2) obj;
82:                 if (!(yVar instanceof wb2.y)) {
83:                     wb2.y yVar2 = yVar;
84:                     if (((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode() == 0) {
85:                         if (((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getFuncOpen() != 1 && ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getHasProps() != 1) {
86:                             z = false;
87:                         }
88:                         z.x().C9.a(z);
89:                         hrp.u("UserDecorationRepository", "CheckVideoPropsSwitchReq resCode=" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode() + ", funcOpen:" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getFuncOpen() + ", hasProps:" + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getHasProps());
90:                     } else {
91:                         hrp.x("UserDecorationRepository", "CheckVideoPropsSwitchReq failed! resCode = " + ((UserDecoration.CheckVideoPropsSwitchRes) yVar2.z()).getRescode());
92:                     }
93:                 } else if (yVar instanceof wb2.z) {
94:                     hrp.x("UserDecorationRepository", "CheckVideoPropsSwitchReq failed! res = " + ((wb2.z) yVar).z());
95:                 } else {
96:                     int i2 = xc3.z;
97:                 }

### `p018s/p019b/p020p/decoration/like/ProfileBackgroundLikeViewModel$sendBackgroundLikeProto$1.java`

...
147:                 str = "sendBackgroundLikeProto CResult Error: ";
148:                 result = obj;
149:             }
150:             wb2.y yVar = (wb2) result;
151:             if (yVar instanceof wb2.y) {
152:                 hrp.z("ProfileBackgroundLikeViewModel", "sendBackgroundLikeProto CResult Success: " + ((UserShieldKeywords.SetBackgroundLikeResponse) yVar.z()).getRescode());
153:                 if (((UserShieldKeywords.SetBackgroundLikeResponse) yVar.z()).getRescode() == 0) {
154:                     final ProfileBackgroundLikeViewModel profileBackgroundLikeViewModel2 = this.this$0;
155:                     if (i == 0) {
156:                         z = false;
157:                     }
158:                     qdp.w(new Runnable() { // from class: s.b.p.decoration.like.x

### `p018s/p019b/p020p/decoration/preview/ProfileBackgroundPreviewViewModel$tryToUseBackground$1.java`

...
123:                 }
124:                 u.y(obj);
125:             }
126:             wb2.y yVar = (wb2) obj;
127:             if (yVar instanceof wb2.y) {
128:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Success: " + ((UserDbgwBasePb.SetUserDressupResponse) yVar.z()).getRescode());
129:                 ProfileBackgroundPreviewViewModel profileBackgroundPreviewViewModel2 = this.this$0;
130:                 profileBackgroundPreviewViewModel2.emit(profileBackgroundPreviewViewModel2.m7566Yj(), new Integer(((UserDbgwBasePb.SetUserDressupResponse) yVar.z()).getRescode()));
131:             } else if (yVar instanceof wb2.z) {
132:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Error: " + ((wb2.z) yVar).z());
133:             } else {
134:                 hrp.z("ProfileBackgroundPreviewViewModel", "sendBackgroundLikeProto CResult Error: unknown");

### `p018s/p019b/p020p/header/ProfileHeaderViewComponent.java`

...
1858:         });
1859:         this.f8781R = kotlin.x.y(new Function0<String>() { // from class: s.b.p.header.ProfileHeaderViewComponent$country$2
1860:             @NotNull
1861:             public final String invoke() {
1862:                 String strG = Utils.g(gn0.w());
1863:                 Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
1864:                 String upperCase = strG.toUpperCase(Locale.ROOT);
1865:                 Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
1866:                 return upperCase;
1867:             }
1868:         });
1869:         this.f8785V = -1;
...
1932:         boolean zM7576Da = m7576Da();
1933:         View view2 = xlrVarM21738w.f24966T;
1934:         ImageView imageView = xlrVarM21738w.f24976l;
1935:         boolean zY1 = false;
1936:         if (zM7576Da) {
1937:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1938:             imageView.setVisibility(0);
1939:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1940:             view2.setVisibility(0);
1941:             imageView.setOnClickListener(companionProxyClickListener);
1942:             view2.setOnClickListener(companionProxyClickListener);
1943:         } else {
1944:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1945:             imageView.setVisibility(8);
1946:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1947:             view2.setVisibility(8);
1948:         }
1949:         this.f8802l = xlrVarM21738w;
1950:         yYAvatarView.getYYAvatar().setOnClickListener((CompanionProxyClickListener) kqdVarY.getValue());
1951:         Drawable drawableV = oqh.v(2131236722);
1952:         if (Build.VERSION.SDK_INT >= 23) {

### `p018s/p019b/p020p/header/ProfileLiveHeaderViewComponent.java`

...
1842:         });
1843:         this.f8848L = kotlin.x.y(new Function0<String>() { // from class: s.b.p.header.ProfileLiveHeaderViewComponent$country$2
1844:             @NotNull
1845:             public final String invoke() {
1846:                 String strG = Utils.g(gn0.w());
1847:                 Intrinsics.checkNotNullExpressionValue(strG, "getCountryCode(...)");
1848:                 String upperCase = strG.toUpperCase(Locale.ROOT);
1849:                 Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
1850:                 return upperCase;
1851:             }
1852:         });
1853:         this.f8853Q = kotlin.x.y(new Function0<mbm>() { // from class: s.b.p.header.ProfileLiveHeaderViewComponent$richIdentificationPullVm$2
...
1892:             }
1893:         });
1894:         boolean zY1 = false;
1895:         if (m7779za()) {
1896:             ImageView imageView = ylrVarM21956w.f25419p;
1897:             Intrinsics.checkNotNullExpressionValue(imageView, "icQrCode");
1898:             imageView.setVisibility(0);
1899:             ImageView imageView2 = ylrVarM21956w.f25419p;
1900:             Intrinsics.checkNotNullExpressionValue(imageView2, "icQrCode");
1901:             imageView2.setVisibility(0);
1902:             View view2 = ylrVarM21956w.f25405K;
1903:             Intrinsics.checkNotNullExpressionValue(view2, "vQrcodeDivider");
1904:             view2.setVisibility(0);
1905:             ylrVarM21956w.f25419p.setOnClickListener(companionProxyClickListener);
1906:             ylrVarM21956w.f25405K.setOnClickListener(companionProxyClickListener);
1907:         } else {
1908:             ImageView imageView3 = ylrVarM21956w.f25419p;
1909:             Intrinsics.checkNotNullExpressionValue(imageView3, "icQrCode");
1910:             imageView3.setVisibility(8);
1911:             View view3 = ylrVarM21956w.f25405K;
1912:             Intrinsics.checkNotNullExpressionValue(view3, "vQrcodeDivider");
1913:             view3.setVisibility(8);
1914:         }
1915:         LikeAutoResizeTextViewCompat likeAutoResizeTextViewCompat = ylrVarM21956w.f25403I;
1916:         Intrinsics.checkNotNullExpressionValue(likeAutoResizeTextViewCompat, "tvSubname");
1917:         omr.x(likeAutoResizeTextViewCompat);
1918:         ylrVarM21956w.f25403I.setMinTextSize(9);

### `p018s/p019b/p020p/page/BaseProfilePageView.java`

...
1107:         }
1108:     }
1109: 
1110:     /* renamed from: g0 */
1111:     public final void m8015g0(@NotNull String str) {
1112:         Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, VEEditor.MVConsts.TYPE_TEXT);
1113:         w4b w4bVar = this.f9037g;
1114:         if (w4bVar != null) {
1115:             ((ProfilePanelHeaderViewComponent) w4bVar).m7845Y0(MakeCommonException.ERROR_CODE_OTHER);
1116:         }
1117:     }
1118: 
...
1124:         }
1125:     }
1126: 
1127:     /* renamed from: h0 */
1128:     public final void m8017h0(@NotNull String str) {
1129:         Intrinsics.checkNotNullParameter(MakeCommonException.ERROR_CODE_OTHER, VEEditor.MVConsts.TYPE_TEXT);
1130:         w4b w4bVar = this.f9037g;
1131:         if (w4bVar != null) {
1132:             ((ProfilePanelHeaderViewComponent) w4bVar).m7846Z0(MakeCommonException.ERROR_CODE_OTHER);
1133:         }
1134:     }
1135: 

### `p018s/p019b/p020p/page/UserProfilePage.java`

...
311:                 try {
312:                     yk3.O(userInfoStruct.getName());
313:                     yk3.N(userInfoStruct.middleHeadUrl);
314:                     yk3.H(userInfoStruct.bigHeadUrl);
315:                     yk3.I(userInfoStruct.bigoId);
316:                     int i2 = userInfoStruct.interestBirthYear;
317:                     dhb dhbVarG = vbs.G();
318:                     if (dhbVarG != null) {
319:                         try {
320:                             dhbVarG.p9(i2);
321:                         } catch (RemoteException unused) {
322:                         }

### `p018s/p021f/p022s/subscribe/SubscribeRepository.java`

...
451:         zVarNewBuilder.w(c6330x2.m21287z());
452:         zVarNewBuilder.f(c6330x2.m21281a());
453:         zVarNewBuilder.a(c6330x2.m21284w());
454:         zVarNewBuilder.d(c6330x2.m21282u());
455:         String strEncodeToString = Base64.encodeToString(tc0.y(yk3.B().toString()), 2);
456:         Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
457:         String strX = a2b.x(yk3.e());
458:         Intrinsics.checkNotNullExpressionValue(strX, "getIpString(...)");
459:         String strU = yk3.u();
460:         if (strU == null) {
461:             strU = "";
462:         }

### `p018s/p021f/p022s/subscribe/SubscribeViewModel$preOrder$1$1.java`

...
54:         }
55: 
56:         @Override // video.like.q2k
57:         /* renamed from: z */
58:         public final void mo8411z(@NotNull String str) {
59:             Intrinsics.checkNotNullParameter(str, "bizCode");
60:             hrp.u("SubscribeViewModel", "paymentFlow success bizCode = ".concat(str));
61:             SubscribeViewModel subscribeViewModel = this.f9383z;
62:             subscribeViewModel.emit(subscribeViewModel.f9326B, Boolean.TRUE);
63:         }
64:     }
65: 

### `p018s/p021f/p022s/unsubscribe/viewmodel/UnsubscribeDiamondViewModel$doUnsubscribe$1.java`

...
43:     Object L$2;
44:     Object L$3;
45:     int label;
46:     final /* synthetic */ C3747v this$0;
47: 
48:     @SourceDebugExtension({"SMAP\nProtoSourceExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt$ensureSendSuspendWithErrorCode$2$2\n*L\n1#1,315:1\n*E\n"})
49:     /* renamed from: s.f.s.unsubscribe.viewmodel.UnsubscribeDiamondViewModel$doUnsubscribe$1$z */
50:     public static final class C3745z extends y5m<rni> {
51:         final /* synthetic */ String $TAG;
52:         final /* synthetic */ oh2 $continuation;
53:         final /* synthetic */ k5b $request;
54: 
...
120:             final String str = "ProtoSourceExt";
121:             this.L$3 = "ProtoSourceExt";
122:             this.label = 1;
123:             c cVar = new c(z.x(this), 1);
124:             cVar.initCancellability();
125:             cVar.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: s.f.s.unsubscribe.viewmodel.UnsubscribeDiamondViewModel$doUnsubscribe$1$invokeSuspend$$inlined$ensureSendSuspendWithErrorCode$default$1
126:                 /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
127:                 {
128:                     super(1);
129:                 }
130: 
131:                 public /* bridge */ /* synthetic */ Object invoke(Object obj2) {

### `p034x/p035m/p036a/sendpanel/C6564v.java`

...
11:     }
12: 
13:     /* renamed from: u */
14:     public final void m22326u(int i) {
15:         SendStarPanelViewModelImpl.f25928i.getClass();
16:         tjf.x(SendStarPanelViewModelImpl.f25929j, "OnAddFollowFailed, failCode = " + i);
17:     }
18: 
19:     /* renamed from: v */
20:     public final void m22327v() {
21:     }
22: }

### `p034x/p035m/p036a/sendpanel/SplRankDisplayViewModelImpl$onAction$1.java`

...
74:         if (yVar instanceof wb2.z) {
75:             tjf.x("SendStarPanelViewModelImpl", "FetchRankInfo error");
76:         } else if (yVar instanceof wb2.y) {
77:             wb2.y yVar2 = yVar;
78:             if (((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getResCode() != 0) {
79:                 tjf.x("SendStarPanelViewModelImpl", "FetchRankInfo success, but resCode = " + ((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getResCode());
80:                 return Unit.z;
81:             }
82:             SplRankDisplayViewModelImpl splRankDisplayViewModelImpl = this.this$0;
83:             splRankDisplayViewModelImpl.emit(splRankDisplayViewModelImpl.m22232ak(), new Long(((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getTotalUserCount()));
84:             List userInfosList = ((SuperLike.GetPostRecvSuperlikeRankResponse) yVar2.z()).getUserInfosList();
85:             List list = userInfosList;

### `sg/bigo/flashcall/AbstractC3868z.java`

...
160:         @NotNull
161:         private final String f9705z;
162: 
163:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
164:         public y(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
165:             super("CheckPinCodeAndSetPwd", null);
166:             Intrinsics.checkNotNullParameter(str, "pin");
167:             this.f9705z = str;
168:             this.f9704y = s2;
169:             this.f9703x = phoneCallLogData;
170:         }
171: 

### `sg/bigo/flashcall/C3854a.java`

...
34:     }
35: 
36:     /* renamed from: Wc */
37:     public final void m8778Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
38:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9662z;
39:         hrp.x("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin fail, error=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m8777yk().getOpType());
40:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8763nk(), new uw2(i, str, z, this.f9661y, this.f9660x));
41:         enf enfVarY = enf.y();
42:         enfVarY.o("flashcall_fail", String.valueOf(i));
43:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
44:         enfVarY.w(441);
45:     }
...
52:     /* renamed from: f4 */
53:     public final void m8779f4(@Nullable Map<Object, Object> map) throws RemoteException {
54:         int iA;
55:         long jCurrentTimeMillis = System.currentTimeMillis();
56:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9662z;
57:         enf.y().a(2, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), (jCurrentTimeMillis - flashCallVerifyViewModelImpl.m8765pk()) / 1000);
58:         enf enfVarY = enf.y();
59:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
60:         enfVarY.w(440);
61:         try {
62:             iA = yk3.A();
63:             try {
...
66:             } catch (YYServiceUnboundException unused) {
67:             }
68:         } catch (YYServiceUnboundException unused2) {
69:             iA = 0;
70:         }
71:         hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin onOpSuccess, cur uid:" + iA);
72:         sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
73:         FlashCallVerifyViewModelImpl.m8738ak(flashCallVerifyViewModelImpl);
74:         sg.bigo.live.login.b.J(false);
75:         sg.bigo.live.login.b.E("7", (PinCodeType) null);
76:     }
77: 

### `sg/bigo/flashcall/C3855b.java`

...
25:     }
26: 
27:     public final void onOpFailed(int i) throws RemoteException {
28:         hrp.x("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance onOpFailed");
29:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9663z;
30:         if (flashCallVerifyViewModelImpl.m8777yk().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE) {
31:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8764ok(), Unit.z);
32:         }
33:     }
34: 
35:     /* renamed from: w */
36:     public final void m8781w() {
37:         hrp.u("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance onOpSuccess");
38:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9663z;
39:         if (flashCallVerifyViewModelImpl.m8777yk().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE) {
40:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8764ok(), Unit.z);
41:         }
42:     }
43: }

### `sg/bigo/flashcall/C3856c.java`

...
38:     }
39: 
40:     /* renamed from: Wc */
41:     public final void m8782Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
42:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9667z;
43:         hrp.x("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m8777yk() + ".opType");
44:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8760lk(), new sw2(i, str, z, this.f9666y, this.f9665x, this.f9664w));
45:         enf enfVarY = enf.y();
46:         enfVarY.o("flashcall_fail", String.valueOf(i));
47:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
48:         enfVarY.w(441);
49:     }
...
54:     }
55: 
56:     /* renamed from: f4 */
57:     public final void m8783f4(@Nullable Map<Object, Object> map) throws RemoteException {
58:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9667z;
59:         hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd onOpSuccess");
60:         sg.bigo.live.login.b.J(false);
61:         try {
62:             rrp.w();
63:             flashCallVerifyViewModelImpl.m8777yk().getServerPhoneNum();
64:             yk3.M();
65:             yk3.P(flashCallVerifyViewModelImpl.m8777yk().getServerPhoneNum());
66:         } catch (YYServiceUnboundException unused) {
67:         }
68:         enf.y().a(2, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()) / 1000);
69:         enf enfVarY = enf.y();
70:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
71:         enfVarY.w(440);
72:         FlashCallVerifyViewModelImpl.m8738ak(flashCallVerifyViewModelImpl);
73:         sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
74:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8761mk(), new tw2(this.f9666y, this.f9665x));

### `sg/bigo/flashcall/C3857d.java`

...
32:     /* renamed from: Da */
33:     public final void m8785Da(int i, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable String str) throws RemoteException {
34:         hrp.x("FlashCallVerifyViewModelImpl", "checkPinForRegister fail, reason=" + i);
35:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9670z;
36:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8771uk(), new axl(i));
37:         enf.y().a(3, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), 0L);
38:         enf enfVarY = enf.y();
39:         enfVarY.o("flashcall_fail", String.valueOf(i));
40:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
41:         enfVarY.w(441);
42:     }
43: 
44:     /* renamed from: Na */
45:     public final void m8786Na(@Nullable byte[] bArr, @Nullable byte[] bArr2) throws RemoteException {
46:         hrp.u("FlashCallVerifyViewModelImpl", "register phone and login by pin success");
47:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9670z;
48:         flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8773vk(), new bxl(this.f9669y, bArr, bArr2, this.f9668x));
49:         enf.y().a(2, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()) / 1000);
50:         enf enfVarY = enf.y();
51:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
52:         enfVarY.w(440);
53:     }
54: 
55:     @Nullable

### `sg/bigo/flashcall/C3858e.java`

...
46:         if (i == 2 || i == 11 || i == 13) {
47:             FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, "6");
48:             return;
49:         }
50:         if (i != 422) {
51:             FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, MakeCommonException.ERROR_CODE_OTHER);
52:             return;
53:         }
54:         enf enfVarY2 = enf.y();
55:         flashCallVerifyViewModelImpl.m8777yk().getPurePhone();
56:         Country country = flashCallVerifyViewModelImpl.m8777yk().getCountry();
57:         String str = country != null ? country.prefix : null;
...
67:         return null;
68:     }
69: 
70:     /* renamed from: c2 */
71:     public final void m8788c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
72:         hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber success, SMS template:" + str + ", c_code:" + i + " flashcallPrefix:" + str3 + " requiredPincodeType:" + i2);
73:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9672z;
74:         if (flashCallVerifyViewModelImpl.m8777yk().isSignUp()) {
75:             FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, "1");
76:         }
77:         long j3 = this.f9671y;
78:         if (str3 != null && str3.length() != 0) {
79:             FlashCallVerifyViewModelImpl.m8744gk(flashCallVerifyViewModelImpl, j3);
80:             flashCallVerifyViewModelImpl.m8749zk(j3, str3);
81:             flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8767rk(), Unit.z);
82:             return;
83:         }
84:         hrp.x("FlashCallVerifyViewModelImpl", "get pin code success, but flashcallPrefix is null:" + str3);
85:         flashCallVerifyViewModelImpl.m8751Bk(flashCallVerifyViewModelImpl.m8770sk() + 1);
86:         enf enfVarY = enf.y();
87:         enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m8736Ak()));
88:         enfVarY.o("flashcall_fail", MakeCommonException.ERROR_CODE_OTHER);
89:         enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m8770sk()));
90:         enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j3));

### `sg/bigo/flashcall/C3865w.java`

...
30:         public static final /* synthetic */ int[] f9689z;
31: 
32:         static {
33:             int[] iArr = new int[LoginOperationType.values().length];
34:             try {
35:                 iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
36:             } catch (NoSuchFieldError unused) {
37:             }
38:             try {
39:                 iArr[LoginOperationType.VERIFY_SET_PASSWORD_PIN_CODE.ordinal()] = 2;
40:             } catch (NoSuchFieldError unused2) {
41:             }
42:             try {
43:                 iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 3;
44:             } catch (NoSuchFieldError unused3) {
45:             }
46:             try {
47:                 iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
48:             } catch (NoSuchFieldError unused4) {
49:             }
50:             try {
51:                 iArr[LoginOperationType.UNKNOWN.ordinal()] = 5;
52:             } catch (NoSuchFieldError unused5) {
53:             }

### `sg/bigo/flashcall/FlashCallVerifyComponent.java`

...
150:             FlashCallVerifyComponent.this.m8723N0().S0();
151:             VerifyOverTimesDialog.z zVar = VerifyOverTimesDialog.Companion;
152:             int iM20279z = s29Var.m20279z();
153:             PinCodeType pinCodeType = PinCodeType.FLASH_CALL;
154:             zVar.getClass();
155:             if (VerifyOverTimesDialog.z.z(iM20279z, pinCodeType)) {
156:                 FragmentManager fragmentManagerM8726Q0 = FlashCallVerifyComponent.this.m8726Q0();
157:                 int codeVerificationSrc = FlashCallVerifyComponent.this.m8724O0().getOpType().toCodeVerificationSrc();
158:                 int iM20279z2 = s29Var.m20279z();
159:                 final FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
160:                 VerifyOverTimesDialog.z.y(fragmentManagerM8726Q0, codeVerificationSrc, iM20279z2, new Function0<Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.3.1
161:                     {
162:                         super(0);
163:                     }
164: 
165:                     public /* bridge */ /* synthetic */ Object invoke() {
166:                         m23808invoke();
...
189:             if (s29Var.m20279z() == 525 && s29Var.m20278y() == PinCodeType.PIN_CODE.getValue()) {
190:                 TextView textView2 = FlashCallVerifyComponent.this.m8720K0().f17094u;
191:                 Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
192:                 textView2.setVisibility(0);
193:                 FlashCallVerifyComponent.this.m8723N0().S0();
194:                 LoginHelperKt.a((Function0) null, FlashCallVerifyComponent.this.m8723N0(), FlashCallVerifyComponent.this.m8724O0(), pinCodeType);
195:                 return;
196:             }
197:             if (s29Var.m20279z() != 522) {
198:                 CompatBaseActivity<?> compatBaseActivityM8723N0 = FlashCallVerifyComponent.this.m8723N0();
199:                 String strZ = p6m.z(s29Var.m20279z(), rrp.w());
200:                 final FlashCallVerifyComponent flashCallVerifyComponent2 = FlashCallVerifyComponent.this;
...
251:         }
252: 
253:         /* renamed from: z */
254:         public final void m8735z() {
255:             FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
256:             if (flashCallVerifyComponent.m8724O0().getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || flashCallVerifyComponent.m8724O0().getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
257:                 InterfaceC3861u interfaceC3861uM8727R0 = flashCallVerifyComponent.m8727R0();
258:                 sw2 sw2Var = this.f9641y;
259:                 interfaceC3861uM8727R0.e9(new AbstractC3868z.y(sw2Var.m20465w(), (short) 64, sw2Var.m20468z()));
260:             }
261:         }
262:     }
...
340:     public static final void m8719J0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
341:         flashCallVerifyComponent.getClass();
342:         UserRegisterInfo userRegisterInfo = new UserRegisterInfo();
343:         PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f9626c;
344:         userRegisterInfo.phoneNo = phoneVerifyParams.getServerPhoneNum();
345:         userRegisterInfo.countryCode = phoneVerifyParams.getCountry().code;
346:         userRegisterInfo.pinCode = str;
347:         userRegisterInfo.tempCookie = bArr;
348:         userRegisterInfo.tempSalt = bArr2;
349:         userRegisterInfo.forceRegister = 0;
350:         userRegisterInfo.gender = "2";
351:         userRegisterInfo.company = null;
...
412: 
413:     /* renamed from: S0 */
414:     public final void m8728S0(@NotNull sw2 sw2Var) {
415:         Intrinsics.checkNotNullParameter(sw2Var, "data");
416:         PhoneVerifyParams phoneVerifyParams = this.f9626c;
417:         if (phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
418:             sg.bigo.live.login.b.D("7", (PinCodeType) null);
419:         }
420:         enf.y().a(3, phoneVerifyParams.getOpType().toCodeVerificationSrc(), 0L);
421:         if (sw2Var.m20464v() == 426) {
422:             AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
423:             String strM20467y = sw2Var.m20467y();
424:             C3849y c3849y = new C3849y(sw2Var);
425:             zVar.getClass();
426:             AccountDeletingDialog.z.z(this.f9627d, strM20467y, "2", c3849y);
...
454:                     slfVar.i(String.valueOf(sf3Var.e()));
455:                     slfVar.h(sf3Var.w());
456:                     slfVar.g(new C3848x());
457:                     slfVar.z().show(compatBaseActivity);
458:                 } else {
459:                     tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
460:                     pkp.w(p6m.z(i, rrp.w()), 1);
461:                 }
462:             } catch (Exception unused) {
463:                 tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
464:                 pkp.w(p6m.z(i, rrp.w()), 1);
465:             }
466:         } else if (i == 426) {
467:             AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
468:             C3847w c3847w = new C3847w(str2, phoneCallLogData);
469:             zVar.getClass();
...
475:         } else {
476:             pkp.w(p6m.z(i, rrp.w()), 1);
477:         }
478:         if (i == 13 && Utils.L(rrp.w())) {
479:             Bundle bundle = new Bundle();
480:             bundle.putString("EXTRA", "FlashCallVerifyComponent:checkPinCodeForLogin");
481:             sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
482:         }
483:         sg.bigo.live.login.b.G();
484:         if (i == 524) {
485:             m8731V0();
486:         }
...
669:                     pkp.w(p6m.z(exlVar.m16459y(), FlashCallVerifyComponent.this.m8723N0()), 1);
670:                 }
671:                 FlashCallVerifyComponent.this.m8731V0();
672:                 if (exlVar.m16459y() == 13 && Utils.L(rrp.w())) {
673:                     Bundle bundle = new Bundle();
674:                     bundle.putString("EXTRA", "PinCodeVerifyActivityV2:registerPhoneAndLoginWithPinCode");
675:                     sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
676:                 }
677:             }
678:         });
679:         interfaceC3861u.mo8750Bj().w(y0(), new Function1<uw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.8
680: 
...
770:                 public static final /* synthetic */ int[] f9632z;
771: 
772:                 static {
773:                     int[] iArr = new int[LoginOperationType.values().length];
774:                     try {
775:                         iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 1;
776:                     } catch (NoSuchFieldError unused) {
777:                     }
778:                     try {
779:                         iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
780:                     } catch (NoSuchFieldError unused2) {
781:                     }
...
792:                 return Unit.z;
793:             }
794: 
795:             public final void invoke(@NotNull tw2 tw2Var) {
796:                 Intrinsics.checkNotNullParameter(tw2Var, "it");
797:                 if (FlashCallVerifyComponent.this.m8724O0().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE && FlashCallVerifyComponent.this.m8724O0().getOpType() != LoginOperationType.OPERATION_FORGET_PW) {
798:                     hrp.x("FlashCallVerifyComponent", "doCheckPinCodeAndSetPwd error unknown OpType:" + FlashCallVerifyComponent.this.m8724O0().getOpType());
799:                     FlashCallVerifyComponent.this.m8723N0().finish();
800:                     return;
801:                 }
802:                 sg.bigo.live.login.b.E("7", (PinCodeType) null);
803:                 int i = z.f9632z[FlashCallVerifyComponent.this.m8724O0().getOpType().ordinal()];
804:                 int i2 = i != 1 ? i != 2 ? 1 : 14 : 7;
...
832:                 public final void onCompleted() {
833:                 }
834: 
835:                 public final void onError(@NotNull Throwable th) {
836:                     Intrinsics.checkNotNullParameter(th, "e");
837:                     tjf.x("FlashCallVerifyComponent", "checkPinCode onOpFailed onError");
838:                     this.f9634z.m8728S0(this.f9633y);
839:                 }
840: 
841:                 public final void onSubscribe(@NotNull yio yioVar) {
842:                     Intrinsics.checkNotNullParameter(yioVar, "d");
843:                 }

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {606}, m = "checkPinCodeForLogin")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     short S$0;
19:     int label;
20:     /* synthetic */ Object result;
21:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
22: 
23:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
24:     FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1> continuation) {
25:         super(continuation);
26:         this.this$0 = flashCallVerifyViewModelImpl;
27:     }
28: 
29:     @Nullable
30:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {671}, m = "doCheckPinCodeAndSetPwd")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     short S$0;
19:     int label;
20:     /* synthetic */ Object result;
21:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
22: 
23:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
24:     FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1> continuation) {
25:         super(continuation);
26:         this.this$0 = flashCallVerifyViewModelImpl;
27:     }
28: 
29:     @Nullable
30:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doRegCheckPinCode$1.java`

...
6: import kotlin.coroutines.jvm.internal.ContinuationImpl;
7: import org.jetbrains.annotations.NotNull;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.gn4;
10: 
11: @gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {475}, m = "doRegCheckPinCode")
12: @Metadata
13: /* loaded from: /tmp/likee-dex/classes28.dex */
14: final class FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 extends ContinuationImpl {
15:     Object L$0;
16:     Object L$1;
17:     Object L$2;
18:     int label;
19:     /* synthetic */ Object result;
20:     final /* synthetic */ FlashCallVerifyViewModelImpl this$0;
21: 
22:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
23:     FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doRegCheckPinCode$1> continuation) {
24:         super(continuation);
25:         this.this$0 = flashCallVerifyViewModelImpl;
26:     }
27: 
28:     @Nullable
29:     public final Object invokeSuspend(@NotNull Object obj) {

### `sg/bigo/flashcall/FlashCallVerifyViewModelImpl.java`

...
126:         public static final /* synthetic */ int[] f9659z;
127: 
128:         static {
129:             int[] iArr = new int[LoginOperationType.values().length];
130:             try {
131:                 iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
132:             } catch (NoSuchFieldError unused) {
133:             }
134:             try {
135:                 iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
136:             } catch (NoSuchFieldError unused2) {
137:             }
138:             try {
139:                 iArr[LoginOperationType.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
140:             } catch (NoSuchFieldError unused3) {
141:             }
142:             try {
143:                 iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 4;
144:             } catch (NoSuchFieldError unused4) {
145:             }
146:             try {
147:                 iArr[LoginOperationType.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 5;
148:             } catch (NoSuchFieldError unused5) {
149:             }
150:             f9659z = iArr;
151:         }
152:     }
153: 
...
221:             number = "";
222:         }
223:         enfVarY.o("call_log_number", number);
224:         PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f9658y;
225:         enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
226:         enfVarY.o("code_verification_src", String.valueOf(phoneVerifyParams.getOpType().toCodeVerificationSrc()));
227:         enfVarY.w(447);
228:         hrp.u("FlashCallVerifyViewModelImpl", "handleGotCalledNextStep endCallData:" + c3862z + ", callLog:" + phoneCallLogData);
229:         if (c3862z.m8804x() || phoneCallLogData != null) {
230:             InterfaceC3861u.z.m8793x("");
231:             InterfaceC3861u.z.m8792w(0L);
232:             if (c3862z.m8804x()) {
...
286:     /* renamed from: ik */
287:     /*
288:         Code decompiled incorrectly, please refer to instructions dump.
289:     */
290:     public final Object m8746ik(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
291:         FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1;
292:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
293:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) {
294:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = (FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) continuationImpl;
295:             int i = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
296:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
297:                 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
298:             } else {
299:                 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = new FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(this, continuationImpl);
300:             }
301:         }
302:         Object obj = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.result;
303:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
304:         int i2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
305:         if (i2 == 0) {
306:             kotlin.u.y(obj);
307:             hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin pin:" + str);
308:             x.z zVar = m.x.common.utils.network.x.z;
309:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0 = this;
310:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1 = str;
311:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2 = phoneCallLogData;
312:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0 = s2;
313:             flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = 1;
314:             zVar.getClass();
315:             if (x.z.y(flashCallVerifyViewModelImpl$checkPinCodeForLogin$1) == coroutineSingletons) {
316:                 return coroutineSingletons;
317:             }
318:             flashCallVerifyViewModelImpl = this;
319:         } else {
320:             if (i2 != 1) {
321:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
322:             }
323:             s2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0;
324:             phoneCallLogData = (PhoneCallLogData) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2;
325:             str = (String) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1;
326:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0;
327:             kotlin.u.y(obj);
328:         }
329:         long serverPhoneNum = flashCallVerifyViewModelImpl.f9658y.getServerPhoneNum();
330:         byte[] bytes = str.getBytes(Charsets.UTF_8);
331:         Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
332:         s23.w(serverPhoneNum, bytes, s2, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData != null ? phoneCallLogData.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData != null ? (int) phoneCallLogData.getDuration() : 0, true, new C3854a(flashCallVerifyViewModelImpl, str, phoneCallLogData));
...
338:     /* renamed from: jk */
339:     /*
340:         Code decompiled incorrectly, please refer to instructions dump.
341:     */
342:     public final Object m8747jk(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
343:         FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1;
344:         short s3;
345:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
346:         PhoneCallLogData phoneCallLogData2;
347:         String str2 = str;
348:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) {
349:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = (FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) continuationImpl;
350:             int i = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
351:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
352:                 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
353:             } else {
354:                 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = new FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(this, continuationImpl);
355:             }
356:         }
357:         Object obj = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.result;
358:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
359:         int i2 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
360:         if (i2 == 0) {
361:             kotlin.u.y(obj);
362:             hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd pin:" + str2);
363:             x.z zVar = m.x.common.utils.network.x.z;
364:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0 = this;
365:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1 = str2;
366:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2 = phoneCallLogData;
367:             s3 = s2;
368:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0 = s3;
369:             flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = 1;
370:             zVar.getClass();
371:             if (x.z.y(flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) == coroutineSingletons) {
372:                 return coroutineSingletons;
373:             }
374:             flashCallVerifyViewModelImpl = this;
375:             phoneCallLogData2 = phoneCallLogData;
376:         } else {
377:             if (i2 != 1) {
378:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
379:             }
380:             short s4 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0;
381:             phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2;
382:             String str3 = (String) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1;
383:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0;
384:             kotlin.u.y(obj);
385:             s3 = s4;
386:             str2 = str3;
387:         }
388:         byte bZ = i9k.z(flashCallVerifyViewModelImpl.f9658y.getReportType());
389:         boolean z = bZ == 3;
...
484:                 }
485:                 if (phoneVerifyParams.getReportType() != -1) {
486:                     reportType = phoneVerifyParams.getReportType();
487:                 }
488:                 byte b = reportType;
489:                 hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber LbsLet.getPinCode");
490:                 ktd.v(b, PinCodeType.FLASH_CALL.getValue(), phoneVerifyParams.getServerPhoneNum(), new C3858e(this, jCurrentTimeMillis), false, false);
491:                 return;
492:             } catch (YYServiceUnboundException unused) {
493:                 return;
494:             }
495:         }
...
499:             HashMap<String, String> mapM8823x = aVar.m8823x();
500:             PhoneCallLogData phoneCallLogDataM8824y = aVar.m8824y();
501:             hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq");
502:             long j = userRegisterInfoM8822w.phoneNo;
503:             String str = userRegisterInfoM8822w.pinCode;
504:             Intrinsics.checkNotNullExpressionValue(str, "pinCode");
505:             byte[] bytes = str.getBytes(Charsets.UTF_8);
506:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
507:             s23.e(j, bytes, userRegisterInfoM8822w.forceRegister == 1, mapM8823x, userRegisterInfoM8822w.inviteCode, PinCodeType.FLASH_CALL.getValue(), phoneCallLogDataM8824y != null ? phoneCallLogDataM8824y.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogDataM8824y != null ? (int) phoneCallLogDataM8824y.getDuration() : 0, new C3860g(userRegisterInfoM8822w, this, phoneCallLogDataM8824y));
508:             return;
509:         }
510:         if (lhVar instanceof AbstractC3868z.u) {
...
576:     /* renamed from: kk */
577:     /*
578:         Code decompiled incorrectly, please refer to instructions dump.
579:     */
580:     public final Object m8759kk(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData, @NotNull ContinuationImpl continuationImpl) {
581:         FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 flashCallVerifyViewModelImpl$doRegCheckPinCode$1;
582:         FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
583:         String str2;
584:         PhoneCallLogData phoneCallLogData2;
585:         if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) {
586:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = (FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) continuationImpl;
587:             int i = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
588:             if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
589:                 flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
590:             } else {
591:                 flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = new FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(this, continuationImpl);
592:             }
593:         }
594:         Object obj = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.result;
595:         CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
596:         int i2 = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
597:         if (i2 == 0) {
598:             kotlin.u.y(obj);
599:             hrp.u("FlashCallVerifyViewModelImpl", "doRegCheckPinCode pinCodeStr:" + str);
600:             x.z zVar = m.x.common.utils.network.x.z;
601:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0 = this;
602:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1 = str;
603:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2 = phoneCallLogData;
604:             flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = 1;
605:             zVar.getClass();
606:             if (x.z.y(flashCallVerifyViewModelImpl$doRegCheckPinCode$1) == coroutineSingletons) {
607:                 return coroutineSingletons;
608:             }
609:             flashCallVerifyViewModelImpl = this;
610:             str2 = str;
611:             phoneCallLogData2 = phoneCallLogData;
612:         } else {
613:             if (i2 != 1) {
614:                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
615:             }
616:             phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2;
617:             String str3 = (String) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1;
618:             flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0;
619:             kotlin.u.y(obj);
620:             str2 = str3;
621:         }
622:         try {
623:             PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f9658y;
624:             ktd.y(MakeCommonException.ERROR_CODE_OTHER, phoneVerifyParams.getServerPhoneNum(), 0, phoneVerifyParams.getReportType() == -1 ? (byte) 1 : phoneVerifyParams.getReportType(), PinCodeType.FLASH_CALL.getValue(), str2, phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, new C3857d(flashCallVerifyViewModelImpl, str2, phoneCallLogData2));
625:         } catch (YYServiceUnboundException unused) {
626:         }
627:         return Unit.z;
628:     }
629: 
630:     @NotNull

### `sg/bigo/like/agesignals/C3874y.java`

...
38:         hrp.x("AgeSignalsManager", "checkAgeSignals failed, use debug:" + this.f9714z.getFirst() + ", " + exc);
39:         String message = exc.getMessage();
40:         if (message == null || (listB0 = StringsKt.b0(message, new String[]{":"}, 0, 6)) == null || (str = (String) CollectionsKt.Q(listB0)) == null || (string = StringsKt.u0(str).toString()) == null) {
41:             string = "";
42:         }
43:         Intrinsics.checkNotNullParameter(string, Performance.TOOL_PERFORMANCE_CODE);
44:         LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(3, C6262tx.class);
45:         Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
46:         likeBaseReporter.with("failed_code", string);
47:         likeBaseReporter.report();
48:         Result.z zVar = Result.Companion;
49:         this.f9713y.resumeWith(Result.constructor-impl(Boolean.FALSE));

### `sg/bigo/like/aimagic/album/viewmodel/thunk/C3907y.java`

...
174:             Collection collection2 = (List) aIMagicAlbumApplyMediaThunk$checkUploadedImage$1.L$0;
175:             u.y(objM9021z);
176:             collection = collection2;
177:         }
178:         wb2.y yVar = (wb2) objM9021z;
179:         if ((yVar instanceof wb2.y) && ((AICheckImage.CheckImageResponse) yVar.z()).getResCode() == 0) {
180:             return Boolean.TRUE;
181:         }
182:         tjf.x("AIMagicAlbum", "checkImage failed " + yVar + ", images:" + collection);
183:         return Boolean.FALSE;
184:     }
185: 

### `sg/bigo/like/produce/data/source/remote/UnifiedEffectRemoteDataSource.java`

...
153:         dr6Var.m16206d(1);
154:         int i3 = gn0.u;
155:         int i4 = hbs.d;
156:         dr6Var.m16207u(fvj.a());
157:         String strZ = v4d.z(v4d.w());
158:         Intrinsics.checkNotNullExpressionValue(strZ, "getServerLanguageCode(...)");
159:         dr6Var.m16204b(strZ);
160:         String strO = Utils.o(gn0.w(), false);
161:         Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
162:         dr6Var.m16203a(strO);
163:         dr6Var.m16205c(r.a(new Pair[]{new Pair("tag", xtk.h)}));
164:         return dr6Var;
165:     }
166: 
167:     /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */

### `sg/bigo/like/produce/slice/control/ControlViewComp.java`

...
580:             @Override // android.content.DialogInterface.OnDismissListener
581:             public final void onDismiss(DialogInterface dialogInterface) {
582:                 z zVar = zVarX0;
583:                 Intrinsics.checkNotNullParameter(zVar, "$manager");
584:                 ControlViewComp.C4440y c4440y2 = c4440y;
585:                 Intrinsics.checkNotNullParameter(c4440y2, "$onTranscodeListener");
586:                 zVar.d3(c4440y2);
587:             }
588:         });
589:         transcodeProgressDialog.show();
590:         return true;
591:     }

### `sg/bigo/live/produce/record/cutme/album/video/viewmodel/AbstractC4848x.java`

...
218:         private final int f12970z;
219: 
220:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
221:         public j(int i, int i2, long j, long j2, @NotNull String str) {
222:             super("ReportClipProcess", null);
223:             Intrinsics.checkNotNullParameter(str, "errorCode");
224:             this.f12970z = i;
225:             this.f12969y = i2;
226:             this.f12968x = j;
227:             this.f12967w = j2;
228:             this.f12966v = str;
229:         }

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/AbstractC4906z.java`

...
34:         private final int f13170z;
35: 
36:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
37:         public a(int i, int i2, long j, long j2, @NotNull String str) {
38:             super("ReportClipProcess", null);
39:             Intrinsics.checkNotNullParameter(str, "errorCode");
40:             this.f13170z = i;
41:             this.f13169y = i2;
42:             this.f13168x = j;
43:             this.f13167w = j2;
44:             this.f13166v = str;
45:         }

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/CutMeClipViewModelImpl.java`

...
133:         }));
134:     }
135: 
136:     /* renamed from: Zj */
137:     public static void m13325Zj(int i, int i2, long j, long j2, String str, CutMeClipViewModelImpl cutMeClipViewModelImpl) {
138:         Intrinsics.checkNotNullParameter(str, "$errorCode");
139:         Intrinsics.checkNotNullParameter(cutMeClipViewModelImpl, "this$0");
140:         cutMeClipViewModelImpl.f13141n.b(new ReportData(i, i2, j, j2, str));
141:     }
142: 
143:     /* renamed from: ak */
144:     public static void m13326ak(CutMeClipViewModelImpl cutMeClipViewModelImpl, ClipImageResult clipImageResult) {

### `sg/bigo/live/produce/record/cutme/clip/viewmodel/ReportData.java`

...
42:     public ReportData() {
43:         this(0, 0, 0L, 0L, null, 31, null);
44:     }
45: 
46:     public ReportData(int i, int i2, long j, long j2, @NotNull String str) {
47:         Intrinsics.checkNotNullParameter(str, "errorCode");
48:         this.report = i;
49:         this.process = i2;
50:         this.time = j;
51:         this.fileSize = j2;
52:         this.errorCode = str;
53:     }
...
111:         return this.errorCode;
112:     }
113: 
114:     @NotNull
115:     public final ReportData copy(int i, int i2, long j, long j2, @NotNull String str) {
116:         Intrinsics.checkNotNullParameter(str, "errorCode");
117:         return new ReportData(i, i2, j, j2, str);
118:     }
119: 
120:     @Override // android.os.Parcelable
121:     public int describeContents() {
122:         return 0;

### `sg/bigo/live/search/SearchActivity.java`

...
512:         }
513:         this.f13385g0.getClass();
514:         if (sg.bigo.live.storage.x.c()) {
515:             int i = oc9.e;
516:             String strO = Utils.o(gn0.w(), false);
517:             Intrinsics.checkNotNullExpressionValue(strO, "getLocationCountryCode(...)");
518:             Locale locale = Locale.ENGLISH;
519:             Intrinsics.checkNotNullExpressionValue(locale, "ENGLISH");
520:             String upperCase = strO.toUpperCase(locale);
521:             Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
522:             if (!oc9.b(upperCase)) {
523:                 b.c(901, gn0.v());

### `sg/bigo/live/search/SearchTopBarViewComponentV2.java`

...
148:     }
149: 
150:     protected final void onCreate() {
151:         super.onCreate();
152:         AppCompatImageView appCompatImageView = ((bmd) this.f13411c.getValue()).x;
153:         Intrinsics.checkNotNullExpressionValue(appCompatImageView, "icScanQrCode");
154:         appCompatImageView.setOnClickListener(new ViewOnClickListenerC4989y(appCompatImageView, 200L, this));
155:     }
156: }

### `sg/bigo/live/search/util/TopSearchInfoUtils.java`

...
165:             }
166:             sg.bigo.live.pref.z.A().m7.a(z);
167:             return new wb2.y(Boolean.valueOf(z));
168:         }
169:         hrp.x("TopSearchInfoUtils", "checkUserActiveInSearching failed, " + yVar.z());
170:         zVar = new wb2.z(new Throwable("checkUserActiveInSearching failed, code:" + ((gli) yVar.z()).x()));
171:         return zVar;
172:     }
173: }

### `sg/bigo/maillogin/bind/AbstractC5283z.java`

...
23:         private final EmailBusinessType f14181z;
24: 
25:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
26:         public y(@NotNull EmailBusinessType emailBusinessType, @NotNull String str) {
27:             super("getMailPinCode", null);
28:             Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
29:             Intrinsics.checkNotNullParameter(str, "email");
30:             this.f14181z = emailBusinessType;
31:             this.f14180y = str;
32:         }
33: 
34:         public final boolean equals(@Nullable Object obj) {
35:             if (this == obj) {
...
88:         private final EmailBusinessType f14186z;
89: 
90:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
91:         public z(@NotNull EmailBusinessType emailBusinessType, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
92:             super("bind", null);
93:             Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
94:             Intrinsics.checkNotNullParameter(str, "email");
95:             Intrinsics.checkNotNullParameter(str2, "pinCode");
96:             this.f14186z = emailBusinessType;
97:             this.f14185y = str;
98:             this.f14184x = str2;
99:             this.f14183w = str3;
100:             this.f14182v = str4;
101:         }

### `sg/bigo/maillogin/bind/MailBindActivity.java`

...
826:                 Selection.setSelection(ixfVar4.f18468b.getText(), iJ);
827:             }
828:         });
829:         EmailSuffixView emailSuffixView = ixfVar4.f18474i;
830:         emailSuffixView.getRecyclerView().setAdapter(yVar);
831:         Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
832:         emailSuffixView.v(this, this, false);
833:         ixfVar4.f18468b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rvf
834:             @Override // android.view.View.OnFocusChangeListener
835:             public final void onFocusChange(View view, boolean z) {
836:                 int i = MailBindActivity.f14150s0;
837:                 ixf ixfVar5 = ixfVar4;

### `sg/bigo/maillogin/pwdLogin/AbstractC5312w.java`

...
118:         @NotNull
119:         private final u29 f14232z;
120: 
121:         /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
122:         public y(@NotNull u29 u29Var) {
123:             super("ForgetPasswordPageSendPincode", null);
124:             Intrinsics.checkNotNullParameter(u29Var, "params");
125:             this.f14232z = u29Var;
126:         }
127: 
128:         @NotNull
129:         /* renamed from: y */

### `sg/bigo/maillogin/pwdLogin/MailPasswordLoginFragment.java`

...
48: import m.x.common.utils.Utils;
49: import material.core.DialogAction;
50: import material.core.MaterialDialog;
51: import org.jetbrains.annotations.NotNull;
52: import org.jetbrains.annotations.Nullable;
53: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
54: import sg.bigo.live.accountAuth.LoginForwardInterseptor;
55: import sg.bigo.live.accountAuth.h0;
56: import sg.bigo.live.config.CloudSettingsConsumer;
57: import sg.bigo.live.login.EmailSuffixView;
58: import sg.bigo.live.setting.account.AccountDeletingDialog;
59: import sg.bigo.live.setting.multiaccount.AccountSwitcher;
60: import sg.bigo.live.util._ConstraintLayout;
61: import sg.bigo.maillogin.pwdLogin.AbstractC5312w;
62: import sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment;
63: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
64: import sg.bigo.uicomponent.dialog.property.ButtonType;
65: import sg.bigo.uicomponent.dialog.view.CommonDialog;
66: import video.like.a92;
67: import video.like.bxd;
68: import video.like.c8m;
69: import video.like.cg5;
...
408:         }
409:     }
410: 
411:     private final void goToVerifyPage(r29 r29Var) {
412:         Intent intent = new Intent((Context) getActivity(), (Class<?>) MailPinCodeVerifyActivity.class);
413:         intent.putExtra("entrance", (r29Var.m19958x() ? EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE : EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE).getEntrance());
414:         intent.putExtra("mail", r29Var.m19960z());
415:         intent.putExtra(ChatHistoryFragment.SOURCE_FROM, 0);
416:         FragmentActivity activity = getActivity();
417:         if (activity != null) {
418:             activity.startActivity(intent);
419:         }
...
465:                     mxfVar.f20177u.setText(((Object) string.subSequence(0, iJ)) + str);
466:                     Selection.setSelection(mxfVar.f20177u.getText(), iJ);
467:                 }
468:             });
469:             emailSuffixView.getRecyclerView().setAdapter(yVar);
470:             Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
471:             emailSuffixView.v(getContext(), getActivity(), false);
472:             C5305x c5305x = new C5305x(mxfVar);
473:             EditText editText = mxfVar.f20177u;
474:             editText.addTextChangedListener(c5305x);
475:             editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rwf
476:                 @Override // android.view.View.OnFocusChangeListener

### `sg/bigo/maillogin/verifycode/C5325u.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.view.View;
4: import kotlin.jvm.internal.Intrinsics;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: import video.like.enf;
8: import video.like.n5i;
9: 
10: /* renamed from: sg.bigo.maillogin.verifycode.u */
11: /* loaded from: /tmp/likee-dex/classes13.dex */
12: public final class C5325u extends n5i {
13: 
14:     /* renamed from: x */
15:     final /* synthetic */ MailPinCodeVerifyActivity f14273x;
16: 
17:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
18:     C5325u(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
19:         super(1000L);
20:         this.f14273x = mailPinCodeVerifyActivity;
21:     }
22: 
23:     /* renamed from: z */
24:     public final void m14713z(@Nullable View view) {
25:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14273x;
26:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
27:         if (eMailVerifyCodeEntrance == null) {
28:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
29:             eMailVerifyCodeEntrance = null;
30:         }
31:         enf enfVarY = enf.y();
32:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
33:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
34:         enfVarY.w(370);
35:         MailPinCodeVerifyActivity.m14707zj(mailPinCodeVerifyActivity);
36:     }
37: }

### `sg/bigo/maillogin/verifycode/C5326v.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.view.View;
4: import com.yy.iheima.widget.dialog.MailLoginVerifyHintHalfDialog;
5: import kotlin.jvm.internal.Intrinsics;
6: import org.jetbrains.annotations.Nullable;
7: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
8: import video.like.enf;
9: import video.like.n5i;
10: 
11: /* renamed from: sg.bigo.maillogin.verifycode.v */
12: /* loaded from: /tmp/likee-dex/classes13.dex */
13: public final class C5326v extends n5i {
14: 
15:     /* renamed from: x */
16:     final /* synthetic */ MailPinCodeVerifyActivity f14274x;
17: 
18:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
19:     C5326v(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
20:         super(1000L);
21:         this.f14274x = mailPinCodeVerifyActivity;
22:     }
23: 
24:     /* renamed from: z */
25:     public final void m14714z(@Nullable View view) {
26:         MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
27:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14274x;
28:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
29:         if (eMailVerifyCodeEntrance == null) {
30:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
31:             eMailVerifyCodeEntrance = null;
32:         }
33:         enf enfVarY = enf.y();
34:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
35:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
36:         enfVarY.w(387);
37:         if (mailPinCodeVerifyActivity.f14265u0 == null) {
38:             mailPinCodeVerifyActivity.f14265u0 = new MailLoginVerifyHintHalfDialog();
39:         }
40:         MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog2 = mailPinCodeVerifyActivity.f14265u0;
41:         if (mailLoginVerifyHintHalfDialog2 == null || mailLoginVerifyHintHalfDialog2.isAdded() || (mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f14265u0) == null) {
42:             return;
43:         }
44:         mailLoginVerifyHintHalfDialog.show(mailPinCodeVerifyActivity.getSupportFragmentManager(), "MailPinCodeVerifyActivity");
45:     }
46: }

### `sg/bigo/maillogin/verifycode/C5327w.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.text.Editable;
4: import android.text.TextWatcher;
5: import kotlin.jvm.internal.Intrinsics;
6: import org.jetbrains.annotations.NotNull;
7: 
8: /* renamed from: sg.bigo.maillogin.verifycode.w */
9: /* loaded from: /tmp/likee-dex/classes13.dex */
10: public final class C5327w implements TextWatcher {
11: 
12:     /* renamed from: z */
13:     final /* synthetic */ MailPinCodeVerifyActivity f14275z;
14: 
15:     C5327w(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
16:         this.f14275z = mailPinCodeVerifyActivity;
17:     }
18: 
19:     @Override // android.text.TextWatcher
20:     public final void afterTextChanged(@NotNull Editable editable) throws NumberFormatException {
21:         Intrinsics.checkNotNullParameter(editable, "s");
22:         int length = editable.length();
23:         MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14275z;
24:         if (length == 6) {
25:             mailPinCodeVerifyActivity.m14692Kj();
26:         }
27:         mailPinCodeVerifyActivity.f14263s0 = true;
28:     }
29: 

### `sg/bigo/maillogin/verifycode/C5328x.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.content.DialogInterface;
4: import android.os.IBinder;
5: import com.yy.iheima.CompatBaseActivity;
6: import java.util.HashMap;
7: import material.core.MaterialDialog;
8: import org.jetbrains.annotations.Nullable;
9: import video.like.dqa;
10: import video.like.p6m;
11: import video.like.pkp;
12: 
13: /* renamed from: sg.bigo.maillogin.verifycode.x */
14: /* loaded from: /tmp/likee-dex/classes13.dex */
15: public final class C5328x implements dqa {
16: 
17:     /* renamed from: z */
18:     final /* synthetic */ MailPinCodeVerifyActivity f14276z;
19: 
20:     C5328x(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
21:         this.f14276z = mailPinCodeVerifyActivity;
22:     }
23: 
24:     /* renamed from: T0 */
25:     public final void m14715T0(int i) {
26:         CompatBaseActivity compatBaseActivity = this.f14276z;

### `sg/bigo/maillogin/verifycode/C5329y.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import java.util.Map;
4: import kotlin.jvm.internal.Intrinsics;
5: import org.jetbrains.annotations.NotNull;
6: import video.like.wf3;
7: import video.like.yio;
8: 
9: /* renamed from: sg.bigo.maillogin.verifycode.y */
10: /* loaded from: /tmp/likee-dex/classes13.dex */
11: public final class C5329y implements wf3.a {
12: 
13:     /* renamed from: v */
14:     final /* synthetic */ Map<Object, Object> f14277v;
15: 

### `sg/bigo/maillogin/verifycode/C5330z.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.os.IBinder;
4: import android.os.RemoteException;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: import video.like.o7b;
8: 
9: /* renamed from: sg.bigo.maillogin.verifycode.z */
10: /* loaded from: /tmp/likee-dex/classes13.dex */
11: public final class C5330z implements o7b {
12: 
13:     /* renamed from: z */
14:     final /* synthetic */ MailLoginHelper f14282z;
15: 
...
22:         return null;
23:     }
24: 
25:     public final void onOpFailed(int i) throws RemoteException {
26:         MailLoginHelper mailLoginHelper = this.f14282z;
27:         if (mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
28:             MailLoginHelper.m14673y(mailLoginHelper);
29:         }
30:     }
31: 
32:     /* renamed from: w */
33:     public final void m14717w() throws RemoteException {
34:         MailLoginHelper mailLoginHelper = this.f14282z;
35:         if (mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
36:             MailLoginHelper.m14673y(mailLoginHelper);
37:         }
38:     }
39: }

### `sg/bigo/maillogin/verifycode/MailLoginHelper.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.os.Bundle;
4: import android.os.IBinder;
5: import android.text.TextUtils;
6: import android.view.View;
7: import androidx.fragment.app.FragmentManager;
...
20: import kotlin.jvm.internal.DefaultConstructorMarker;
21: import kotlin.jvm.internal.Intrinsics;
22: import m.x.common.utils.Utils;
23: import org.jetbrains.annotations.NotNull;
24: import org.jetbrains.annotations.Nullable;
25: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
26: import sg.bigo.live.accountAuth.LoginForwardInterseptor;
27: import sg.bigo.live.accountAuth.h0;
28: import sg.bigo.live.login.b;
29: import sg.bigo.live.setting.account.AccountDeletingDialog;
30: import sg.bigo.live.setting.multiaccount.AccountSwitcher;
31: import sg.bigo.live.util._ConstraintLayout;
...
60: 
61:     /* renamed from: z */
62:     @NotNull
63:     private final vca f14245z;
64: 
65:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$w */
66:     public static final class C5316w implements zua {
67: 
68:         /* renamed from: y */
69:         final /* synthetic */ short f14246y;
70: 
71:         C5316w(short s2) {
...
98:                 return;
99:             }
100:             mailLoginHelper.f14244y.S0();
101:             long jCurrentTimeMillis = (System.currentTimeMillis() - mailLoginHelper.f14245z.mo14709H0()) / 1000;
102:             enf enfVarY = enf.y();
103:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = mailLoginHelper.f14245z.mo14712k();
104:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
105:             int i = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
106:             int i2 = 1;
107:             if (i != 1) {
108:                 if (i != 2) {
109:                     i2 = 3;
110:                     if (i == 3) {
111:                         i2 = 2;
...
135:         /* renamed from: z4 */
136:         public final void m14679z4() {
137:         }
138:     }
139: 
140:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$x */
141:     public static final class C5317x implements AccountDeletingDialog.y {
142: 
143:         /* renamed from: y */
144:         final /* synthetic */ short f14248y;
145: 
146:         C5317x(short s2) {
...
151:         public final void m14680z() {
152:             MailLoginHelper.this.m14669b((short) (this.f14248y | 64));
153:         }
154:     }
155: 
156:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$y */
157:     public static final class C5318y implements a92 {
158:         C5318y() {
159:         }
160: 
161:         /* renamed from: z */
162:         public final void m14681z() {
163:             MailLoginHelper.this.f14244y.finish();
164:         }
165:     }
166: 
167:     /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$z */
168:     public static final class C5319z {
169:         public C5319z(DefaultConstructorMarker defaultConstructorMarker) {
170:         }
171:     }
172: 
173:     static {
...
246:                     slfVar.i(String.valueOf(sf3Var.e()));
247:                     slfVar.h(sf3Var.w());
248:                     slfVar.g(new C5318y());
249:                     slfVar.z().show(compatBaseActivity);
250:                 } else {
251:                     hrp.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
252:                     pkp.w(p6m.z(i, compatBaseActivity), 1);
253:                 }
254:             } catch (Exception unused) {
255:                 tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
256:                 pkp.w(p6m.z(i, compatBaseActivity), 1);
257:             }
258:         } else if (i == 421) {
259:             NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
260:             Map<Object, Object> map2 = map == null ? null : map;
261:             zVar.getClass();
262:             NonormalDeviceVerifyChannelActivity.z.z(compatBaseActivity, str2, map2);
263:         } else if (i != 426) {
264:             if (i == 463) {
265:                 CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(this.f14244y, (CharSequence) null, str, (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$3
266:                     public /* bridge */ /* synthetic */ Object invoke(Object obj) {
267:                         invoke((dzd) obj);
268:                         return Unit.z;
269:                     }
270: 
271:                     public final void invoke(@NotNull dzd dzdVar) {
272:                         Intrinsics.checkNotNullParameter(dzdVar, "$this$likeeDialogStyle");
273:                         dzdVar.d();
274:                     }
275:                 }), new Function0<Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$4
276:                     public /* bridge */ /* synthetic */ Object invoke() {
277:                         m24748invoke();
278:                         return Unit.z;
279:                     }
280: 
281:                     /* renamed from: invoke, reason: collision with other method in class */
282:                     public final void m24748invoke() {
283:                     }
284:                 }, new Function2<Integer, Pair<? extends ButtonType, ? extends CharSequence>, Boolean>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$5
285:                     @NotNull
286:                     public final Boolean invoke(int i2, @NotNull Pair<? extends ButtonType, ? extends CharSequence> pair) {
287:                         Intrinsics.checkNotNullParameter(pair, "<anonymous parameter 1>");
288:                         return Boolean.TRUE;
289:                     }
290: 

### `sg/bigo/maillogin/verifycode/MailPinCodeVerifyActivity.java`

...
1: package sg.bigo.maillogin.verifycode;
2: 
3: import android.content.DialogInterface;
4: import android.content.Intent;
5: import android.os.Bundle;
6: import android.os.CountDownTimer;
7: import android.os.SystemClock;
...
28: import kotlin.jvm.internal.Intrinsics;
29: import material.core.DialogAction;
30: import material.core.MaterialDialog;
31: import org.jetbrains.annotations.NotNull;
32: import org.jetbrains.annotations.Nullable;
33: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
34: import sg.bigo.likee.login.EmailBusinessType;
35: import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
36: import sg.bigo.live.login.b;
37: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
38: import video.like.c8m;
39: import video.like.enf;
40: import video.like.h9k;
41: import video.like.ktd;
42: import video.like.kxf;
43: import video.like.nxl;
...
57: 
58:     /* renamed from: g0 */
59:     private kxf f14251g0;
60: 
61:     /* renamed from: h0 */
62:     private EMailVerifyCodeEntrance f14252h0;
63: 
64:     /* renamed from: i0 */
65:     @Nullable
66:     private h9k f14253i0;
67: 
68:     /* renamed from: j0 */
...
118: 
119:     /* renamed from: x0 */
120:     @NotNull
121:     private final h9k.y f14268x0 = new C5322x();
122: 
123:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$v */
124:     public static final class CountDownTimerC5320v extends CountDownTimer {
125:         CountDownTimerC5320v() {
126:             super(120000L, 1000L);
127:         }
128: 
129:         @Override // android.os.CountDownTimer
130:         public final void onFinish() {
131:             MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
132:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
133:             MailPinCodeVerifyActivity mailPinCodeVerifyActivity = MailPinCodeVerifyActivity.this;
134:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f14252h0;
135:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = null;
136:             if (eMailVerifyCodeEntrance2 == null) {
137:                 Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
138:                 eMailVerifyCodeEntrance2 = null;
139:             }
140:             if (eMailVerifyCodeEntrance != eMailVerifyCodeEntrance2) {
141:                 EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE;
142:                 EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = mailPinCodeVerifyActivity.f14252h0;
143:                 if (eMailVerifyCodeEntrance5 == null) {
144:                     Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
145:                 } else {
146:                     eMailVerifyCodeEntrance3 = eMailVerifyCodeEntrance5;
147:                 }
148:                 if (eMailVerifyCodeEntrance4 != eMailVerifyCodeEntrance3) {
149:                     return;
150:                 }
151:             }
152:             if (mailPinCodeVerifyActivity.f14266v0) {
153:                 return;
154:             }
155:             if (mailPinCodeVerifyActivity.f14265u0 == null || !((mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f14265u0) == null || mailLoginVerifyHintHalfDialog.isVisible())) {
156:                 wcp wcpVar = mailPinCodeVerifyActivity.f14259o0;
157:                 if (wcpVar != null) {
158:                     wcpVar.m21401c();
159:                 }
160:                 mailPinCodeVerifyActivity.f14266v0 = true;
161:             }
...
164:         @Override // android.os.CountDownTimer
165:         public final void onTick(long j) {
166:         }
167:     }
168: 
169:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$w */
170:     public static final class C5321w implements vca {
171:         C5321w() {
172:         }
173: 
174:         @Override // video.like.vca
175:         @Nullable
...
185:         }
186: 
187:         @Override // video.like.vca
188:         /* renamed from: I0 */
189:         public final void mo14710I0() {
190:             MailPinCodeVerifyActivity.m14690Ij(MailPinCodeVerifyActivity.this);
191:         }
192: 
193:         @Override // video.like.vca
194:         @Nullable
195:         /* renamed from: J0 */
196:         public final String mo14711J0() {
197:             return MailPinCodeVerifyActivity.m14705xj(MailPinCodeVerifyActivity.this);
198:         }
199: 
200:         @Override // video.like.vca
201:         @NotNull
202:         public final CompatBaseActivity<?> getActivity() {
203:             return MailPinCodeVerifyActivity.this;
...
210:         }
211: 
212:         @Override // video.like.vca
213:         @NotNull
214:         /* renamed from: k */
215:         public final EMailVerifyCodeEntrance mo14712k() {
216:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = MailPinCodeVerifyActivity.this.f14252h0;
217:             if (eMailVerifyCodeEntrance != null) {
218:                 return eMailVerifyCodeEntrance;
219:             }
220:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
221:             return null;
222:         }
223:     }
224: 
225:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$x */
226:     public static final class C5322x implements h9k.y {
227:         C5322x() {
228:         }
229: 
230:         public final void onFinish() {
231:             MailPinCodeVerifyActivity.this.m14693Lj();
232:         }
233: 
234:         public final void onRemainTime(int i) {
235:             MailPinCodeVerifyActivity.m14689Hj(MailPinCodeVerifyActivity.this, i);
236:         }
237:     }
238: 
239:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$y */
240:     public /* synthetic */ class C5323y {
241: 
242:         /* renamed from: z */
243:         public static final /* synthetic */ int[] f14272z;
244: 
245:         static {
246:             int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
247:             try {
248:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
249:             } catch (NoSuchFieldError unused) {
250:             }
251:             try {
252:                 iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 2;
253:             } catch (NoSuchFieldError unused2) {
254:             }
255:             try {
256:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 3;
257:             } catch (NoSuchFieldError unused3) {
258:             }
259:             try {
260:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 4;
261:             } catch (NoSuchFieldError unused4) {
262:             }
263:             try {
264:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 5;
265:             } catch (NoSuchFieldError unused5) {
266:             }
267:             try {
268:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 6;
269:             } catch (NoSuchFieldError unused6) {
270:             }
271:             try {
272:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 7;
273:             } catch (NoSuchFieldError unused7) {
274:             }
275:             f14272z = iArr;
276:         }
277:     }
278: 
279:     /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$z */
280:     public static final class C5324z {
281:         public C5324z(DefaultConstructorMarker defaultConstructorMarker) {
282:         }
283:     }
284: 
285:     static {
286:         new C5324z(null);
287:     }
288: 
289:     /* JADX WARN: Multi-variable type inference failed */
290:     /* renamed from: Hj */
291:     public static final void m14689Hj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, long j) {
292:         kxf kxfVar = mailPinCodeVerifyActivity.f14251g0;
293:         kxf kxfVar2 = null;
294:         if (kxfVar == null) {
295:             Intrinsics.throwUninitializedPropertyAccessException("binding");
296:             kxfVar = null;
297:         }
...
311:             kxfVar2.f19329b.setText(mailPinCodeVerifyActivity.getString(2131891371, String.valueOf(j)));
312:         }
313:     }
314: 
315:     /* renamed from: Ij */
316:     public static final void m14690Ij(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
317:         h9k h9kVar = mailPinCodeVerifyActivity.f14253i0;
318:         if (h9kVar != null) {
319:             h9kVar.w();
320:         }
321:         h9k h9kVar2 = mailPinCodeVerifyActivity.f14253i0;
322:         if (h9kVar2 != null) {
...
337:                     return;
338:                 }
339:                 return;
340:             }
341:         }
342:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
343:         if (eMailVerifyCodeEntrance == null) {
344:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
345:             eMailVerifyCodeEntrance = null;
346:         }
347:         enf enfVarY = enf.y();
348:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
349:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
350:         enfVarY.w(372);
351:         Oi(0, 2131887371, 2131893504, 2131893237, new MaterialDialog.a() { // from class: video.like.gxf
352:             /* renamed from: x */
353:             public final void m17033x(MaterialDialog materialDialog, DialogAction dialogAction) {
354:                 MailPinCodeVerifyActivity.m14699rj(this.f17578z, materialDialog, dialogAction);
...
384:             case 5:
385:             case 6:
386:             case 7:
387:                 s4q s4qVar = this.f14261q0;
388:                 if (s4qVar != null) {
389:                     EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
390:                     if (eMailVerifyCodeEntrance == null) {
391:                         Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
392:                         eMailVerifyCodeEntrance = null;
393:                     }
394:                     s4qVar.m20300x(eMailVerifyCodeEntrance);
395:                     break;
396:                 }
397:                 break;
398:         }
399:         int i = this.f14255k0;
400:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f14252h0;
401:         if (eMailVerifyCodeEntrance2 == null) {
402:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
403:             eMailVerifyCodeEntrance2 = null;
404:         }
405:         boolean z = this.f14264t0;
406:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance2, "eEntrance");
407:         enf enfVarY = enf.y();
408:         enfVarY.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
409:         Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
410:         enfVarY.o("code_fillin_type", z ? "2" : "1");
411:         enfVarY.w(371);
412:         if (i == 1) {
413:             LikeBaseReporter.getInstance(9, uxd.class).with("source", (byte) 1).report();
414:         } else if (i == 2) {
...
447:         }
448:     }
449: 
450:     /* JADX WARN: Multi-variable type inference failed */
451:     /* renamed from: mj */
452:     public static boolean m14694mj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i, KeyEvent keyEvent) throws NumberFormatException {
453:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
454:         Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
455:         Intrinsics.checkNotNullParameter(keyEvent, "event");
456:         if (66 != i || keyEvent.getAction() != 0) {
457:             return false;
458:         }
459:         mailPinCodeVerifyActivity.getClass();
460:         if (editText.getText().length() == 6) {
...
465:         return true;
466:     }
467: 
468:     /* JADX WARN: Multi-variable type inference failed */
469:     /* renamed from: nj */
470:     public static boolean m14695nj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i) throws NumberFormatException {
471:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
472:         Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
473:         if (i != 6) {
474:             return false;
475:         }
476:         mailPinCodeVerifyActivity.getClass();
477:         if (editText.getText().length() == 6) {
478:             mailPinCodeVerifyActivity.m14692Kj();
...
481:         }
482:         return true;
483:     }
484: 
485:     /* renamed from: oj */
486:     public static void m14696oj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
487:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
488:         wcp wcpVar = mailPinCodeVerifyActivity.f14259o0;
489:         if (wcpVar != null) {
490:             wcpVar.m21401c();
491:         }
492:     }
493: 
494:     /* renamed from: pj */
495:     public static void m14697pj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
496:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
497:         mailPinCodeVerifyActivity.m14691Jj();
498:     }
499: 
500:     /* renamed from: qj */
501:     public static void m14698qj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
502:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
503:         mailPinCodeVerifyActivity.m14691Jj();
504:     }
505: 
506:     /* renamed from: rj */
507:     public static void m14699rj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
508:         Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
509:         Intrinsics.checkNotNullParameter(materialDialog, "dialog");
510:         Intrinsics.checkNotNullParameter(dialogAction, "which");
511:         if (dialogAction != DialogAction.NEGATIVE) {
512:             mailPinCodeVerifyActivity.fi();
513:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
514:             if (eMailVerifyCodeEntrance == null) {
515:                 Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
516:                 eMailVerifyCodeEntrance = null;
517:             }
518:             enf enfVarY = enf.y();
519:             enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
520:             Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
521:             enfVarY.w(384);
522:             return;
523:         }
524:         mailPinCodeVerifyActivity.finish();
525:         b.K();
526:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f14252h0;
527:         if (eMailVerifyCodeEntrance2 == null) {
528:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
529:             eMailVerifyCodeEntrance2 = null;
530:         }
531:         enf enfVarY2 = enf.y();
532:         enfVarY2.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
533:         Intrinsics.checkNotNullExpressionValue(enfVarY2, "setParam(...)");
534:         enfVarY2.w(383);
535:     }
536: 
537:     /* renamed from: xj */
538:     public static final String m14705xj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
539:         kxf kxfVar = mailPinCodeVerifyActivity.f14251g0;
540:         if (kxfVar == null) {
541:             Intrinsics.throwUninitializedPropertyAccessException("binding");
542:             kxfVar = null;
543:         }
544:         Object text = kxfVar.f19337y.getText();
...
548:         return text.toString();
549:     }
550: 
551:     /* JADX WARN: Multi-variable type inference failed */
552:     /* renamed from: zj */
553:     public static final void m14707zj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
554:         byte value;
555:         if (TextUtils.isEmpty(mailPinCodeVerifyActivity.f14256l0)) {
556:             String string = mailPinCodeVerifyActivity.getString(2131887368, mailPinCodeVerifyActivity.f14256l0);
557:             Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
558:             pkp.w(string, 1);
559:             return;
560:         }
561:         h9k h9kVar = mailPinCodeVerifyActivity.f14253i0;
562:         if (h9kVar == null) {
563:             return;
564:         }
565:         if (h9kVar.e(PinCodeType.UNKNOWN)) {
566:             pkp.w(mailPinCodeVerifyActivity.getString(2131887373, mailPinCodeVerifyActivity.f14256l0), 1);
567:             return;
568:         }
569:         Enum r0 = mailPinCodeVerifyActivity.f14252h0;
570:         if (r0 == null) {
571:             Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
572:             r0 = null;
...
591:             default:
592:                 value = EmailBusinessType.TYPE_DEFAULT.getValue();
593:                 break;
594:         }
595:         try {
596:             ktd.x(mailPinCodeVerifyActivity.f14256l0, value, new C5328x(mailPinCodeVerifyActivity));
597:         } catch (YYServiceUnboundException unused) {
598:         }
599:     }
600: 
601:     /* JADX WARN: Multi-variable type inference failed */
602:     public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
...
615:             if (kxfVar == null) {
616:                 Intrinsics.throwUninitializedPropertyAccessException("binding");
617:                 kxfVar = null;
618:             }
619:             View view = kxfVar.f19332f;
620:             Intrinsics.checkNotNullExpressionValue(view, "vNewUiCodeTouchHotArea");
621:             vmfVar.b(view, motionEvent, currentFocus);
622:         }
623:         return zDispatchTouchEvent;
624:     }
625: 
626:     public final void finish() {

### `sg/bigo/pay/sdk/google/GoogleBilling.java`

...
103:             }
104:             q2kVar.mo8410y(1, "obfuscatedAccountId is null", null);
105:             return null;
106:         }
107:         byte[] bArrDecode = Base64.decode(lp2Var.m18404y(), 0);
108:         Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(chargePara…rgeToken, Base64.DEFAULT)");
109:         Charset charset = Charsets.UTF_8;
110:         JSONObject jSONObject = new JSONObject(new String(bArrDecode, charset));
111:         String strOptString = jSONObject.optString("token");
112:         jSONObject.optString("signature");
113:         byte[] bArrDecode2 = Base64.decode(strOptString, 0);
114:         Intrinsics.checkExpressionValueIsNotNull(bArrDecode2, "Base64.decode(realToken, Base64.DEFAULT)");
115:         JSONObject jSONObject2 = new JSONObject(new String(bArrDecode2, charset));
116:         pjm.m19426x("chargeToken:" + jSONObject2);
117:         String strOptString2 = jSONObject2.optString("kongHost");
118:         if (strOptString2 == null || strOptString2.length() == 0) {
119:             hlpVar = null;
120:             q2kVar.mo8410y(1, "kongHost is null", null);

### `sg/bigo/uplinksms/AbstractC5376y.java`

...
16:         public w() {
17:             this((short) 0, 1, null);
18:         }
19: 
20:         public w(short s2) {
21:             super("VerifyUplinkSmsPinCode", null);
22:             this.f14389z = s2;
23:         }
24: 
25:         public /* synthetic */ w(short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
26:             this((i & 1) != 0 ? (short) 0 : s2);
27:         }

### `sg/bigo/uplinksms/C5364a.java`

...
25:         this.f14366y = z;
26:     }
27: 
28:     /* renamed from: Ug */
29:     public final void m14789Ug(int i, int i2) {
30:         hrp.x("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
31:         C5373v c5373v = this.f14367z;
32:         c5373v.emit(c5373v.m14819ak(), new r8q(this.f14366y, i, i2));
33:     }
34: 
35:     @Nullable
36:     public final IBinder asBinder() {
37:         return null;
38:     }
39: 
40:     /* renamed from: c2 */
41:     public final void m14790c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
42:         hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i + ", requiredPincodeType:" + i2);
43:         boolean z = this.f14366y;
44:         C5373v c5373v = this.f14367z;
45:         if (j2 == 0 || str4 == null || str4.length() == 0) {
46:             c5373v.emit(c5373v.m14819ak(), new r8q(z, 500, i2));
47:             return;
48:         }

### `sg/bigo/uplinksms/C5365b.java`

...
25:         this.f14368y = z;
26:     }
27: 
28:     /* renamed from: Ug */
29:     public final void m14791Ug(int i, int i2) {
30:         hrp.x("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
31:         C5373v c5373v = this.f14369z;
32:         c5373v.emit(c5373v.m14819ak(), new r8q(this.f14368y, i, i2));
33:     }
34: 
35:     @Nullable
36:     public final IBinder asBinder() {
37:         return null;
38:     }
39: 
40:     /* renamed from: c2 */
41:     public final void m14792c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
42:         hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i);
43:         boolean z = this.f14368y;
44:         C5373v c5373v = this.f14369z;
45:         if (j2 == 0 || str4 == null || str4.length() == 0) {
46:             c5373v.emit(c5373v.m14819ak(), new r8q(z, 500, i2));
47:             return;
48:         }

### `sg/bigo/uplinksms/C5370g.java`

...
27:     }
28: 
29:     /* renamed from: Wc */
30:     public final void m14805Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
31:         UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f14376z;
32:         hrp.x("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode fail, reason=" + i + ",data=" + str + ",mOpType=" + uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getOpType());
33:         uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14776bk(), new o8q(i, str, this.f14375y));
34:     }
35: 
36:     @Nullable
37:     public final IBinder asBinder() {
38:         return null;
39:     }
40: 
41:     /* renamed from: f4 */
42:     public final void m14806f4(@Nullable Map<Object, Object> map) throws RemoteException {
43:         UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f14376z;
44:         hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode onOpSuccess");
45:         try {
46:             yk3.P(uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum());
47:         } catch (YYServiceUnboundException unused) {
48:         }
49:         uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14777ck(), new p8q(this.f14375y));
50:         uplinkSmsVerifyViewModelImpl.m14779dk().m14793c();

### `sg/bigo/uplinksms/C5372u.java`

...
27:         this.f14379y = z;
28:     }
29: 
30:     /* renamed from: Ug */
31:     public final void m14811Ug(int i, int i2) throws RemoteException {
32:         hrp.x("UplinkSmsSendViewModelImpl", "bindGetPin onOpFailed " + i + ", requiredPincodeType：" + i2);
33:         C5373v c5373v = this.f14380z;
34:         c5373v.emit(c5373v.m14819ak(), new r8q(this.f14379y, i, i2));
35:     }
36: 
37:     @Nullable
38:     public final IBinder asBinder() {

### `sg/bigo/uplinksms/C5373v.java`

...
110:                             wVar2.b(strA);
111:                         } else {
112:                             hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin: " + zM14828y);
113:                             boolean zN = sg.bigo.live.login.b.n(gn0.w());
114:                             emit(wVar, Boolean.valueOf(zM14828y));
115:                             ktd.u(m14821ck().getPhoneVerifyParams().getSecurityUid(), m14821ck().getBusinessType(), false, zN, PinCodeType.UPLINK_SMS.getValue(), new C5364a(this, zM14828y));
116:                         }
117:                     } else {
118:                         if (!sph.z(c8m.d(2131891168))) {
119:                             return;
120:                         }
121:                         if (TextUtils.isEmpty(m14821ck().getPhoneWithCountry())) {
122:                             String strA2 = oqh.a(2131888628, new Object[0]);
123:                             Intrinsics.checkNotNullExpressionValue(strA2, "getString(...)");
124:                             wVar2.b(strA2);
125:                         } else {
126:                             hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode: " + zM14828y);
127:                             boolean zN2 = sg.bigo.live.login.b.n(gn0.w());
128:                             emit(wVar, Boolean.valueOf(zM14828y));
129:                             ktd.v(m14821ck().getBusinessType(), PinCodeType.UPLINK_SMS.getValue(), m14821ck().getServerPhoneNum(), new C5365b(this, zM14828y), false, zN2);
130:                         }
131:                     }
132:                 }

### `sg/bigo/uplinksms/UplinkSmsByOtherActivity.java`

...
144:         g96Var.d(zl5.x(22));
145:         g96Var.f(oqh.z(2131099884));
146:         g96Var.b(oqh.z(2131099888));
147:         constraintLayout.setBackground(g96Var.w());
148:         ImageView imageView = c5988noM14759mj.f20478x;
149:         Intrinsics.checkNotNullExpressionValue(imageView, "ivSmsCodeNumCopy");
150:         imageView.setOnClickListener(new s8q(imageView, 200L, this));
151:         ImageView imageView2 = c5988noM14759mj.f20477w;
152:         Intrinsics.checkNotNullExpressionValue(imageView2, "ivSmsPhoneCopy");
153:         imageView2.setOnClickListener(new t8q(imageView2, 200L, this));
154:         ConstraintLayout constraintLayout2 = c5988noM14759mj.f20479y;
155:         Intrinsics.checkNotNullExpressionValue(constraintLayout2, "btnSend");
...
162:         SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
163:         spannableStringBuilder.append((CharSequence) m14760nj().getSendParams().getLocalPhoneNum());
164:         spannableStringBuilder.setSpan(new ForegroundColorSpan(oqh.z(2131099884)), 0, spannableStringBuilder.length(), 18);
165:         m14759mj().f20473c.setText(kxn.z(2131894190, new Object[]{spannableStringBuilder}));
166:         enf enfVarY = enf.y();
167:         enfVarY.o("code_verification_src", String.valueOf(m14760nj().getSendParams().getOpType().toCodeVerificationSrc()));
168:         enfVarY.w(491);
169:     }
170: 
171:     protected final void onDestroy() {
172:         super.onDestroy();
173:     }

### `sg/bigo/uplinksms/UplinkSmsSendDialog.java`

...
174:                 PhoneVerifyChannelChooseActivity.z.z(activity, phoneVerifyParams, statValuePhonePageSource);
175:                 uplinkSmsSendDialog.dismissAllowingStateLoss();
176:                 if (uplinkSmsSendDialog.getParams().isInOtherPage()) {
177:                     if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
178:                         enf enfVarY = enf.y();
179:                         enfVarY.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
180:                         enfVarY.w(521);
181:                         return;
182:                     }
183:                     return;
184:                 }
185:                 if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
186:                     enf enfVarY2 = enf.y();
187:                     enfVarY2.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
188:                     enfVarY2.w(519);
189:                 } else {
190:                     enf enfVarY3 = enf.y();
191:                     enfVarY3.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
192:                     enfVarY3.w(518);
193:                 }
194:             }
195:         }
196:     }
197: 
...
508: 
509:                         /* renamed from: invoke, reason: collision with other method in class */
510:                         public final void m24755invoke() {
511:                             uplinkSmsSendDialog.getPinFailed525Handle(r8qVar);
512:                         }
513:                     }, compatBaseActivity, phoneVerifyParams, pinCodeType);
514:                 }
515:             }
516:         });
517:     }
518: 
519:     private final void initView() {

### `sg/bigo/uplinksms/UplinkSmsVerifyData.java`

...
52:     public static /* synthetic */ UplinkSmsVerifyData copy$default(UplinkSmsVerifyData uplinkSmsVerifyData, UplinkSmsSendParams uplinkSmsSendParams, long j, String str, int i, Object obj) {
53:         if ((i & 1) != 0) {
54:             uplinkSmsSendParams = uplinkSmsVerifyData.sendParams;
55:         }
56:         if ((i & 2) != 0) {
57:             j = uplinkSmsVerifyData.inBoundCode;
58:         }
59:         if ((i & 4) != 0) {
60:             str = uplinkSmsVerifyData.inBoundPhone;
61:         }
62:         return uplinkSmsVerifyData.copy(uplinkSmsSendParams, j, str);
63:     }
...
94:         }
95:         if (!(obj instanceof UplinkSmsVerifyData)) {
96:             return false;
97:         }
98:         UplinkSmsVerifyData uplinkSmsVerifyData = (UplinkSmsVerifyData) obj;
99:         return Intrinsics.areEqual(this.sendParams, uplinkSmsVerifyData.sendParams) && this.inBoundCode == uplinkSmsVerifyData.inBoundCode && Intrinsics.areEqual(this.inBoundPhone, uplinkSmsVerifyData.inBoundPhone);
100:     }
101: 
102:     public final long getInBoundCode() {
103:         return this.inBoundCode;
104:     }
105: 
...
112:     public final UplinkSmsSendParams getSendParams() {
113:         return this.sendParams;
114:     }
115: 
116:     public int hashCode() {
117:         int iHashCode = this.sendParams.hashCode() * 31;
118:         long j = this.inBoundCode;
119:         return ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.inBoundPhone.hashCode();
120:     }
121: 
122:     public final void setInBoundCode(long j) {
123:         this.inBoundCode = j;
...
128:         this.inBoundPhone = str;
129:     }
130: 
131:     @NotNull
132:     public String toString() {
133:         return "UplinkSmsVerifyData(sendParams=" + this.sendParams + ", inBoundCode=" + this.inBoundCode + ", inBoundPhone=" + this.inBoundPhone + ")";
134:     }
135: 
136:     @Override // android.os.Parcelable
137:     public void writeToParcel(@NotNull Parcel parcel, int i) {
138:         Intrinsics.checkNotNullParameter(parcel, "out");
139:         parcel.writeParcelable(this.sendParams, i);

### `sg/bigo/uplinksms/UplinkSmsVerifyDialog.java`

...
90: 
91:     @NotNull
92:     public static final String TAG = "UplinkSmsVerifyDialog";
93:     public static final int TIME_TO_SEND_REQ = 5;
94:     public lod binding;
95:     private int lastCheckPinFailedCode = 500;
96:     public UplinkSmsVerifyData params;
97:     public d9q uplinkSmsVerifyViewModel;
98: 
99:     /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$y */
100:     public static final class C5360y implements o7b {
101:         C5360y() {
...
106:             return null;
107:         }
108: 
109:         public final void onOpFailed(int i) throws RemoteException {
110:             UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
111:             if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
112:                 uplinkSmsVerifyDialog.doLoginForward();
113:             }
114:         }
115: 
116:         /* renamed from: w */
117:         public final void m14769w() throws RemoteException {
118:             UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
119:             if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
120:                 uplinkSmsVerifyDialog.doLoginForward();
121:             }
122:         }
123:     }
124: 
125:     /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$z */
...
197:                 public static final /* synthetic */ int[] f14351z;
198: 
199:                 static {
200:                     int[] iArr = new int[LoginOperationType.values().length];
201:                     try {
202:                         iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 1;
203:                     } catch (NoSuchFieldError unused) {
204:                     }
205:                     try {
206:                         iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
207:                     } catch (NoSuchFieldError unused2) {
208:                     }
209:                     try {
210:                         iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 3;
211:                     } catch (NoSuchFieldError unused3) {
212:                     }
213:                     try {
214:                         iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
215:                     } catch (NoSuchFieldError unused4) {
216:                     }
217:                     f14351z = iArr;
218:                 }
219:             }
220: 
...
254:                     LoginOperationType loginOperationType = LoginOperationType.OPERATION_FORGET_PW;
255:                     if (opType == loginOperationType) {
256:                         sg.bigo.live.login.b.J(false);
257:                         sg.bigo.live.login.b.E("10", (PinCodeType) null);
258:                     }
259:                     if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == LoginOperationType.VERIFY_RESET_PWD_BY_CODE) {
260:                         i = 15;
261:                     } else if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == loginOperationType) {
262:                         i = 14;
263:                     } else {
264:                         int i3 = xc3.z;
265:                         i = 1;
266:                     }
267:                     SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
268:                     String phoneWithCountry = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
269:                     byte businessType = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
270:                     String strValueOf = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
271:                     int value = PinCodeType.UPLINK_SMS.getValue();
272:                     zVar.getClass();
273:                     SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry, businessType, i, strValueOf, value, (PhoneCallLogData) null, (byte[]) null);
274:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
275:                     activity2.finish();
276:                     return;
...
287:                     }
288:                     n9i.z();
289:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
290:                     activity2.finish();
291:                     if (!df.x()) {
292:                         SimplifyPwSettingActivity.z.v(SimplifyPwSettingActivity.l0, activity2, UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry(), PinCodeType.PIN_CODE.getValue());
293:                     }
294:                     sg.bigo.core.eventbus.z.y().w((Bundle) null, "bind_phone_success");
295:                     return;
296:                 }
297:                 if (i2 == 4) {
298:                     UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
...
302:                     sg.bigo.live.login.b.H();
303:                     return;
304:                 }
305:                 sg.bigo.live.login.b.J(false);
306:                 sg.bigo.live.login.b.E("10", (PinCodeType) null);
307:                 if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE) {
308:                     sg.bigo.live.login.b.H();
309:                     return;
310:                 }
311:                 SimplifyPwSettingActivity.z zVar2 = SimplifyPwSettingActivity.l0;
312:                 String phoneWithCountry2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
313:                 byte businessType2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
314:                 String strValueOf2 = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
315:                 int value2 = PinCodeType.UPLINK_SMS.getValue();
316:                 zVar2.getClass();
317:                 SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry2, businessType2, 7, strValueOf2, value2, (PhoneCallLogData) null, (byte[]) null);
318:                 UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
319:             }
320:         });
...
346:             }
347: 
348:             public final void invoke(@NotNull o8q o8qVar) {
349:                 FragmentManager supportFragmentManager;
350:                 Intrinsics.checkNotNullParameter(o8qVar, "it");
351:                 hrp.u(UplinkSmsVerifyDialog.TAG, ": checkPinFailed code:" + o8qVar.m19004z() + " ");
352:                 UplinkSmsVerifyDialog.this.setLastCheckPinFailedCode(o8qVar.m19004z());
353:                 if (o8qVar.m19004z() == 521 || o8qVar.m19004z() == 524 || o8qVar.m19004z() == 2 || o8qVar.m19004z() == 5 || o8qVar.m19004z() == 13 || o8qVar.m19004z() == 11) {
354:                     return;
355:                 }
356:                 UplinkSmsVerifyDialog.this.reportCheckFailed(o8qVar.m19004z(), o8qVar.m19002x());
357:                 int iM19004z = o8qVar.m19004z();
358:                 if (iM19004z == 409) {
...
561:         sg.bigo.live.login.b.D("10", (PinCodeType) null);
562:     }
563: 
564:     static /* synthetic */ void reportCheckFailed$default(UplinkSmsVerifyDialog uplinkSmsVerifyDialog, int i, long j, int i2, Object obj) {
565:         if ((i2 & 1) != 0) {
566:             i = uplinkSmsVerifyDialog.lastCheckPinFailedCode;
567:         }
568:         uplinkSmsVerifyDialog.reportCheckFailed(i, j);
569:     }
570: 
571:     @NotNull
572:     protected bgr binding() {
...
610: 
611:     public int getGravity() {
612:         return 17;
613:     }
614: 
615:     public final int getLastCheckPinFailedCode() {
616:         return this.lastCheckPinFailedCode;
617:     }
618: 
619:     public int getLayoutID() {
620:         return 1845755906;
621:     }
622: 
...
699:                 UplinkSmsVerifyDialog.onOpFailed$lambda$6(this.f14730z, materialDialog, dialogAction);
700:             }
701:         });
702:         if (i == 13 && Utils.L(getContext())) {
703:             Bundle bundle = new Bundle();
704:             bundle.putString("EXTRA", "PinCodeVerifyActivity:loginWithPinCode");
705:             sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
706:         }
707:     }
708: 
709:     public final void setBinding(@NotNull lod lodVar) {
710:         Intrinsics.checkNotNullParameter(lodVar, "<set-?>");
711:         this.binding = lodVar;
712:     }
713: 
714:     public final void setLastCheckPinFailedCode(int i) {
715:         this.lastCheckPinFailedCode = i;
716:     }
717: 
718:     public final void setParams(@NotNull UplinkSmsVerifyData uplinkSmsVerifyData) {
719:         Intrinsics.checkNotNullParameter(uplinkSmsVerifyData, "<set-?>");
720:         this.params = uplinkSmsVerifyData;
721:     }

### `sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl$checkPinCode$1.java`

...
16: import video.like.gn4;
17: import video.like.hrp;
18: import video.like.s23;
19: import video.like.zm0;
20: 
21: @gn4(c = "sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$checkPinCode$1", f = "UplinkSmsVerifyViewModel.kt", l = {}, m = "invokeSuspend")
22: @Metadata
23: /* loaded from: /tmp/likee-dex/classes19.dex */
24: final class UplinkSmsVerifyViewModelImpl$checkPinCode$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
25:     final /* synthetic */ short $extraFlag;
26:     int label;
27:     final /* synthetic */ UplinkSmsVerifyViewModelImpl this$0;
28: 
29:     /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
30:     UplinkSmsVerifyViewModelImpl$checkPinCode$1(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, short s2, Continuation<? super UplinkSmsVerifyViewModelImpl$checkPinCode$1> continuation) {
31:         super(2, continuation);
32:         this.this$0 = uplinkSmsVerifyViewModelImpl;
33:         this.$extraFlag = s2;
34:     }
35: 
36:     @NotNull
37:     public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
38:         return new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this.this$0, this.$extraFlag, continuation);
39:     }
40: 
41:     @Nullable
42:     public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
43:         return create(ew3Var, continuation).invokeSuspend(Unit.z);
44:     }
...
51:         }
52:         kotlin.u.y(obj);
53:         byte reportType = this.this$0.m14782gk().getSendParams().getPhoneVerifyParams().getReportType();
54:         if (reportType == 5 || reportType == 6) {
55:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.this$0;
56:             hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinAndBindPhone param:" + uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundPhone());
57:             try {
58:                 zm0.n(uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum(), (int) uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode(), uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getReportType(), new C5368e(uplinkSmsVerifyViewModelImpl, System.currentTimeMillis()));
59:             } catch (YYServiceUnboundException e) {
60:                 hrp.w("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone error", e);
61:             }
62:         } else if (reportType == 8) {
63:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = this.this$0;
64:             uplinkSmsVerifyViewModelImpl2.getClass();
65:             long jCurrentTimeMillis = System.currentTimeMillis();
66:             int securityUid = uplinkSmsVerifyViewModelImpl2.m14782gk().getSendParams().getPhoneVerifyParams().getSecurityUid();
67:             byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl2.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
68:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
69:             s23.u(securityUid, bytes, PinCodeType.UPLINK_SMS.getValue(), new C5369f(uplinkSmsVerifyViewModelImpl2, jCurrentTimeMillis));
70:         } else {
71:             UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl3 = this.this$0;
72:             short s2 = this.$extraFlag;
73:             hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode param:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundPhone());
74:             long jCurrentTimeMillis2 = System.currentTimeMillis();
75:             boolean z = uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
76:             long serverPhoneNum = uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getServerPhoneNum();
77:             byte[] bytes2 = String.valueOf(uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
78:             Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
79:             s23.v(serverPhoneNum, bytes2, uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getPhoneVerifyParams().getReportType(), s2, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C5370g(uplinkSmsVerifyViewModelImpl3, jCurrentTimeMillis2));
80:         }
81:         return Unit.z;
82:     }
83: }

### `sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl.java`

...
145:         uplinkSmsVerifyViewModelImpl.getClass();
146:         hrp.u("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone");
147:         try {
148:             boolean z = uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
149:             long serverPhoneNum = uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum();
150:             byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
151:             Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
152:             s23.v(serverPhoneNum, bytes, (byte) 5, (short) 0, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C5371h(uplinkSmsVerifyViewModelImpl, j));
153:         } catch (YYServiceUnboundException e) {
154:             hrp.w("UplinkSmsVerifyViewModelImpl", "regetCookie error", e);
155:         }
156:     }
...
183:                 }
184:                 return;
185:             }
186:         }
187:         short sM14827y = ((AbstractC5376y.w) lhVar).m14827y();
188:         hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinCode opType:" + m14782gk().getSendParams().getPhoneVerifyParams().getOpType() + ", businessType:" + ((int) m14782gk().getSendParams().getPhoneVerifyParams().getReportType()));
189:         JobSupport jobSupport = this.f14357f;
190:         if (jobSupport != null) {
191:             jobSupport.a((CancellationException) null);
192:         }
193:         this.f14357f = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this, sM14827y, null), 3);
194:     }
195: 
196:     @NotNull
197:     /* renamed from: bk */
198:     public final sg.bigo.arch.mvvm.w<o8q> m14776bk() {
199:         return this.f14360v;

### `sg/bigo/videohistory/page/VideoHistoryProtoKt.java`

...
93:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse2 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
94:                 Integer num2 = (getViewHistoryResponse2 != null || (itemsList = getViewHistoryResponse2.getItemsList()) == null) ? null : new Integer(itemsList.size());
95:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse3 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
96:                 Integer num3 = getViewHistoryResponse3 == null ? new Integer(getViewHistoryResponse3.getViewHistorySizeLimit()) : null;
97:                 GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse4 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
98:                 hrp.u("VideoHistoryProto", "sendGetVideoHistory: resCode: " + num + ", size: " + num2 + ", size limit: " + num3 + ", valid day: " + (getViewHistoryResponse4 != null ? new Integer(getViewHistoryResponse4.getViewHistoryValidTimeDay()) : null));
99:                 return zVar;
100:             }
101:             u.y(objZ);
102:         }
103:         final String str = "welog.video/Video/GetViewHistory";
104:         GetVideoHistory.GetViewHistoryRequest.z zVarNewBuilder = GetVideoHistory.GetViewHistoryRequest.newBuilder();
...
166:         if (getViewHistoryResponse32 == null) {
167:         }
168:         GetVideoHistory.GetViewHistoryResponse getViewHistoryResponse42 = (GetVideoHistory.GetViewHistoryResponse) xb2.z(zVar);
169:         if (getViewHistoryResponse42 != null) {
170:         }
171:         hrp.u("VideoHistoryProto", "sendGetVideoHistory: resCode: " + num + ", size: " + num2 + ", size limit: " + num3 + ", valid day: " + (getViewHistoryResponse42 != null ? new Integer(getViewHistoryResponse42.getViewHistoryValidTimeDay()) : null));
172:         return zVar;
173:     }
174: 
175:     /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
176:     @Nullable
177:     /* renamed from: z */

### `video/like/axl.java`

...
24:         return this.f14955z;
25:     }
26: 
27:     @NotNull
28:     public final String toString() {
29:         return "RegCheckPinCodeFailedData(reason=" + this.f14955z + ")";
30:     }
31: 
32:     /* renamed from: z */
33:     public final int m15572z() {
34:         return this.f14955z;
35:     }

### `video/like/bfn.java`

...
352:                     }
353:                 });
354:             }
355:             boolean zI = l68.d().i(this.f15120n.getOwnerUid());
356:             w.z.getClass();
357:             w.z.z(30).with("refer", Integer.valueOf(gva.w())).with("seq_id", Long.valueOf(((BigoMessage) this.f15120n).sendSeq)).with("from_uid", Integer.valueOf(((BigoMessage) this.f15120n).uid)).with("room_id", Long.valueOf(this.f15120n.getRoomId())).with("live_uid", Long.valueOf(Uid.from(this.f15120n.getOwnerUid()).longValue())).with("to_uid", omb.y(((BigoMessage) this.f15120n).chatId, ((BigoMessage) this.f15120n).chatType)).with("follow_status", zI ? "1" : MakeCommonException.ERROR_CODE_OTHE
358:             if (!TextUtils.isEmpty(this.f15120n.getDispatchId())) {
359:                 w wVarZ = w.z.z(103);
360:                 Object obj = this.f15129w;
361:                 if (obj instanceof BaseTimelineActivity) {
362:                     wVarZ.with("group_chat_id", Long.valueOf(((BaseTimelineActivity) obj).m1258Dj()));
363:                 }

### `video/like/bxl.java`

...
24:     /* renamed from: z */
25:     @NotNull
26:     private final String f15349z;
27: 
28:     public bxl(@NotNull String str, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable PhoneCallLogData phoneCallLogData) {
29:         Intrinsics.checkNotNullParameter(str, "pinCodeStr");
30:         this.f15349z = str;
31:         this.f15348y = bArr;
32:         this.f15347x = bArr2;
33:         this.f15346w = phoneCallLogData;
34:     }
35: 
...
54:         return iHashCode3 + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
55:     }
56: 
57:     @NotNull
58:     public final String toString() {
59:         return "RegCheckPinCodeSucceedData(pinCodeStr=" + this.f15349z + ", cookie=" + Arrays.toString(this.f15348y) + ", salt=" + Arrays.toString(this.f15347x) + ", callLog=" + this.f15346w + ")";
60:     }
61: 
62:     @Nullable
63:     /* renamed from: w */
64:     public final byte[] m15763w() {
65:         return this.f15347x;

### `video/like/chi.java`

...
134:         int i = this.f15586y;
135:         String str2 = this.f15585x;
136:         byte b = this.f15584w;
137:         byte b2 = this.f15583v;
138:         byte b3 = this.f15582u;
139:         return " PCS_64CheckEmailPinCodeReq{email=" + str + ",seqId=" + i + ",pinCode=" + str2 + ",businesstype=" + ((int) b) + ",needSalt=" + ((int) b2) + ",linkedStep=" + ((int) b3) + ",clientInfo=" + this.f15579b + ",clientVersionCode=" + this.f15580c + ",antibanClient=" + this.f15581d + "}";
140:     }
141: 
142:     /* renamed from: u */
143:     public final void m15913u(@NotNull bd0 bd0Var) {
144:         Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
145:         this.f15581d = bd0Var;

### `video/like/dhi.java`

...
82:         return iZ + IProtocolCompat32.z.z(id0Var, true);
83:     }
84: 
85:     @NotNull
86:     public final String toString() {
87:         return " PCS_64CheckEmailPinCodeRes{resCode=" + this.f15939z + ",seqId=" + this.f15938y + ",pincodeCookie=" + this.f15937x + ",salt=" + this.f15936w + ",antibanServer=" + this.f15935v;
88:     }
89: 
90:     @Nullable
91:     /* renamed from: u */
92:     public final String m16135u() {
93:         return this.f15937x;

### `video/like/dwf.java`

...
35:     /* renamed from: y */
36:     public void m16235y(@NotNull Context context, @NotNull pvq pvqVar) {
37:         Intrinsics.checkNotNullParameter(context, "context");
38:         Intrinsics.checkNotNullParameter(pvqVar, "params");
39:         von.y().getClass();
40:         g2c g2cVarZ = von.z("/mailLogin/verifyCode");
41:         g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
42:         g2cVarZ.a("mail", pvqVar.x());
43:         g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
44:         g2cVarZ.a("country_code", pvqVar.z());
45:         g2cVarZ.c(context);
46:     }
...
48:     /* renamed from: z */
49:     public void m16236z(@NotNull Context context, @NotNull pvq pvqVar, int i) {
50:         Intrinsics.checkNotNullParameter(context, "context");
51:         Intrinsics.checkNotNullParameter(pvqVar, "params");
52:         von.y().getClass();
53:         g2c g2cVarZ = von.z("/mailLogin/verifyCode");
54:         g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
55:         g2cVarZ.a("mail", pvqVar.x());
56:         g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
57:         g2cVarZ.a("country_code", pvqVar.z());
58:         g2cVarZ.d((Activity) context, i);
59:     }

### `video/like/ehi.java`

...
90:         return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
91:     }
92: 
93:     @NotNull
94:     public final String toString() {
95:         return " PCS_64CheckIfRegisteredReq{seqId=" + this.f16387z + ",account=" + this.f16386y + ",accountType=" + this.f16385x + ",clientInfo=" + this.f16384w + ",clientVersionCode=" + this.f16383v + "}";
96:     }
97: 
98:     /* renamed from: u */
99:     public final void m16343u(@Nullable String str) {
100:         this.f16386y = str;
101:     }

### `video/like/ekm.java`

...
2: 
3: import android.view.View;
4: import java.util.HashSet;
5: import sg.bigo.maillogin.bind.MailBindActivity;
6: import sg.bigo.maillogin.pwdLogin.MailPasswordLoginActivity;
7: import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
8: 
9: /* loaded from: /tmp/likee-dex/classes13.dex */
10: public final class ekm implements jkm {
11: 
12:     /* renamed from: z */
13:     private ikm f16423z;
...
55:     public ekm() {
56:         ikm ikmVar = new ikm();
57:         this.f16423z = ikmVar;
58:         ikmVar.z(MailPasswordLoginActivity.class, "/maillogin/mailloginwithpwd");
59:         ikmVar.z(MailBindActivity.class, "/maillogin/mailbind");
60:         ikmVar.z(MailPinCodeVerifyActivity.class, "/maillogin/verifycode");
61:         ikmVar.w(new C5608z());
62:         ikmVar.v(new C5607y());
63:     }
64: 
65:     /* renamed from: z */
66:     public ikm m16358z() {

### `video/like/f18.java`

...
43:             PhoneVerifyParams phoneVerifyParamsM8714sj = flashCallVerifyActivity.m8714sj();
44:             StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.FLASHCALL;
45:             zVar.getClass();
46:             PhoneVerifyChannelChooseActivity.z.z(flashCallVerifyActivity, phoneVerifyParamsM8714sj, statValuePhonePageSource);
47:             enf enfVarY = enf.y();
48:             enfVarY.o("code_verification_src", String.valueOf(flashCallVerifyActivity.m8714sj().getOpType().toCodeVerificationSrc()));
49:             enfVarY.w(517);
50:         }
51:     }
52: }

### `video/like/f9q.java`

...
18:     @NotNull
19:     private final UpLoadState f16769z;
20: 
21:     public f9q(@NotNull UpLoadState upLoadState, @NotNull CreateCollectResCode createCollectResCode) {
22:         Intrinsics.checkNotNullParameter(upLoadState, "upLoadState");
23:         Intrinsics.checkNotNullParameter(createCollectResCode, "resCode");
24:         this.f16769z = upLoadState;
25:         this.f16768y = createCollectResCode;
26:     }
27: 
28:     public /* synthetic */ f9q(UpLoadState upLoadState, CreateCollectResCode createCollectResCode, int i, DefaultConstructorMarker defaultConstructorMarker) {
29:         this(upLoadState, (i & 2) != 0 ? CreateCollectResCode.RES_SUCCESS : createCollectResCode);

### `video/like/fhi.java`

...
83:         return h1l.z(this.f16890x) + 14;
84:     }
85: 
86:     @NotNull
87:     public final String toString() {
88:         return " PCS_64CheckIfRegisteredRes{resCode=" + this.f16892z + ",seqId=" + this.f16891y + ",account=" + this.f16890x + ",accountType=" + this.f16889w + ",registerFlag=" + ((int) this.f16888v) + ",setpasswordFlag=" + ((int) this.f16887u) + "}";
89:     }
90: 
91:     /* renamed from: u */
92:     public final int m16615u() {
93:         return this.f16889w;
94:     }

### `video/like/fmi.java`

...
50:         return 12;
51:     }
52: 
53:     @NotNull
54:     public final String toString() {
55:         return " PCS_CheckUserReceiveStarRes{seqId=" + this.f16960z + ",resCode=" + this.f16959y + ",isReceived=" + this.f16958x + "}";
56:     }
57: 
58:     /* renamed from: u */
59:     public final int m16652u() {
60:         return this.f16958x;
61:     }

### `video/like/g8r.java`

...
55:         this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, 0, 8191, null);
56:     }
57: 
58:     public g8r(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, @NotNull String str2, int i11) {
59:         Intrinsics.checkNotNullParameter(str, VideoMetaDataInfo.MAP_KEY_PATH);
60:         Intrinsics.checkNotNullParameter(str2, "codecInfo");
61:         this.f17242z = str;
62:         this.f17241y = i;
63:         this.f17240x = i2;
64:         this.f17239w = i3;
65:         this.f17238v = i4;
66:         this.f17237u = i5;

### `video/like/h0k.java`

...
32: 
33:     /* renamed from: z */
34:     private final boolean f17618z;
35: 
36:     public h0k(boolean z, int i, @NotNull String str, short s2, @NotNull String str2, @Nullable String str3, @Nullable Map<Object, Object> map) {
37:         Intrinsics.checkNotNullParameter(str, "emailAddress");
38:         Intrinsics.checkNotNullParameter(str2, "passwordMd5");
39:         this.f17618z = z;
40:         this.f17617y = i;
41:         this.f17616x = str;
42:         this.f17615w = s2;
43:         this.f17614v = str2;

### `video/like/hz6.java`

...
60:         this.f18006u = true;
61:         this.f18005a = true;
62:         MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(str);
63:         this.f18009x = mediaCodecCreateEncoderByType;
64:         try {
65:             Intrinsics.checkNotNull(mediaCodecCreateEncoderByType);
66:             mediaCodecCreateEncoderByType.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
67:         } catch (Exception e) {
68:             jkf jkfVar = jkf.f18769z;
69:             jkf.m17814y("VideoEncoderCore", "Media Encoder configure failed.", e);
70:         }
71:         if (StringsKt.o(str, "video", false)) {
72:             try {
73:                 MediaCodec mediaCodec = this.f18009x;
74:                 Intrinsics.checkNotNull(mediaCodec);
75:                 this.f18011z = mediaCodec.createInputSurface();
76:             } catch (Exception e2) {
77:                 jkf jkfVar2 = jkf.f18769z;
78:                 jkf.m17814y("VideoEncoderCore", "createInputSurface failed.", e2);
79:             }
80:         }
81:         try {
82:             MediaCodec mediaCodec2 = this.f18009x;
83:             Intrinsics.checkNotNull(mediaCodec2);
84:             mediaCodec2.start();
85:         } catch (MediaCodec.CodecException unused) {
86:         }
87:         this.f18008w = new MediaCodec.BufferInfo();
88:     }
89: 
...
106:     public final void m17318w() {
107:         int i = pkf.f21332y;
108:         Intrinsics.checkNotNullParameter(new Object[0], "args");
109:         MediaCodec mediaCodec = this.f18009x;
110:         if (mediaCodec != null) {
111:             Intrinsics.checkNotNull(mediaCodec);
112:             mediaCodec.stop();
113:             MediaCodec mediaCodec2 = this.f18009x;
114:             Intrinsics.checkNotNull(mediaCodec2);
115:             mediaCodec2.release();
116:             this.f18009x = null;
117:         }
118:         jz6 jz6Var = this.f18007v;
119:         if (jz6Var != null) {
120:             Intrinsics.checkNotNull(jz6Var);
...
129:         MediaCodec mediaCodec = this.f18009x;
130:         if (mediaCodec == null || audioRecord == null) {
131:             return;
132:         }
133:         try {
134:             Intrinsics.checkNotNull(mediaCodec);
135:             iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
136:         } catch (Exception e) {
137:             jkf jkfVar = jkf.f18769z;
138:             jkf.m17814y("VideoEncoderCore", "Encoder dequeueInputBuffer error", e);
139:             iDequeueInputBuffer = -1;
140:         }
141:         if (iDequeueInputBuffer >= 0) {
142:             MediaCodec mediaCodec2 = this.f18009x;
143:             Intrinsics.checkNotNull(mediaCodec2);
144:             ByteBuffer inputBuffer = mediaCodec2.getInputBuffer(iDequeueInputBuffer);
145:             Intrinsics.checkNotNull(inputBuffer);
146:             inputBuffer.clear();
147:             int i2 = audioRecord.read(inputBuffer, i);
148:             if (i2 > 0) {
149:                 if (z2) {
150:                     MediaCodec mediaCodec3 = this.f18009x;
151:                     Intrinsics.checkNotNull(mediaCodec3);
152:                     mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, i2, 0L, z ? 0 : 4);
153:                 } else {
154:                     MediaCodec mediaCodec4 = this.f18009x;
155:                     Intrinsics.checkNotNull(mediaCodec4);
156:                     mediaCodec4.queueInputBuffer(iDequeueInputBuffer, 0, i2, j, z ? 0 : 4);
157:                 }
158:             }
159:         }
160:         m17321z(false, false);
161:     }
...
172:         if (z) {
173:             int i = pkf.f21332y;
174:             Intrinsics.checkNotNullParameter(new Object[0], "args");
175:             try {
176:                 MediaCodec mediaCodec = this.f18009x;
177:                 Intrinsics.checkNotNull(mediaCodec);
178:                 mediaCodec.signalEndOfInputStream();
179:             } catch (Exception unused) {
180:             }
181:         }
182:         MediaCodec mediaCodec2 = this.f18009x;
183:         Intrinsics.checkNotNull(mediaCodec2);
184:         ByteBuffer[] outputBuffers = mediaCodec2.getOutputBuffers();
185:         Intrinsics.checkNotNullExpressionValue(outputBuffers, "getOutputBuffers(...)");
186:         while (true) {
187:             try {
188:                 MediaCodec mediaCodec3 = this.f18009x;
189:                 Intrinsics.checkNotNull(mediaCodec3);
190:                 int iDequeueOutputBuffer = mediaCodec3.dequeueOutputBuffer(bufferInfo, KevaImpl.PrivateConstants.REPORT_VALUE_SIZE_THRESHOLD);
191:                 if (iDequeueOutputBuffer == -1) {
192:                     if (!z) {
193:                         return;
194:                     }
195:                     int i2 = pkf.f21332y;
196:                     Intrinsics.checkNotNullParameter(new Object[0], "args");
197:                 } else if (iDequeueOutputBuffer == -3) {
198:                     MediaCodec mediaCodec4 = this.f18009x;
199:                     Intrinsics.checkNotNull(mediaCodec4);
200:                     outputBuffers = mediaCodec4.getOutputBuffers();
201:                     Intrinsics.checkNotNullExpressionValue(outputBuffers, "getOutputBuffers(...)");
202:                 } else if (iDequeueOutputBuffer == -2) {
203:                     MediaCodec mediaCodec5 = this.f18009x;
204:                     Intrinsics.checkNotNull(mediaCodec5);
205:                     MediaFormat outputFormat = mediaCodec5.getOutputFormat();
206:                     Intrinsics.checkNotNullExpressionValue(outputFormat, "getOutputFormat(...)");
207:                     jkf jkfVar = jkf.f18769z;
208:                     jkf.m17815z("VideoEncoderCore", "encoder output format changed: " + outputFormat);
209:                     if (z2) {
210:                         vcg vcgVar = this.f18010y;
...
253:                                 Intrinsics.checkNotNull(byteBuffer);
254:                                 vcgVar5.m21134z(byteBuffer, bufferInfo);
255:                             }
256:                         }
257:                         MediaCodec mediaCodec7 = this.f18009x;
258:                         Intrinsics.checkNotNull(mediaCodec7);
259:                         mediaCodec7.releaseOutputBuffer(iDequeueOutputBuffer, false);
260:                         if ((bufferInfo.flags & 4) != 0) {
261:                             if (z) {
262:                                 int i4 = pkf.f21332y;
263:                                 Intrinsics.checkNotNullParameter(new Object[0], "args");
264:                                 return;

### `video/like/i0k.java`

...
17:     /* renamed from: z */
18:     @NotNull
19:     private final String f18017z;
20: 
21:     public i0k(@NotNull String str, @NotNull String str2, short s2) {
22:         Intrinsics.checkNotNullParameter(str, "emailAddress");
23:         Intrinsics.checkNotNullParameter(str2, "password");
24:         this.f18017z = str;
25:         this.f18016y = str2;
26:         this.f18015x = s2;
27:     }
28: 

### `video/like/if6.java`

...
15:     /* renamed from: z */
16:     @NotNull
17:     private final EOAuthErrCode f18169z;
18: 
19:     public if6(@NotNull EOAuthErrCode eOAuthErrCode, @NotNull String str) {
20:         Intrinsics.checkNotNullParameter(eOAuthErrCode, "resCode");
21:         Intrinsics.checkNotNullParameter(str, "resMsg");
22:         this.f18169z = eOAuthErrCode;
23:         this.f18168y = str;
24:     }
25: 
26:     public final boolean equals(@Nullable Object obj) {

### `video/like/iwf.java`

...
36: 
37:     /* renamed from: z */
38:     private final boolean f18458z;
39: 
40:     public iwf(boolean z, int i, @Nullable String str, @NotNull String str2, @NotNull String str3, short s2, @NotNull String str4, @Nullable Map<String, String> map) {
41:         Intrinsics.checkNotNullParameter(str2, "emailAddress");
42:         Intrinsics.checkNotNullParameter(str3, "pinCode");
43:         Intrinsics.checkNotNullParameter(str4, "newPassword");
44:         this.f18458z = z;
45:         this.f18457y = i;
46:         this.f18456x = str;
47:         this.f18455w = str2;
48:         this.f18454v = str3;

### `video/like/ixf.java`

...
67: 
68:     /* renamed from: z */
69:     @NonNull
70:     private final RelativeLayout f18480z;
71: 
72:     private ixf(@NonNull RelativeLayout relativeLayout, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull SmsVerifyButton smsVerifyButton, @NonNull LinearLayout linearLayout2, @NonNull View view, @NonNull EditText editText, @NonNull EditText editText2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout3, @NonNull Toolbar toolbar, @NonNull EmailSuffixView emailSuffixView) {
73:         this.f18480z = relativeLayout;
74:         this.f18479y = linearLayout;
75:         this.f18478x = textView;
76:         this.f18477w = smsVerifyButton;
77:         this.f18476v = linearLayout2;
78:         this.f18475u = view;
...
136:                                                             i = 1996554279;
137:                                                             if (((TextView) flk.z(1996554279, viewInflate)) != null) {
138:                                                                 i = 1996554283;
139:                                                                 EmailSuffixView emailSuffixViewZ = flk.z(1996554283, viewInflate);
140:                                                                 if (emailSuffixViewZ != null) {
141:                                                                     return new ixf((RelativeLayout) viewInflate, linearLayout, textView, smsVerifyButtonZ, linearLayout2, viewZ, editText, editText2, imageView, imageView2, linearLayout3, toolbarZ, emailSuffixViewZ);
142:                                                                 }
143:                                                             }
144:                                                         }
145:                                                     }
146:                                                 }
147:                                             }

### `video/like/k3m.java`

...
1: package video.like;
2: 
3: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
4: 
5: /* loaded from: /tmp/likee-dex/classes13.dex */
6: public final /* synthetic */ class k3m {
7: 
8:     /* renamed from: z */
9:     public static final /* synthetic */ int[] f18927z;
10: 
11:     static {
12:         int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
13:         try {
14:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
15:         } catch (NoSuchFieldError unused) {
16:         }
17:         try {
18:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 2;
19:         } catch (NoSuchFieldError unused2) {
20:         }
21:         try {
22:             iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
23:         } catch (NoSuchFieldError unused3) {
24:         }
25:         try {
26:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 4;
27:         } catch (NoSuchFieldError unused4) {
28:         }
29:         try {
30:             iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 5;
31:         } catch (NoSuchFieldError unused5) {
32:         }
33:         f18927z = iArr;
34:     }
35: }

### `video/like/nxl.java`

...
12: import kotlin.jvm.internal.DefaultConstructorMarker;
13: import kotlin.jvm.internal.Intrinsics;
14: import material.core.MaterialDialog;
15: import org.jetbrains.annotations.NotNull;
16: import org.jetbrains.annotations.Nullable;
17: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
18: import sg.bigo.likee.login.EmailBusinessType;
19: import sg.bigo.live.setting.SimplifyPwSettingActivity;
20: import video.like.beans.UserRegisterInfo;
21: 
22: /* loaded from: /tmp/likee-dex/classes13.dex */
23: public final class nxl {
...
72:                     Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
73:                     if (nxlVar2.f20571u.m1()) {
74:                         return;
75:                     }
76:                     enf enfVarY = enf.y();
77:                     EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = nxlVar2.f20576z.mo14712k();
78:                     Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
79:                     int i4 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
80:                     if (i4 != 1) {
81:                         i3 = 2;
82:                         if (i4 != 2 && i4 != 3) {
83:                             i3 = (i4 == 4 || i4 == 5) ? 3 : 0;
84:                         }
85:                     } else {
...
135:                 public final void run() {
136:                     nxl nxlVar2 = nxlVar;
137:                     Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
138:                     long jCurrentTimeMillis = (System.currentTimeMillis() - nxlVar2.f20576z.mo14709H0()) / 1000;
139:                     enf enfVarY = enf.y();
140:                     EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = nxlVar2.f20576z.mo14712k();
141:                     Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
142:                     int i2 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
143:                     int i3 = 1;
144:                     if (i2 != 1) {
145:                         if (i2 != 2) {
146:                             i3 = 3;
147:                             if (i2 == 3) {
148:                                 i3 = 2;

### `video/like/o8q.java`

...
42:         return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
43:     }
44: 
45:     @NotNull
46:     public final String toString() {
47:         return "UplinkCheckPinFailedData(code=" + this.f20665z + ", data=" + this.f20664y + ", startTime=" + this.f20663x + ")";
48:     }
49: 
50:     /* renamed from: x */
51:     public final long m19002x() {
52:         return this.f20663x;
53:     }

### `video/like/oc7.java`

...
111: 
112:     @Override // video.like.bja
113:     /* renamed from: p */
114:     public final void mo15692p(@NotNull String str, @NotNull NLEVideoEncodeSettings nLEVideoEncodeSettings, @NotNull EOExportCompileListenerAdapter eOExportCompileListenerAdapter) {
115:         Intrinsics.checkNotNullParameter(str, "outputPath");
116:         Intrinsics.checkNotNullParameter(nLEVideoEncodeSettings, "settings");
117:         Intrinsics.checkNotNullParameter(eOExportCompileListenerAdapter, "listener");
118:         jkf jkfVar = jkf.f18769z;
119:         jkf.m17813x(m16982x1(), "compile called");
120:         m16981w1().getExporterApi().compile(str, nLEVideoEncodeSettings, eOExportCompileListenerAdapter);
121:     }
122: 

### `video/like/on6.java`

...
244:             SplitError splitError3 = SplitError.POSITION_TOO_CLOSE_TO_BOUNDARIES;
245:             c1935z.onError(splitError3.getCode(), splitError3.getMsg());
246:             return null;
247:         }
248:         NLETrack mainTrack2 = m16980v1().getModel().getMainTrack();
249:         PairSlotSlot pairSlotSlotSplitGetBackSlotPair = mainTrack2 != null ? mainTrack2.splitGetBackSlotPair(currentPosition) : null;
250:         if (pairSlotSlotSplitGetBackSlotPair != null) {
251:             if (pairSlotSlotSplitGetBackSlotPair.getFirst() == null || pairSlotSlotSplitGetBackSlotPair.getSecond() == null) {
252:                 pairSlotSlotSplitGetBackSlotPair = null;
253:             }
254:             if (pairSlotSlotSplitGetBackSlotPair != null) {
255:                 SplitError splitError4 = SplitError.SUCCESS;
256:                 c1935z.onError(splitError4.getCode(), splitError4.getMsg());
257:                 pairSlotSlotSplitGetBackSlotPair.getFirst().setEndTransition(null);
258:                 rtm.m20203z(m16980v1(), commitLevel);
259:                 return new Pair(pairSlotSlotSplitGetBackSlotPair.getFirst(), pairSlotSlotSplitGetBackSlotPair.getSecond());
260:             }
261:         }
262:         SplitError splitError5 = SplitError.UNKNOWN_ERROR;
263:         c1935z.onError(splitError5.getCode(), splitError5.getMsg());
264:         return null;
265:     }

### `video/like/otp.java`

...
3: import kotlin.jvm.internal.DefaultConstructorMarker;
4: import org.jetbrains.annotations.NotNull;
5: import org.jetbrains.annotations.Nullable;
6: 
7: /* loaded from: /tmp/likee-dex/classes21.dex */
8: public final class otp {
9: 
10:     /* renamed from: y */
11:     private final long f20931y;
12: 
13:     /* renamed from: z */
14:     private final long f20932z;
15: 
16:     public otp() {
17:         this(0L, 0L, 3, null);
18:     }
19: 
20:     public otp(long j, long j2) {
21:         this.f20932z = j;
22:         this.f20931y = j2;
23:     }
24: 
25:     public /* synthetic */ otp(long j, long j2, int i, DefaultConstructorMarker defaultConstructorMarker) {
26:         this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? 0L : j2);
27:     }
28: 
29:     public final boolean equals(@Nullable Object obj) {
30:         if (this == obj) {
31:             return true;
32:         }
33:         if (!(obj instanceof otp)) {
34:             return false;
35:         }
36:         otp otpVar = (otp) obj;
37:         return this.f20932z == otpVar.f20932z && this.f20931y == otpVar.f20931y;
38:     }
39: 
40:     public final int hashCode() {
41:         long j = this.f20932z;
42:         int i = ((int) (j ^ (j >>> 32))) * 31;
43:         long j2 = this.f20931y;

### `video/like/ptp.java`

...
159:     @NotNull
160:     private final ueh f21479t;
161: 
162:     /* renamed from: u */
163:     @NotNull
164:     private final ueh<otp> f21480u;
165: 
166:     /* renamed from: v */
167:     @NotNull
168:     private final ueh<NLEModel> f21481v;
169: 
170:     /* renamed from: x */
...
256:     }
257: 
258:     public ptp() {
259:         ueh<NLEModel> uehVar = new ueh<>();
260:         this.f21481v = uehVar;
261:         ueh<otp> uehVar2 = new ueh<>();
262:         this.f21480u = uehVar2;
263:         ueh<Boolean> uehVar3 = new ueh<>();
264:         uehVar3.setValue(Boolean.FALSE);
265:         this.f21462b = uehVar3;
266:         ueh<Boolean> uehVar4 = new ueh<>();
267:         uehVar4.setValue(Boolean.TRUE);
...
929:                 ptpVar.f21469j.setValue(arrayList6);
930:                 ptpVar.f21470k.setValue(arrayList5);
931:                 ptpVar.f21471l.setValue(arrayList2);
932:             }
933:         }
934:         ueh<otp> uehVar3 = ptpVar.f21480u;
935:         VecNLETrackSPtr tracks3 = nLEModel.getTracks();
936:         Intrinsics.checkNotNullExpressionValue(tracks3, str);
937:         ArrayList arrayList13 = new ArrayList();
938:         for (NLETrack nLETrack5 : tracks3) {
939:             NLETrack nLETrack6 = nLETrack5;
940:             if (!Intrinsics.areEqual(nLETrack6.getExtra("follow_max"), "FALSE") && nLETrack6.getEnable()) {
...
948:             if (nLETrack7.getMaxEnd() > maxEnd) {
949:                 maxEnd = nLETrack7.getMaxEnd();
950:             }
951:         }
952:         NLETrack mainTrack3 = nLEModel.getMainTrack();
953:         uehVar3.setValue(new otp(maxEnd, mainTrack3 != null ? mainTrack3.getMaxEnd() : 0L));
954:         ptpVar.f21481v.setValue(nLEModel);
955:         ptpVar.f21462b.postValue(Boolean.valueOf(!rtm.m20195j(nLEModel)));
956:         ptpVar.f21463c.setValue(Boolean.TRUE);
957:         ptpVar.f21484y = nLEModel;
958:         ptpVar.f21483x = nLEModel2;
959:         if (ptpVar.f21482w) {

### `video/like/q2n.java`

...
67:         return iHashCode2 + (nynVar != null ? nynVar.hashCode() : 0);
68:     }
69: 
70:     @NotNull
71:     public final String toString() {
72:         return "SendStarResData(remainStarCount=" + this.f21589z + ", retCode=" + this.f21588y + ", sendCount=" + this.f21587x + ", userName=" + this.f21586w + ", commentToken=" + this.f21585v + ", fromAd=" + this.f21584u + ", giftSplInfo=" + this.f21583a + ")";
73:     }
74: 
75:     @Nullable
76:     /* renamed from: u */
77:     public final String m19641u() {
78:         return this.f21586w;

### `video/like/q8q.java`

...
47:         return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
48:     }
49: 
50:     @NotNull
51:     public final String toString() {
52:         return "UplinkPinCodeData(localVerify=" + this.f21684z + ", uplinkPhoneNum=" + this.f21683y + ", uplinkPinCode=" + this.f21682x + ")";
53:     }
54: 
55:     /* renamed from: x */
56:     public final long m19692x() {
57:         return this.f21682x;
58:     }

### `video/like/qh6.java`

...
141: 
142:     /* renamed from: q */
143:     public final void m19728q(@NotNull ExoPlaybackException exoPlaybackException) {
144:         Intrinsics.checkNotNullParameter(exoPlaybackException, "error");
145:         ph6 ph6Var = this.f21767z;
146:         ph6Var.f21229f.sendMessage(ph6Var.f21229f.obtainMessage(8, "errorCode: " + exoPlaybackException.getErrorCodeName() + ", msg: " + exoPlaybackException.getMessage() + "}"));
147:     }
148: 
149:     /* renamed from: r */
150:     public final /* synthetic */ void m19729r(Metadata metadata) {
151:     }
152: 

### `video/like/r29.java`

...
17:     /* renamed from: z */
18:     @NotNull
19:     private final String f22106z;
20: 
21:     public r29(@NotNull String str, int i, boolean z) {
22:         Intrinsics.checkNotNullParameter(str, "emailAddress");
23:         this.f22106z = str;
24:         this.f22105y = i;
25:         this.f22104x = z;
26:     }
27: 
28:     public /* synthetic */ r29(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {

### `video/like/r8q.java`

...
36:         return ((((this.f22184z ? 1231 : 1237) * 31) + this.f22183y) * 31) + this.f22182x;
37:     }
38: 
39:     @NotNull
40:     public final String toString() {
41:         return "UplinkPinCodeFailedData(localVerify=" + this.f22184z + ", code=" + this.f22183y + ", requiredPincodeType=" + this.f22182x + ")";
42:     }
43: 
44:     /* renamed from: y */
45:     public final boolean m19992y() {
46:         return this.f22184z;
47:     }

### `video/like/s4q.java`

...
7: import com.yy.iheima.outlets.YYServiceUnboundException;
8: import kotlin.jvm.internal.DefaultConstructorMarker;
9: import kotlin.jvm.internal.Intrinsics;
10: import org.jetbrains.annotations.NotNull;
11: import org.jetbrains.annotations.Nullable;
12: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
13: import sg.bigo.likee.login.EmailBusinessType;
14: import sg.bigo.live.setting.SimplifyPwSettingActivity;
15: import sg.bigo.sdk.blivestat.u;
16: 
17: /* loaded from: /tmp/likee-dex/classes13.dex */
18: public final class s4q {
...
27: 
28:     /* renamed from: video.like.s4q$x */
29:     public static final class C6190x implements lea {
30: 
31:         /* renamed from: y */
32:         final /* synthetic */ EMailVerifyCodeEntrance f22611y;
33: 
34:         C6190x(EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
35:             this.f22611y = eMailVerifyCodeEntrance;
36:         }
37: 
38:         /* renamed from: Ff */
39:         public final void m20301Ff(int i, @Nullable String str, @Nullable byte[] bArr) {
40:             int i2;
41:             s4q s4qVar = s4q.this;
42:             s4qVar.f22609y.S0();
43:             enf enfVarY = enf.y();
44:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = s4qVar.f22610z.mo14712k();
45:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
46:             int i3 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
47:             if (i3 != 1) {
48:                 i2 = 2;
49:                 if (i3 != 2 && i3 != 3) {
50:                     i2 = (i3 == 4 || i3 == 5) ? 3 : 0;
51:                 }
52:             } else {
...
73:             int i2;
74:             s4q s4qVar = s4q.this;
75:             s4qVar.f22609y.S0();
76:             long jCurrentTimeMillis = (System.currentTimeMillis() - s4qVar.f22610z.mo14709H0()) / 1000;
77:             enf enfVarY = enf.y();
78:             EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = s4qVar.f22610z.mo14712k();
79:             Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
80:             int i3 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
81:             if (i3 == 1) {
82:                 i2 = 1;
83:             } else if (i3 != 2) {
84:                 i2 = 3;
85:                 if (i3 == 3) {
86:                     i2 = 2;
...
96:             Intent intent = new Intent();
97:             intent.putExtra("pincode_cookie", str);
98:             intent.putExtra("mail", s4qVar.f22610z.mo14708G0());
99:             s4qVar.f22609y.setResult(-1, intent);
100:             s4qVar.f22609y.finish();
101:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD;
102:             EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f22611y;
103:             if (eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD) {
104:                 SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, s4qVar.f22609y, eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD ? 16 : 1, s4qVar.f22610z.mo14708G0(), EmailBusinessType.TYPE_UPDATE_PASSWORD, s4qVar.f22610z.mo14711J0());
105:             }
106:             u.H().a0(s4qVar.f22609y.getApplicationContext(), "email");
107:         }
108:     }
109: 
110:     /* renamed from: video.like.s4q$y */
...
112: 
113:         /* renamed from: z */
114:         public static final /* synthetic */ int[] f22613z;
115: 
116:         static {
117:             int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
118:             try {
119:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
120:             } catch (NoSuchFieldError unused) {
121:             }
122:             try {
123:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 2;
124:             } catch (NoSuchFieldError unused2) {
125:             }
126:             try {
127:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 3;
128:             } catch (NoSuchFieldError unused3) {
129:             }
130:             try {
131:                 iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 4;
132:             } catch (NoSuchFieldError unused4) {
133:             }
134:             f22613z = iArr;
135:         }
136:     }
137: 
...
150:         this.f22610z = vcaVar;
151:         this.f22609y = vcaVar.getActivity();
152:     }
153: 
154:     /* renamed from: x */
155:     public final void m20300x(@NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
156:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
157:         vca vcaVar = this.f22610z;
158:         if (TextUtils.isEmpty(vcaVar.mo14711J0()) || TextUtils.isEmpty(vcaVar.mo14708G0())) {
159:             pkp.z(2131891373, 1);
160:             return;
161:         }
162:         CompatBaseActivity<?> compatBaseActivity = this.f22609y;
163:         compatBaseActivity.mf(2131893378);
164:         int i = C6191y.f22613z[eMailVerifyCodeEntrance.ordinal()];
165:         byte value = i != 1 ? i != 2 ? (i == 3 || i == 4) ? EmailBusinessType.TYPE_UPDATE_PASSWORD.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue() : EmailBusinessType.TYPE_REBIND_MAIL.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue();
166:         try {
167:             ktd.z(vcaVar.mo14708G0(), vcaVar.mo14711J0(), value, new C6190x(eMailVerifyCodeEntrance));
168:         } catch (YYServiceUnboundException unused) {
169:             compatBaseActivity.S0();
170:         }
171:     }
172: }

### `video/like/sw2.java`

...
58:         return ((iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0)) * 31) + this.f22898u;
59:     }
60: 
61:     @NotNull
62:     public final String toString() {
63:         return "CheckPinCodeAndSetPwdFailedData(reason=" + this.f22903z + ", data=" + this.f22902y + ", lbsSuccess=" + this.f22901x + ", pin=" + this.f22900w + ", callLog=" + this.f22899v + ", extraFlag=" + ((int) this.f22898u) + ")";
64:     }
65: 
66:     /* renamed from: v */
67:     public final int m20464v() {
68:         return this.f22903z;
69:     }

### `video/like/t19.java`

...
13:     /* renamed from: z */
14:     @NotNull
15:     private final String f22932z;
16: 
17:     public t19(@NotNull String str, int i) {
18:         Intrinsics.checkNotNullParameter(str, "emailAddress");
19:         this.f22932z = str;
20:         this.f22931y = i;
21:     }
22: 
23:     public final boolean equals(@Nullable Object obj) {
24:         if (this == obj) {

### `video/like/t6m.java`

...
21:     /* renamed from: z */
22:     @NotNull
23:     private final String f22994z;
24: 
25:     public t6m(@NotNull String str, @NotNull String str2, @NotNull String str3, short s2) {
26:         Intrinsics.checkNotNullParameter(str, "emailAddress");
27:         Intrinsics.checkNotNullParameter(str2, "pinCode");
28:         Intrinsics.checkNotNullParameter(str3, "newPassword");
29:         this.f22994z = str;
30:         this.f22993y = str2;
31:         this.f22992x = str3;
32:         this.f22991w = s2;
33:     }

### `video/like/th6.java`

...
44:     public th6() {
45:         this(0, 0, 0, 0, null, false, false, null, null, 511, null);
46:     }
47: 
48:     public th6(int i, int i2, int i3, int i4, @NotNull NLE_ENCODE_PROFILE nle_encode_profile, boolean z, boolean z2, @Nullable Integer num, @Nullable Float f) {
49:         Intrinsics.checkNotNullParameter(nle_encode_profile, "outputEncodeProfile");
50:         this.f23129z = i;
51:         this.f23128y = i2;
52:         this.f23127x = i3;
53:         this.f23126w = i4;
54:         this.f23125v = nle_encode_profile;
55:         this.f23124u = z;

### `video/like/tsd.java`

...
66:     public final void m20713g(fhi fhiVar) {
67:         if (fhiVar != null) {
68:             if (fhiVar.m16613b() == 200) {
69:                 m20714h(0, fhiVar.m16616x(), fhiVar.m16615u(), fhiVar.m16612a(), fhiVar.m16614c());
70:             } else {
71:                 tjf.x("LbsCheckIfRegister", "LbsCheckIfRegister failed, resCode:" + fhiVar.m16613b());
72:                 m20714h(fhiVar.m16613b(), fhiVar.m16616x(), fhiVar.m16615u(), (byte) 0, (byte) 0);
73:             }
74:         }
75:         if (fhiVar == null) {
76:             m20715d();
77:         }

### `video/like/tw2.java`

...
39:         return iHashCode + (phoneCallLogData == null ? 0 : phoneCallLogData.hashCode());
40:     }
41: 
42:     @NotNull
43:     public final String toString() {
44:         return "CheckPinCodeAndSetPwdSuccessData(pin=" + this.f23347z + ", callLog=" + this.f23346y + ")";
45:     }
46: 
47:     @NotNull
48:     /* renamed from: y */
49:     public final String m20732y() {
50:         return this.f23347z;

### `video/like/u29.java`

...
10:     /* renamed from: z */
11:     @NotNull
12:     private final String f23416z;
13: 
14:     public u29(@NotNull String str) {
15:         Intrinsics.checkNotNullParameter(str, "emailAddress");
16:         this.f23416z = str;
17:     }
18: 
19:     public final boolean equals(@Nullable Object obj) {
20:         if (this == obj) {
21:             return true;

### `video/like/ugp.java`

...
506:                         str2 = strValueOf;
507:                     }
508:                     gva gvaVarV = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
509:                     i2 = itemViewType;
510:                     str3 = strValueOf;
511:                     gvaVarV.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m1551u(bigoMessage))).with("is_multi_game_share", BGLiveShareMess
512:                     if (bigoMessage.msgType == 5) {
513:                         gvaVarV.with("optype", Integer.valueOf(new BGNoticeMessage(bigoMessage).getType()));
514:                     }
515:                     if (bigoMessage.msgType == 2) {
516:                         byte b3 = bigoMessage.status;
517:                         if (b3 == 3) {
...
562:                         strValueOf = str;
563:                         str2 = strValueOf;
564:                         gva gvaVarV2 = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
565:                         i2 = itemViewType;
566:                         str3 = strValueOf;
567:                         gvaVarV2.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m1551u(bigoMessage))).with("is_multi_game_share", BGLiveShar
568:                         if (bigoMessage.msgType == 5) {
569:                         }
570:                         if (bigoMessage.msgType == 2) {
571:                         }
572:                         if (!TextUtils.isEmpty(strValueOf2)) {
573:                         }
...
588:                         str2 = strValueOf;
589:                         strValueOf2 = str2;
590:                         gva gvaVarV22 = gva.v(TECameraResult.Info.TET_BOOSTER_CAMERA_SERVER_TID);
591:                         i2 = itemViewType;
592:                         str3 = strValueOf;
593:                         gvaVarV22.with("source", Integer.valueOf(gva.w())).with("msg_type", Byte.valueOf(bigoMessage.msgType)).with("to_uid", Long.valueOf(bigoMessage.chatId)).with("client_msgid", Long.valueOf(bigoMessage.sendSeq)).with("server_msgid", Long.valueOf(bigoMessage.serverSeq)).with("directional_msgid", Integer.valueOf((int) (bigoMessage.sendSeq >> 32))).with("group_id", groupId).with("is_bot", Boolean.valueOf(ClickUtilsExtKt.m1551u(bigoMessage))).with("is_multi_game_share", BGLiveSha
594:                         if (bigoMessage.msgType == 5) {
595:                         }
596:                         if (bigoMessage.msgType == 2) {
597:                         }
598:                         if (!TextUtils.isEmpty(strValueOf2)) {
599:                         }

### `video/like/usd.java`

...
99:                     bundle.putString("pincode_cookie", strM16135u);
100:                     bundle.putByteArray("salt", bArrM16134b);
101:                     fdaVar.onResult(bundle);
102:                 }
103:             } else {
104:                 tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode failed, resCode:" + dhiVar.m16133a());
105:                 int iM16133a2 = dhiVar.m16133a();
106:                 String strM16135u2 = dhiVar.m16135u();
107:                 byte[] bArrM16134b2 = dhiVar.m16134b();
108:                 if (fdaVar != null) {
109:                     Bundle bundle2 = new Bundle();
110:                     bundle2.putInt("result_code", iM16133a2);
...
119:         }
120:     }
121: 
122:     /* renamed from: d */
123:     public final void m20952d() {
124:         tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode.onAllFailed");
125:         fda fdaVar = this.f23712f;
126:         if (fdaVar != null) {
127:             Bundle bundle = new Bundle();
128:             bundle.putInt("result_code", 13);
129:             bundle.putString("pincode_cookie", null);
130:             bundle.putByteArray("salt", null);

### `video/like/uw2.java`

...
54:         return iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
55:     }
56: 
57:     @NotNull
58:     public final String toString() {
59:         return "CheckPinCodeForLoginFailedData(reason=" + this.f23742z + ", data=" + this.f23741y + ", lbsSuccess=" + this.f23740x + ", pin=" + this.f23739w + ", callLog=" + this.f23738v + ")";
60:     }
61: 
62:     /* renamed from: v */
63:     public final int m20970v() {
64:         return this.f23742z;
65:     }

### `video/like/v0r.java`

...
35: import sg.bigo.live.community.mediashare.detail.newpage.l0;
36: import sg.bigo.live.community.mediashare.detail.newpage.v;
37: import sg.bigo.live.community.mediashare.detail.viewmodel.VideoDetailViewModelImpl;
38: import sg.bigo.live.community.mediashare.detail.viewmodel.n;
39: import sg.bigo.live.community.mediashare.detail.viewmodel.u;
40: import sg.bigo.live.community.mediashare.puller.HotSpotPolyPuller;
41: import sg.bigo.live.community.mediashare.puller.a0;
42: import sg.bigo.live.community.mediashare.puller.f;
43: import sg.bigo.live.community.mediashare.puller.s0;
44: import sg.bigo.live.community.mediashare.sdkvideoplayer.x;
45: import sg.bigo.live.community.mediashare.staggeredgridview.MediaShareFoundFragment;
46: import sg.bigo.live.community.mediashare.stat.RecommendMultiTargetStatComponent;
...
689:                         videoDetailDataSourceO = null;
690:                     } else {
691:                         videoDetailDataSourceO = VideoDetailDataSource.o(VideoDetailDataSource.P(), 38);
692:                         videoDetailDataSourceO.q0(true);
693:                         s0VarG = s0.g(videoDetailDataSourceO.n(), 38);
694:                         if (s0VarG instanceof HotSpotPolyPuller) {
695:                             str2 = "VideoDetailPageV2";
696:                             ((HotSpotPolyPuller) s0VarG).G0(n.z.z(h()).E1());
697:                         } else {
698:                             str2 = "VideoDetailPageV2";
699:                         }
700:                         intentW.putExtra("key_from", videoDetailDataSourceO.n());
701:                     }
702:                     if (videoDetailDataSourceO != null) {

### `video/like/v5m.java`

...
26:     /* renamed from: z */
27:     @NotNull
28:     private final EmailBusinessType f23853z;
29: 
30:     public v5m(@NotNull EmailBusinessType emailBusinessType, boolean z, int i, @NotNull String str, @NotNull String str2) {
31:         Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
32:         Intrinsics.checkNotNullParameter(str, "email");
33:         Intrinsics.checkNotNullParameter(str2, "pinCode");
34:         this.f23853z = emailBusinessType;
35:         this.f23852y = z;
36:         this.f23851x = i;
37:         this.f23850w = str;
38:         this.f23849v = str2;
39:     }

### `video/like/v8q.java`

...
43:             PhoneVerifyParams phoneVerifyParams = uplinkSmsByOtherActivity.m14760nj().getSendParams().getPhoneVerifyParams();
44:             StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.UPLINK;
45:             zVar.getClass();
46:             PhoneVerifyChannelChooseActivity.z.z(uplinkSmsByOtherActivity, phoneVerifyParams, statValuePhonePageSource);
47:             enf enfVarY = enf.y();
48:             enfVarY.o("code_verification_src", String.valueOf(uplinkSmsByOtherActivity.m14760nj().getSendParams().getOpType().toCodeVerificationSrc()));
49:             enfVarY.w(520);
50:         }
51:     }
52: }

### `video/like/vap.java`

...
87:         /* renamed from: z */
88:         @NotNull
89:         private final WeakReference<vap> f23924z;
90: 
91:         public HandlerC6307x(@NotNull vap vapVar) {
92:             Intrinsics.checkNotNullParameter(vapVar, "encoder");
93:             this.f23924z = new WeakReference<>(vapVar);
94:         }
95: 
96:         @Override // android.os.Handler
97:         public final void handleMessage(@NotNull Message message) {
98:             vap vapVar;
...
114:                 case 0:
115:                     synchronized (vapVar.f23907b) {
116:                         vapVar.f23914j = false;
117:                         Unit unit = Unit.z;
118:                     }
119:                     Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.volcengine.effectone.recordersdk.arsdk.effect.imgsrc.video.TextureMovieMICEncoder.EncoderConfig");
120:                     vap.m21098u(vapVar, (C6308y) obj);
121:                     return;
122:                 case 1:
123:                     vap.m21092a(vapVar);
124:                     return;
125:                 case 2:

### `video/like/vca.java`

...
1: package video.like;
2: 
3: import com.yy.iheima.CompatBaseActivity;
4: import org.jetbrains.annotations.NotNull;
5: import org.jetbrains.annotations.Nullable;
6: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
7: 
8: /* loaded from: /tmp/likee-dex/classes13.dex */
9: public interface vca {
10:     @Nullable
11:     /* renamed from: G0 */
12:     String mo14708G0();
...
27:     @Nullable
28:     String getCountryCode();
29: 
30:     @NotNull
31:     /* renamed from: k */
32:     EMailVerifyCodeEntrance mo14712k();
33: }

### `video/like/wcp.java`

...
5: import com.yy.iheima.CompatBaseActivity;
6: import com.yy.iheima.login.ThirdLoginViewContainer;
7: import kotlin.jvm.internal.Intrinsics;
8: import org.jetbrains.annotations.NotNull;
9: import org.jetbrains.annotations.Nullable;
10: import sg.bigo.likee.login.EMailVerifyCodeEntrance;
11: import sg.bigo.live.login.LoginActivity;
12: import sg.bigo.live.login.b;
13: 
14: /* loaded from: /tmp/likee-dex/classes13.dex */
15: public final class wcp {
16: 
...
22:     @Nullable
23:     private jmf f24378w;
24: 
25:     /* renamed from: x */
26:     @NotNull
27:     private final EMailVerifyCodeEntrance f24379x;
28: 
29:     /* renamed from: y */
30:     @NotNull
31:     private final ThirdLoginViewContainer f24380y;
32: 
33:     /* renamed from: z */
34:     @NotNull
35:     private final CompatBaseActivity<?> f24381z;
36: 
37:     public wcp(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull ThirdLoginViewContainer thirdLoginViewContainer, @NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
38:         Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
39:         Intrinsics.checkNotNullParameter(thirdLoginViewContainer, "thirdLoginViewContainer");
40:         Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
41:         this.f24381z = compatBaseActivity;
42:         this.f24380y = thirdLoginViewContainer;
43:         this.f24379x = eMailVerifyCodeEntrance;
44:     }
45: 
46:     /* renamed from: z */
47:     public static void m21398z(wcp wcpVar, ycp ycpVar, omf omfVar) {
48:         Intrinsics.checkNotNullParameter(wcpVar, "this$0");
49:         Intrinsics.checkNotNullParameter(ycpVar, "$it");
...
69:     }
70: 
71:     /* renamed from: a */
72:     public final void m21399a() {
73:         ycp ycpVar;
74:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
75:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
76:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
77:             ycpVar.b();
78:         }
79:     }
80: 
81:     /* renamed from: b */
82:     public final void m21400b(@NotNull Bundle bundle) {
83:         ycp ycpVar;
84:         Intrinsics.checkNotNullParameter(bundle, "outState");
85:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
86:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
87:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
88:             bundle.putInt("auth_type", ycpVar.y());
89:         }
90:         jmf jmfVar = this.f24378w;
91:         if (jmfVar == null || !jmfVar.isShowing()) {
92:             return;
93:         }
...
119:     }
120: 
121:     /* renamed from: u */
122:     public final void m21402u(int i, int i2, @Nullable Intent intent) {
123:         ycp ycpVar;
124:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
125:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
126:         if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
127:             ycpVar.a(i, i2, intent);
128:         }
129:     }
130: 
131:     /* renamed from: v */
132:     public final void m21403v(@Nullable Bundle bundle) {
133:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
134:         ThirdLoginViewContainer thirdLoginViewContainer = this.f24380y;
135:         EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
136:         if (eMailVerifyCodeEntrance2 != eMailVerifyCodeEntrance && eMailVerifyCodeEntrance2 != EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) {
137:             thirdLoginViewContainer.setVisibility(8);
138:             return;
139:         }
140:         ycp ycpVar = this.f24377v;
141:         CompatBaseActivity<?> compatBaseActivity = this.f24381z;
142:         if (ycpVar == null) {

### `video/like/ww2.java`

...
40:         this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : obj);
41:     }
42: 
43:     @NotNull
44:     public final String toString() {
45:         return "CheckResult(code=" + this.f24621y + ", msg='" + this.f24620x + "', needAbnormalHandler=false, intercept=false, extraMap=" + this.f24622z + ')';
46:     }
47: 
48:     @Nullable
49:     /* renamed from: z */
50:     public final Object m21544z() {
51:         return this.f24619w;

### `video/like/ysd.java`

...
78:         LinkedHashMap linkedHashMap = new LinkedHashMap();
79:         linkedHashMap.put("client_version", String.valueOf(fvj.a()));
80:         linkedHashMap.put("devName", Build.BRAND + " " + Build.MODEL);
81:         if (z && (bArrY = tc0.y(yk3.z.u().toString())) != null) {
82:             String strEncodeToString = Base64.encodeToString(bArrY, 2);
83:             Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
84:             linkedHashMap.put("sec_packet", strEncodeToString);
85:         }
86:         t13Var.e(linkedHashMap);
87:         return t13Var;
88:     }
89: 
