package com.x.talkingheros.engine;

import android.content.Context;
import android.opengl.GLES30;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.os.SystemClock;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/**
 * OpenGL ES 3.0 3D Stage Renderer for Chai Wala with studio lighting,
 * ground shadow, and real-time procedural shader deformations synced to all actions & speech.
 */
public final class ChaiWalaRenderer implements GLSurfaceView.Renderer {

    public interface ReadyListener {
        void onSceneReady();
    }

    private static final String BG_VERT =
            "#version 300 es\n" +
            "layout(location=0) in vec2 aPos;\n" +
            "out vec2 vUv;\n" +
            "void main() {\n" +
            "  vUv = aPos * 0.5 + 0.5;\n" +
            "  gl_Position = vec4(aPos, 0.999, 1.0);\n" +
            "}\n";

    private static final String BG_FRAG =
            "#version 300 es\n" +
            "precision mediump float;\n" +
            "in vec2 vUv;\n" +
            "out vec4 fragColor;\n" +
            "void main() {\n" +
            "  vec3 topCol = vec3(0.09, 0.12, 0.22);\n" +
            "  vec3 midCol = vec3(0.24, 0.16, 0.14);\n" +
            "  vec3 floorCol = vec3(0.14, 0.10, 0.08);\n" +
            "  vec3 col = mix(floorCol, midCol, smoothstep(0.18, 0.34, vUv.y));\n" +
            "  col = mix(col, topCol, smoothstep(0.34, 0.95, vUv.y));\n" +
            "  // Warm spotlight behind Chai Wala\n" +
            "  float dSpot = length((vUv - vec2(0.5, 0.54)) * vec2(1.0, 1.45));\n" +
            "  col += vec3(0.28, 0.17, 0.09) * exp(-dSpot * dSpot * 5.5);\n" +
            "  // Soft floor contact shadow\n" +
            "  float dShadow = length((vUv - vec2(0.5, 0.205)) * vec2(2.6, 13.0));\n" +
            "  float shadow = 1.0 - 0.58 * exp(-dShadow * dShadow);\n" +
            "  col *= shadow;\n" +
            "  fragColor = vec4(col, 1.0);\n" +
            "}\n";

    private static final String HERO_VERT =
            "#version 300 es\n" +
            "layout(location=0) in vec3 aPos;\n" +
            "layout(location=1) in vec3 aNorm;\n" +
            "uniform mat4 uViewProj;\n" +
            "uniform mat4 uModel;\n" +
            "uniform float uTime;\n" +
            "uniform float uTalkAmp;\n" +
            "uniform float uListenAmt;\n" +
            "uniform float uHeadSnap;\n" +
            "uniform float uBellyPush;\n" +
            "uniform float uFootLeft;\n" +
            "uniform float uFootRight;\n" +
            "uniform float uSquat;\n" +
            "uniform float uLeanZ;\n" +
            "uniform float uHappySway;\n" +
            "out vec3 vWorldPos;\n" +
            "out vec3 vWorldNorm;\n" +
            "out float vHeight;\n" +
            "void main() {\n" +
            "  vec3 p = aPos;\n" +
            "  vec3 n = aNorm;\n" +
            "  float h = p.y;\n" +
            "\n" +
            "  // Anatomical weights across upright Chai Wala mesh (Y in [0, 1.81])\n" +
            "  float headW  = smoothstep(1.18, 1.38, h);\n" +
            "  float jawW   = smoothstep(1.24, 1.36, h) * (1.0 - smoothstep(1.46, 1.58, h)) * smoothstep(0.01, 0.16, p.z);\n" +
            "  float chestW = smoothstep(0.72, 1.00, h) * (1.0 - smoothstep(1.24, 1.38, h));\n" +
            "  float bellyW = exp(-dot(p - vec3(0.0, 0.96, 0.16), p - vec3(0.0, 0.96, 0.16)) * 11.0);\n" +
            "  float footLW = (1.0 - smoothstep(0.06, 0.48, h)) * (1.0 - smoothstep(-0.08, 0.04, p.x));\n" +
            "  float footRW = (1.0 - smoothstep(0.06, 0.48, h)) * smoothstep(-0.04, 0.08, p.x);\n" +
            "\n" +
            "  // 1. Subtle idle breathing & sway\n" +
            "  float breath = sin(uTime * 2.4) * 0.012;\n" +
            "  p.xz *= (1.0 + breath * chestW * 1.4);\n" +
            "  p.y += breath * 0.55 * smoothstep(0.4, 1.3, h);\n" +
            "  p.x += sin(uTime * 1.15) * 0.010 * smoothstep(0.3, 1.7, h);\n" +
            "\n" +
            "  // 2. Listening lean & inquisitive head tilt\n" +
            "  if (uListenAmt > 0.001) {\n" +
            "    p.z += uListenAmt * 0.09 * smoothstep(0.5, 1.6, h);\n" +
            "    float ang = uListenAmt * 0.18;\n" +
            "    vec2 hp = p.xy - vec2(0.0, 1.34);\n" +
            "    float ca = cos(ang), sa = sin(ang);\n" +
            "    p.xy = mix(p.xy, vec2(0.0, 1.34) + vec2(hp.x*ca - hp.y*sa, hp.x*sa + hp.y*ca), headW);\n" +
            "  }\n" +
            "\n" +
            "  // 3. Talking head bob & jaw/mouth bounce driven by SoundTouch RMS amplitude\n" +
            "  if (uTalkAmp > 0.001) {\n" +
            "    p.y -= jawW * uTalkAmp * 0.055;\n" +
            "    p.z += jawW * uTalkAmp * 0.032;\n" +
            "    p.y += headW * sin(uTime * 22.0) * uTalkAmp * 0.018;\n" +
            "    p.z += headW * uTalkAmp * 0.025;\n" +
            "  }\n" +
            "\n" +
            "  // 4. Head poke recoil\n" +
            "  if (abs(uHeadSnap) > 0.001) {\n" +
            "    float a = uHeadSnap * 0.42;\n" +
            "    vec2 hp = p.yz - vec2(1.26, 0.0);\n" +
            "    float ca = cos(a), sa = sin(a);\n" +
            "    p.yz = mix(p.yz, vec2(1.26, 0.0) + vec2(hp.x*ca - hp.y*sa, hp.x*sa + hp.y*ca), headW);\n" +
            "    p.y -= headW * abs(uHeadSnap) * 0.035;\n" +
            "  }\n" +
            "\n" +
            "  // 5. Belly poke indentation & bulge\n" +
            "  p.z -= bellyW * uBellyPush * 0.14;\n" +
            "  p.x += sign(p.x) * bellyW * uBellyPush * 0.04;\n" +
            "\n" +
            "  // 6. Foot poke kicks\n" +
            "  p.y += footLW * uFootLeft * 0.16;\n" +
            "  p.z += footLW * uFootLeft * 0.12;\n" +
            "  p.y += footRW * uFootRight * 0.16;\n" +
            "  p.z += footRW * uFootRight * 0.12;\n" +
            "\n" +
            "  // 7. Fart squat / Scratch lunge / Happy stroke sway\n" +
            "  p.y *= (1.0 - uSquat * 0.10);\n" +
            "  p.xz *= (1.0 + uSquat * 0.06 * smoothstep(0.2, 1.0, h));\n" +
            "  p.z += uLeanZ * smoothstep(0.25, 1.65, h);\n" +
            "  p.x += uHappySway * 0.065 * smoothstep(0.3, 1.75, h);\n" +
            "\n" +
            "  vec4 worldPos = uModel * vec4(p, 1.0);\n" +
            "  vWorldPos = worldPos.xyz;\n" +
            "  vWorldNorm = normalize(mat3(uModel) * n);\n" +
            "  vHeight = aPos.y;\n" +
            "  gl_Position = uViewProj * worldPos;\n" +
            "}\n";

    private static final String HERO_FRAG =
            "#version 300 es\n" +
            "precision mediump float;\n" +
            "in vec3 vWorldPos;\n" +
            "in vec3 vWorldNorm;\n" +
            "in float vHeight;\n" +
            "uniform vec3 uCamPos;\n" +
            "uniform vec3 uTint;\n" +
            "out vec4 fragColor;\n" +
            "void main() {\n" +
            "  vec3 N = normalize(vWorldNorm);\n" +
            "  vec3 V = normalize(uCamPos - vWorldPos);\n" +
            "\n" +
            "  // Sculpted warm clay/bronze studio palette with subtle vertical richness\n" +
            "  vec3 baseLower = vec3(0.76, 0.62, 0.50);\n" +
            "  vec3 baseUpper = vec3(0.93, 0.78, 0.64);\n" +
            "  vec3 albedo = mix(baseLower, baseUpper, smoothstep(0.15, 1.55, vHeight)) * uTint;\n" +
            "\n" +
            "  // 3-point studio lighting\n" +
            "  vec3 keyDir = normalize(vec3(0.55, 0.80, 0.90));\n" +
            "  vec3 fillDir = normalize(vec3(-0.75, 0.35, 0.50));\n" +
            "  vec3 rimDir = normalize(vec3(0.0, 0.55, -0.85));\n" +
            "\n" +
            "  float keyDiff = max(dot(N, keyDir), 0.0);\n" +
            "  float fillDiff = max(dot(N, fillDir), 0.0);\n" +
            "  float hemi = 0.5 + 0.5 * N.y;\n" +
            "  vec3 ambient = mix(vec3(0.16, 0.12, 0.11), vec3(0.26, 0.25, 0.30), hemi);\n" +
            "\n" +
            "  vec3 H = normalize(keyDir + V);\n" +
            "  float spec = pow(max(dot(N, H), 0.0), 28.0) * 0.22;\n" +
            "  float fresnel = pow(1.0 - max(dot(N, V), 0.0), 2.6);\n" +
            "  float rimBack = max(dot(N, rimDir), 0.0) * 0.35 + 0.25;\n" +
            "\n" +
            "  vec3 lit = albedo * (ambient + keyDiff * vec3(1.05, 0.96, 0.88) * 0.88 + fillDiff * vec3(0.45, 0.55, 0.78) * 0.42);\n" +
            "  lit += vec3(1.0, 0.93, 0.84) * spec;\n" +
            "  lit += vec3(0.98, 0.68, 0.34) * fresnel * rimBack;\n" +
            "  // Subtle ground contact occlusion\n" +
            "  lit *= mix(0.65, 1.0, smoothstep(0.0, 0.25, vHeight));\n" +
            "\n" +
            "  // Gamma tone lift\n" +
            "  lit = lit / (lit + vec3(0.22));\n" +
            "  lit = pow(clamp(lit, 0.0, 1.0), vec3(1.0 / 1.12));\n" +
            "  fragColor = vec4(lit, 1.0);\n" +
            "}\n";

    private final Context context;
    private final ReadyListener readyListener;

    private int bgProgram;
    private int bgVao;
    private int bgVbo;

    private int heroProgram;
    private ChaiWalaMesh mesh;

    private int uViewProjLoc;
    private int uModelLoc;
    private int uTimeLoc;
    private int uTalkAmpLoc;
    private int uListenAmtLoc;
    private int uHeadSnapLoc;
    private int uBellyPushLoc;
    private int uFootLeftLoc;
    private int uFootRightLoc;
    private int uSquatLoc;
    private int uLeanZLoc;
    private int uHappySwayLoc;
    private int uCamPosLoc;
    private int uTintLoc;

    private final float[] projMatrix = new float[16];
    private final float[] viewMatrix = new float[16];
    private final float[] viewProjMatrix = new float[16];
    private final float[] modelMatrix = new float[16];

    private final long startMs = SystemClock.uptimeMillis();
    private boolean firstFrameSignaled = false;

    private volatile HeroAction currentAction = HeroAction.IDLE;
    private volatile long actionStartMs = 0L;
    private volatile long actionDurationMs = 0L;
    private volatile float liveTalkAmp = 0f;
    private float smoothTalkAmp = 0f;
    private float smoothListen = 0f;

    public ChaiWalaRenderer(Context context, ReadyListener readyListener) {
        this.context = context.getApplicationContext();
        this.readyListener = readyListener;
    }

    public void triggerAction(HeroAction action, long durationMs) {
        this.currentAction = action;
        this.actionStartMs = SystemClock.uptimeMillis();
        this.actionDurationMs = Math.max(durationMs, 350L);
    }

    public void setTalkAmplitude(float amp) {
        this.liveTalkAmp = Math.max(0f, Math.min(1f, amp));
    }

    public HeroAction getCurrentAction() {
        return currentAction;
    }

    @Override
    public void onSurfaceCreated(GL10 gl, EGLConfig config) {
        GLES30.glClearColor(0.09f, 0.12f, 0.22f, 1.0f);
        GLES30.glEnable(GLES30.GL_DEPTH_TEST);
        GLES30.glEnable(GLES30.GL_CULL_FACE);
        GLES30.glCullFace(GLES30.GL_BACK);

        setupBackground();
        setupHeroProgram();
        try {
            mesh = ChaiWalaMesh.loadFromAsset(context, "models/chai_wala.thmesh");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        GLES30.glViewport(0, 0, width, height);
        float aspect = (float) width / Math.max(1, height);
        Matrix.perspectiveM(projMatrix, 0, 36.0f, aspect, 0.5f, 20.0f);
        Matrix.setLookAtM(viewMatrix, 0,
                0.0f, 0.98f, 3.65f,
                0.0f, 0.91f, 0.0f,
                0.0f, 1.0f, 0.0f);
        Matrix.multiplyMM(viewProjMatrix, 0, projMatrix, 0, viewMatrix, 0);
    }

    @Override
    public void onDrawFrame(GL10 gl) {
        GLES30.glClear(GLES30.GL_COLOR_BUFFER_BIT | GLES30.GL_DEPTH_BUFFER_BIT);

        // 1. Studio background + contact shadow
        GLES30.glDisable(GLES30.GL_DEPTH_TEST);
        GLES30.glUseProgram(bgProgram);
        GLES30.glBindVertexArray(bgVao);
        GLES30.glDrawArrays(GLES30.GL_TRIANGLE_STRIP, 0, 4);
        GLES30.glBindVertexArray(0);
        GLES30.glEnable(GLES30.GL_DEPTH_TEST);

        if (mesh == null) return;

        long now = SystemClock.uptimeMillis();
        float timeSec = (now - startMs) / 1000.0f;

        HeroAction act = currentAction;
        float progress = 0f;
        if (act != HeroAction.IDLE && act != HeroAction.LISTEN && act != HeroAction.TALK) {
            long elapsed = now - actionStartMs;
            if (elapsed >= actionDurationMs) {
                currentAction = HeroAction.IDLE;
                act = HeroAction.IDLE;
            } else {
                progress = elapsed / (float) actionDurationMs;
            }
        }

        // Smooth interpolation for listen & talk
        float targetListen = (act == HeroAction.LISTEN) ? 1.0f : 0.0f;
        smoothListen += (targetListen - smoothListen) * 0.18f;
        float targetTalk = (act == HeroAction.TALK) ? liveTalkAmp : 0.0f;
        smoothTalkAmp += (targetTalk - smoothTalkAmp) * 0.35f;

        float headSnap = 0f, bellyPush = 0f, footL = 0f, footR = 0f;
        float squat = 0f, leanZ = 0f, happySway = 0f;
        float bodyRotY = 0f, bodyRotX = 0f, bodyTransY = 0f;
        float tintR = 1.0f, tintG = 1.0f, tintB = 1.0f;

        switch (act) {
            case POKE_HEAD: {
                float env = (float) Math.sin(progress * Math.PI);
                headSnap = (float) (Math.sin(progress * Math.PI * 3.0) * (1.0 - progress) * 1.15 + env * 0.35);
                break;
            }
            case KNOCKOUT: {
                float env = (float) Math.sin(progress * Math.PI);
                if (progress < 0.25f) {
                    float t = progress / 0.25f;
                    bodyRotX = -32.0f * t;
                    bodyRotY = 360.0f * t;
                } else if (progress < 0.80f) {
                    float wob = (float) Math.sin((progress - 0.25f) * 20.0f) * 8.0f;
                    bodyRotX = -30.0f + wob * 0.4f;
                    bodyRotY = wob;
                } else {
                    float t = (1.0f - progress) / 0.20f;
                    bodyRotX = -30.0f * t;
                }
                headSnap = -0.35f * env;
                break;
            }
            case POKE_BELLY: {
                bellyPush = (float) (Math.sin(progress * Math.PI * 3.5) * (1.0 - progress * 0.7));
                squat = 0.25f * (float) Math.sin(progress * Math.PI);
                break;
            }
            case POKE_LEFT_FOOT: {
                float env = (float) Math.sin(progress * Math.PI);
                footL = (float) Math.abs(Math.sin(progress * Math.PI * 3.0)) * env;
                bodyTransY = 0.05f * footL;
                bodyRotY = 8.0f * env;
                break;
            }
            case POKE_RIGHT_FOOT: {
                float env = (float) Math.sin(progress * Math.PI);
                footR = (float) Math.abs(Math.sin(progress * Math.PI * 3.0)) * env;
                bodyTransY = 0.05f * footR;
                bodyRotY = -8.0f * env;
                break;
            }
            case POKE_SIDE: {
                bodyRotY = (float) Math.sin(progress * Math.PI * 3.0) * 18.0f * (1.0f - progress);
                break;
            }
            case STROKE: {
                float env = (float) Math.sin(progress * Math.PI);
                happySway = (float) Math.sin(progress * Math.PI * 4.0) * env;
                headSnap = -0.15f * env;
                break;
            }
            case FART: {
                float env = (float) Math.sin(progress * Math.PI);
                squat = 0.9f * env;
                bodyRotY = (float) Math.sin(progress * Math.PI * 4.0) * 7.0f * env;
                tintR = 1.0f - 0.12f * env;
                tintG = 1.0f + 0.05f * env;
                tintB = 1.0f - 0.15f * env;
                break;
            }
            case SCRATCH: {
                if (progress < 0.35f) {
                    float t = progress / 0.35f;
                    leanZ = 0.36f * t;
                    bodyTransY = 0.05f * t;
                } else {
                    float t = 1.0f - (progress - 0.35f) / 0.65f;
                    leanZ = 0.36f * t;
                    bodyRotY = (float) Math.sin(progress * 26.0f) * 12.0f * t;
                }
                break;
            }
            case CHILLI: {
                float env = (float) Math.sin(progress * Math.PI);
                float chew = (float) Math.abs(Math.sin(progress * Math.PI * 8.0));
                smoothTalkAmp = Math.max(smoothTalkAmp, chew * 0.85f);
                headSnap = (progress > 0.38f) ? (float) Math.sin((progress - 0.38f) * 28.0f) * 0.7f * env : 0f;
                if (progress > 0.38f) {
                    tintR = 1.15f;
                    tintG = 0.72f;
                    tintB = 0.65f;
                }
                break;
            }
            case ICE_CREAM: {
                float env = (float) Math.sin(progress * Math.PI);
                float chew = (float) Math.abs(Math.sin(progress * Math.PI * 7.0));
                smoothTalkAmp = Math.max(smoothTalkAmp, chew * 0.65f);
                if (progress > 0.45f) {
                    bodyRotY = (float) Math.sin(progress * 38.0f) * 6.0f * env;
                    tintR = 0.85f;
                    tintG = 0.96f;
                    tintB = 1.15f;
                }
                break;
            }
            case CAKE:
            case SANDWICH:
            case MILK:
            case WATERMELON: {
                float env = (float) Math.sin(progress * Math.PI);
                float chew = (float) Math.abs(Math.sin(progress * Math.PI * 7.0));
                smoothTalkAmp = Math.max(smoothTalkAmp, chew * 0.75f * env);
                happySway = (float) Math.sin(progress * Math.PI * 2.0) * 0.35f * env;
                break;
            }
            case YAWN: {
                float env = (float) Math.sin(progress * Math.PI);
                smoothTalkAmp = Math.max(smoothTalkAmp, env * 0.95f);
                headSnap = -0.28f * env;
                break;
            }
            case HUNGRY: {
                float env = (float) Math.sin(progress * Math.PI);
                bellyPush = -0.35f * env;
                headSnap = -0.20f * env;
                break;
            }
            default:
                break;
        }

        Matrix.setIdentityM(modelMatrix, 0);
        Matrix.translateM(modelMatrix, 0, 0f, bodyTransY, 0f);
        Matrix.rotateM(modelMatrix, 0, bodyRotY, 0f, 1f, 0f);
        if (Math.abs(bodyRotX) > 0.01f) {
            Matrix.translateM(modelMatrix, 0, 0f, 0.35f, 0f);
            Matrix.rotateM(modelMatrix, 0, bodyRotX, 1f, 0f, 0f);
            Matrix.translateM(modelMatrix, 0, 0f, -0.35f, 0f);
        }

        GLES30.glUseProgram(heroProgram);
        GLES30.glUniformMatrix4fv(uViewProjLoc, 1, false, viewProjMatrix, 0);
        GLES30.glUniformMatrix4fv(uModelLoc, 1, false, modelMatrix, 0);
        GLES30.glUniform1f(uTimeLoc, timeSec);
        GLES30.glUniform1f(uTalkAmpLoc, smoothTalkAmp);
        GLES30.glUniform1f(uListenAmtLoc, smoothListen);
        GLES30.glUniform1f(uHeadSnapLoc, headSnap);
        GLES30.glUniform1f(uBellyPushLoc, bellyPush);
        GLES30.glUniform1f(uFootLeftLoc, footL);
        GLES30.glUniform1f(uFootRightLoc, footR);
        GLES30.glUniform1f(uSquatLoc, squat);
        GLES30.glUniform1f(uLeanZLoc, leanZ);
        GLES30.glUniform1f(uHappySwayLoc, happySway);
        GLES30.glUniform3f(uCamPosLoc, 0.0f, 0.98f, 3.65f);
        GLES30.glUniform3f(uTintLoc, tintR, tintG, tintB);

        mesh.draw();

        if (!firstFrameSignaled) {
            firstFrameSignaled = true;
            if (readyListener != null) {
                readyListener.onSceneReady();
            }
        }
    }

    private void setupBackground() {
        bgProgram = compileProgram(BG_VERT, BG_FRAG);
        float[] quad = {-1f, -1f, 1f, -1f, -1f, 1f, 1f, 1f};
        FloatBuffer fb = ByteBuffer.allocateDirect(quad.length * 4)
                .order(ByteOrder.LITTLE_ENDIAN).asFloatBuffer();
        fb.put(quad).position(0);

        int[] vaos = new int[1];
        int[] vbos = new int[1];
        GLES30.glGenVertexArrays(1, vaos, 0);
        GLES30.glGenBuffers(1, vbos, 0);
        bgVao = vaos[0];
        bgVbo = vbos[0];

        GLES30.glBindVertexArray(bgVao);
        GLES30.glBindBuffer(GLES30.GL_ARRAY_BUFFER, bgVbo);
        GLES30.glBufferData(GLES30.GL_ARRAY_BUFFER, quad.length * 4, fb, GLES30.GL_STATIC_DRAW);
        GLES30.glEnableVertexAttribArray(0);
        GLES30.glVertexAttribPointer(0, 2, GLES30.GL_FLOAT, false, 8, 0);
        GLES30.glBindVertexArray(0);
    }

    private void setupHeroProgram() {
        heroProgram = compileProgram(HERO_VERT, HERO_FRAG);
        uViewProjLoc = GLES30.glGetUniformLocation(heroProgram, "uViewProj");
        uModelLoc = GLES30.glGetUniformLocation(heroProgram, "uModel");
        uTimeLoc = GLES30.glGetUniformLocation(heroProgram, "uTime");
        uTalkAmpLoc = GLES30.glGetUniformLocation(heroProgram, "uTalkAmp");
        uListenAmtLoc = GLES30.glGetUniformLocation(heroProgram, "uListenAmt");
        uHeadSnapLoc = GLES30.glGetUniformLocation(heroProgram, "uHeadSnap");
        uBellyPushLoc = GLES30.glGetUniformLocation(heroProgram, "uBellyPush");
        uFootLeftLoc = GLES30.glGetUniformLocation(heroProgram, "uFootLeft");
        uFootRightLoc = GLES30.glGetUniformLocation(heroProgram, "uFootRight");
        uSquatLoc = GLES30.glGetUniformLocation(heroProgram, "uSquat");
        uLeanZLoc = GLES30.glGetUniformLocation(heroProgram, "uLeanZ");
        uHappySwayLoc = GLES30.glGetUniformLocation(heroProgram, "uHappySway");
        uCamPosLoc = GLES30.glGetUniformLocation(heroProgram, "uCamPos");
        uTintLoc = GLES30.glGetUniformLocation(heroProgram, "uTint");
    }

    private static int compileProgram(String vSrc, String fSrc) {
        int vs = compileShader(GLES30.GL_VERTEX_SHADER, vSrc);
        int fs = compileShader(GLES30.GL_FRAGMENT_SHADER, fSrc);
        int prog = GLES30.glCreateProgram();
        GLES30.glAttachShader(prog, vs);
        GLES30.glAttachShader(prog, fs);
        GLES30.glLinkProgram(prog);
        GLES30.glDeleteShader(vs);
        GLES30.glDeleteShader(fs);
        return prog;
    }

    private static int compileShader(int type, String src) {
        int sh = GLES30.glCreateShader(type);
        GLES30.glShaderSource(sh, src);
        GLES30.glCompileShader(sh);
        int[] ok = new int[1];
        GLES30.glGetShaderiv(sh, GLES30.GL_COMPILE_STATUS, ok, 0);
        if (ok[0] == 0) {
            String err = GLES30.glGetShaderInfoLog(sh);
            GLES30.glDeleteShader(sh);
            throw new RuntimeException("GLSL compile error: " + err);
        }
        return sh;
    }
}
