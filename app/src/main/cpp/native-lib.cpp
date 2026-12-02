
#include <jni.h>
#include <string>

extern "C"
JNIEXPORT jstring JNICALL
Java_com_ballidfb_burnout3_MainActivity_getNativeMessage(
        JNIEnv* env,
        jobject /* this */) {

    std::string message =
        "BURNOUT 3 NATIVE ENGINE\n"
        "Native C++ berhasil dimuat.\n"
        "Mesin game sedang dikembangkan.";

    return env->NewStringUTF(message.c_str());
}
