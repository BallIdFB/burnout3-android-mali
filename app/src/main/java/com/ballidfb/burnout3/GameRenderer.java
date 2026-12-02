package com.ballidfb.burnout3;

import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

public class GameRenderer implements GLSurfaceView.Renderer {

    private int program;
    private int positionHandle;
    private int colorHandle;

    private final String vertexShader =
        "attribute vec2 aPosition;" +
        "void main() {" +
        "gl_Position = vec4(aPosition, 0.0, 1.0);" +
        "}";

    private final String fragmentShader =
        "precision mediump float;" +
        "uniform vec4 uColor;" +
        "void main() {" +
        "gl_FragColor = uColor;" +
        "}";

    private int compileShader(int type, String source) {
        int shader = GLES20.glCreateShader(type);
        GLES20.glShaderSource(shader, source);
        GLES20.glCompileShader(shader);
        return shader;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        int vs = compileShader(
            GLES20.GL_VERTEX_SHADER, vertexShader);
        int fs = compileShader(
            GLES20.GL_FRAGMENT_SHADER, fragmentShader);

        program = GLES20.glCreateProgram();
        GLES20.glAttachShader(program, vs);
        GLES20.glAttachShader(program, fs);
        GLES20.glLinkProgram(program);

        positionHandle = GLES20.glGetAttribLocation(
            program, "aPosition");
        colorHandle = GLES20.glGetUniformLocation(
            program, "uColor");
    }

    @Override
    public void onSurfaceChanged(
        GL10 gl, int width, int height) {
        GLES20.glViewport(0, 0, width, height);
    }

    private void draw(float[] points,
                      float r, float g, float b) {

        FloatBuffer buffer = ByteBuffer
            .allocateDirect(points.length * 4)
            .order(ByteOrder.nativeOrder())
            .asFloatBuffer();

        buffer.put(points).position(0);

        GLES20.glUseProgram(program);
        GLES20.glEnableVertexAttribArray(positionHandle);
        GLES20.glVertexAttribPointer(
            positionHandle, 2,
            GLES20.GL_FLOAT, false, 0, buffer);

        GLES20.glUniform4f(
            colorHandle, r, g, b, 1f);

        GLES20.glDrawArrays(
            GLES20.GL_TRIANGLE_STRIP,
            0, points.length / 2);

        GLES20.glDisableVertexAttribArray(positionHandle);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES20.glClearColor(0.35f, 0.65f, 0.85f, 1f);
        GLES20.glClear(GLES20.GL_COLOR_BUFFER_BIT);

        // Rumput
        draw(new float[]{
            -1f,-1f, 1f,-1f, -1f,0.1f, 1f,0.1f
        }, 0.12f, 0.38f, 0.12f);

        // Jalan raya
        draw(new float[]{
            -0.9f,-1f, 0.9f,-1f,
            -0.12f,0.1f, 0.12f,0.1f
        }, 0.20f, 0.20f, 0.22f);

        // Garis tengah
        draw(new float[]{
            -0.018f,-1f, 0.018f,-1f,
            -0.008f,0.1f, 0.008f,0.1f
        }, 1f, 1f, 1f);
    }
}
