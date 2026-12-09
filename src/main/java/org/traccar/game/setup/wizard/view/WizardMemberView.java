package org.traccar.game.setup.wizard.view;

import org.traccar.game.view.TrackingSetupView;

public class WizardMemberView {

    private long memberId;
    private long playerId;
    private long userId;
    private long deviceId;
    private String userLogin;
    private String userDisplayName;
    private String deviceName;
    private String deviceUniqueId;
    private TrackingSetupView trackingSetup;
    private String displayName;
    private String role;
    private String status;
    private boolean canStartSpeedhunt;
    private boolean canRequestSpeedhuntPing;

    public long getMemberId() {
        return memberId;
    }

    public void setMemberId(long memberId) {
        this.memberId = memberId;
    }

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(long deviceId) {
        this.deviceId = deviceId;
    }

    public String getUserLogin() {
        return userLogin;
    }

    public void setUserLogin(String userLogin) {
        this.userLogin = userLogin;
    }

    public String getUserDisplayName() {
        return userDisplayName;
    }

    public void setUserDisplayName(String userDisplayName) {
        this.userDisplayName = userDisplayName;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public String getDeviceUniqueId() {
        return deviceUniqueId;
    }

    public void setDeviceUniqueId(String deviceUniqueId) {
        this.deviceUniqueId = deviceUniqueId;
    }

    public TrackingSetupView getTrackingSetup() {
        return trackingSetup;
    }

    public void setTrackingSetup(TrackingSetupView trackingSetup) {
        this.trackingSetup = trackingSetup;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean getCanStartSpeedhunt() {
        return canStartSpeedhunt;
    }

    public void setCanStartSpeedhunt(boolean canStartSpeedhunt) {
        this.canStartSpeedhunt = canStartSpeedhunt;
    }

    public boolean getCanRequestSpeedhuntPing() {
        return canRequestSpeedhuntPing;
    }

    public void setCanRequestSpeedhuntPing(boolean canRequestSpeedhuntPing) {
        this.canRequestSpeedhuntPing = canRequestSpeedhuntPing;
    }

}
