#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_ballidfb_burnout3_MainActivity_stringFromJNI(
        JNIEnv* env,
        jobject /* this */) {
    std::string message = "Burnout 3 Android";
    return env->NewStringUTF(message.c_str());
}
