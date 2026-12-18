package com.badlogic.gdx.audio;

import com.badlogic.gdx.jnigen.AntScriptGenerator;
import com.badlogic.gdx.jnigen.BuildConfig;
import com.badlogic.gdx.jnigen.BuildTarget;
import com.badlogic.gdx.jnigen.NativeCodeGenerator;
import com.my.target.bg;

/* JADX INFO: loaded from: classes5.dex */
public class AudioBuild {
    public static void main(String[] args) throws Exception {
        new NativeCodeGenerator().generate(bg.a.fs, "bin", "jni", new String[]{"**/AudioTools.java", "**/KissFFT.java", "**/VorbisDecoder.java", "**/Mpg123Decoder.java", "**/SoundTouch.java"}, (String[]) null);
        String[] headerDirs = {"kissfft", "vorbis", "soundtouch/include", "soundtouch/source/SoundTouch/"};
        String[] cIncludes = {"kissfft/*.c", "vorbis/*.c", "libmpg123/equalizer.c", "libmpg123/index.c", "libmpg123/layer2.c", "libmpg123/synth.c", "libmpg123/dct64.c", "libmpg123/format.c", "libmpg123/layer3.c", "libmpg123/ntom.c", "libmpg123/parse.c", "libmpg123/readers.c", "libmpg123/frame.c", "libmpg123/layer1.c", "libmpg123/libmpg123.c", "libmpg123/optimize.c", "libmpg123/synth_arm.S", "libmpg123/tabinit.c", "libmpg123/id3.c", "libmpg123/stringbuf.c", "libmpg123/icy.c", "libmpg123/icy2utf8.c", "libmpg123/compat.c", "libmpg123/synth_8bit.c", "libmpg123/synth_real.c", "libmpg123/synth_s32.c"};
        String[] cppIncludes = {"**/*AudioTools.cpp", "**/*KissFFT.cpp", "**/*VorbisDecoder.cpp", "**/*SoundTouch.cpp", "**/*Mpg123Decoder.cpp", "soundtouch/source/SoundTouch/*.cpp"};
        String[] cppExcludes = {"**/cpu_detect_x86_win.cpp"};
        BuildConfig buildConfig = new BuildConfig("gdx-audio");
        BuildTarget win32home = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, false);
        win32home.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win32home.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win32home.compilerPrefix = "";
        win32home.buildFileName = "build-windows32home.xml";
        win32home.headerDirs = headerDirs;
        win32home.cIncludes = cIncludes;
        win32home.cppIncludes = cppIncludes;
        win32home.cppExcludes = cppExcludes;
        win32home.excludeFromMasterBuildFile = true;
        win32home.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget win32 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, false);
        win32.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win32.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win32.headerDirs = headerDirs;
        win32.cIncludes = cIncludes;
        win32.cppIncludes = cppIncludes;
        win32.cppExcludes = cppExcludes;
        win32.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget win64 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Windows, true);
        win64.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win64.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        win64.headerDirs = headerDirs;
        win64.cIncludes = cIncludes;
        win64.cppIncludes = cppIncludes;
        win64.cppExcludes = cppExcludes;
        win64.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget lin32 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Linux, false);
        lin32.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        lin32.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        lin32.headerDirs = headerDirs;
        lin32.cIncludes = cIncludes;
        lin32.cppIncludes = cppIncludes;
        lin32.cppExcludes = cppExcludes;
        lin32.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget lin64 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Linux, true);
        lin64.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        lin64.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        lin64.headerDirs = headerDirs;
        lin64.cIncludes = cIncludes;
        lin64.cppIncludes = cppIncludes;
        lin64.cppExcludes = cppExcludes;
        lin64.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget mac = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.MacOsX, false);
        mac.cFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        mac.cppFlags += " -DFIXED_POINT -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        mac.headerDirs = headerDirs;
        mac.cIncludes = cIncludes;
        mac.cppIncludes = cppIncludes;
        mac.cppExcludes = cppExcludes;
        mac.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        BuildTarget android2 = BuildTarget.newDefaultTarget(BuildTarget.TargetOs.Android, false);
        android2.cFlags += " -DFIXED_POINT -D_ARM_ASSEM_ -D__ANDROID__ -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        android2.cppFlags += " -DFIXED_POINT -D_ARM_ASSEM_ -D__ANDROID__ -DMPG123_NO_CONFIGURE -DOPT_GENERIC -DHAVE_STRERROR -DMPG123_NO_LARGENAME";
        android2.headerDirs = headerDirs;
        android2.cIncludes = cIncludes;
        android2.cppIncludes = cppIncludes;
        android2.cppExcludes = cppExcludes;
        android2.preCompileTask = "<copy failonerror=\"true\" tofile=\"soundtouch/include/STTypes.h\" verbose=\"true\" overwrite=\"true\" file=\"STTypes.h.patched\"/>";
        new AntScriptGenerator().generate(buildConfig, new BuildTarget[]{win32home, win32, win64, lin32, lin64, mac, android2});
    }
}
