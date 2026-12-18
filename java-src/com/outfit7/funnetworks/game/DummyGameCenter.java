package com.outfit7.funnetworks.game;

/* JADX INFO: loaded from: classes2.dex */
public class DummyGameCenter implements GameCenter {
    @Override // com.outfit7.funnetworks.game.GameCenter
    public void unlockAchievement(int resId) {
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void incrementAchievement(int resId, int steps, float percent) {
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void setAchievementSteps(int resId, int steps, float percent) {
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void submitScore(int resId, long score, long altscore) {
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void getScore(String id, GameCenter.GameCenterCallback callback) {
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean openAchievements() {
        return false;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean openLeaderboards(String id) {
        return false;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean isConnected() {
        return false;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public String getPlayerId() {
        return null;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public boolean signIn() {
        return false;
    }

    @Override // com.outfit7.funnetworks.game.GameCenter
    public void signOut() {
    }
}
