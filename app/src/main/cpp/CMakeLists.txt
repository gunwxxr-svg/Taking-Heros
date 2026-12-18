cmake_minimum_required(VERSION 3.22.1)
project(soundtouch_jni LANGUAGES CXX)

set(SOUNDTOUCH_DIR "${CMAKE_CURRENT_SOURCE_DIR}/soundtouch")

add_library(soundtouch_jni SHARED
    soundtouch_jni.cpp
    "${SOUNDTOUCH_DIR}/src/AAFilter.cpp"
    "${SOUNDTOUCH_DIR}/src/BPMDetect.cpp"
    "${SOUNDTOUCH_DIR}/src/FIFOSampleBuffer.cpp"
    "${SOUNDTOUCH_DIR}/src/FIRFilter.cpp"
    "${SOUNDTOUCH_DIR}/src/InterpolateCubic.cpp"
    "${SOUNDTOUCH_DIR}/src/InterpolateLinear.cpp"
    "${SOUNDTOUCH_DIR}/src/InterpolateShannon.cpp"
    "${SOUNDTOUCH_DIR}/src/PeakFinder.cpp"
    "${SOUNDTOUCH_DIR}/src/RateTransposer.cpp"
    "${SOUNDTOUCH_DIR}/src/SoundTouch.cpp"
    "${SOUNDTOUCH_DIR}/src/TDStretch.cpp"
    "${SOUNDTOUCH_DIR}/src/cpu_detect_x86.cpp"
)

target_include_directories(soundtouch_jni PRIVATE
    "${SOUNDTOUCH_DIR}/include"
    "${SOUNDTOUCH_DIR}/src"
)

target_compile_definitions(soundtouch_jni PRIVATE
    SOUNDTOUCH_FLOAT_SAMPLES=1
    SOUNDTOUCH_DISABLE_X86_OPTIMIZATIONS=1
)

find_library(log-lib log)
target_link_libraries(soundtouch_jni ${log-lib})
