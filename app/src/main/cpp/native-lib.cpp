#include <jni.h>
#include <string>

extern "C" JNIEXPORT jstring JNICALL
Java_com_nullx_app_NativeBridge_keyPartA(JNIEnv* env, jclass) {
    return env->NewStringUTF("Z9Y_A_7c3a");
}

const unsigned char enc_flag[] = {
    0x04, 0x0E, 0x03, 0x05, 0x7B, 0x2C, 0x2E, 0x2A, 0x2A, 0x71, 0x36, 0x32, 0x32, 
    0x71, 0x21, 0x3A, 0x36, 0x31, 0x71, 0x21, 0x72, 0x2D, 0x2F, 0x36, 0x2A, 0x3D, 
    0x36, 0x7D, 0x00
};

extern "C" JNIEXPORT jstring JNICALL
Java_com_nullx_app_NativeBridge_getNativeFlag(JNIEnv* env, jclass) {
    std::string flag;
    for (int i = 0; enc_flag[i] != 0x00; ++i) {
        flag += (char)(enc_flag[i] ^ 0x42);
    }
    return env->NewStringUTF(flag.c_str());
}
