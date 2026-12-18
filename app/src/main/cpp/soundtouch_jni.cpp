#include <jni.h>
#include <algorithm>
#include <vector>
#include "SoundTouch.h"

using soundtouch::SoundTouch;

namespace {

inline SoundTouch* fromHandle(jlong handle) {
    return reinterpret_cast<SoundTouch*>(handle);
}

} // namespace

extern "C" {

JNIEXPORT jlong JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeCreate(
        JNIEnv*, jclass, jint sampleRate, jint channels) {
    auto* st = new SoundTouch();
    st->setSampleRate(static_cast<uint>(sampleRate));
    st->setChannels(static_cast<uint>(channels));
    st->setSetting(SETTING_USE_QUICKSEEK, 0);
    st->setSetting(SETTING_USE_AA_FILTER, 0);
    st->setSetting(SETTING_SEQUENCE_MS, 40);
    st->setSetting(SETTING_SEEKWINDOW_MS, 15);
    st->setSetting(SETTING_OVERLAP_MS, 8);
    st->setPitchSemiTones(6.0f);
    st->setRateChange(15.0f);
    st->setTempoChange(0.0f);
    return reinterpret_cast<jlong>(st);
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeDestroy(
        JNIEnv*, jclass, jlong handle) {
    delete fromHandle(handle);
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeSetPitchSemiTones(
        JNIEnv*, jclass, jlong handle, jfloat semiTones) {
    if (auto* st = fromHandle(handle)) {
        st->setPitchSemiTones(semiTones);
    }
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeSetRateChange(
        JNIEnv*, jclass, jlong handle, jfloat ratePercent) {
    if (auto* st = fromHandle(handle)) {
        st->setRateChange(ratePercent);
    }
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeSetTempoChange(
        JNIEnv*, jclass, jlong handle, jfloat tempoPercent) {
    if (auto* st = fromHandle(handle)) {
        st->setTempoChange(tempoPercent);
    }
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeClear(
        JNIEnv*, jclass, jlong handle) {
    if (auto* st = fromHandle(handle)) {
        st->clear();
    }
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativePutSamples(
        JNIEnv* env, jclass, jlong handle, jshortArray samples, jint numSamples) {
    auto* st = fromHandle(handle);
    if (!st || !samples || numSamples <= 0) return;

    jshort* raw = env->GetShortArrayElements(samples, nullptr);
    if (!raw) return;

    std::vector<float> fbuf(static_cast<size_t>(numSamples));
    constexpr float kInvScale = 1.0f / 32768.0f;
    for (jint i = 0; i < numSamples; ++i) {
        fbuf[i] = static_cast<float>(raw[i]) * kInvScale;
    }
    env->ReleaseShortArrayElements(samples, raw, JNI_ABORT);

    st->putSamples(fbuf.data(), static_cast<uint>(numSamples));
}

JNIEXPORT void JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeFlush(
        JNIEnv*, jclass, jlong handle) {
    if (auto* st = fromHandle(handle)) {
        st->flush();
    }
}

JNIEXPORT jint JNICALL
Java_com_x_talkingheros_audio_SoundTouchNative_nativeReceiveSamples(
        JNIEnv* env, jclass, jlong handle, jshortArray outBuffer, jint maxSamples) {
    auto* st = fromHandle(handle);
    if (!st || !outBuffer || maxSamples <= 0) return 0;

    std::vector<float> fbuf(static_cast<size_t>(maxSamples));
    uint received = st->receiveSamples(fbuf.data(), static_cast<uint>(maxSamples));
    if (received == 0) return 0;

    jshort* dst = env->GetShortArrayElements(outBuffer, nullptr);
    if (!dst) return 0;

    for (uint i = 0; i < received; ++i) {
        float scaled = fbuf[i] * 32768.0f;
        scaled = std::max(-32768.0f, std::min(32767.0f, scaled));
        dst[i] = static_cast<jshort>(scaled);
    }
    env->ReleaseShortArrayElements(outBuffer, dst, 0);
    return static_cast<jint>(received);
}

} // extern "C"
