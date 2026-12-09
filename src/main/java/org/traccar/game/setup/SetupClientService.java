package org.traccar.game.setup;

import jakarta.inject.Inject;
import org.traccar.BaseProtocol;
import org.traccar.config.Config;
import org.traccar.config.Keys;
import org.traccar.game.view.TrackingSetupView;
import org.traccar.helper.WebHelper;
import org.traccar.protocol.OsmAndProtocol;

import java.net.URI;

public class SetupClientService {

    private static final String PROTOCOL = BaseProtocol.nameFromClass(OsmAndProtocol.class);

    private final Config config;

    @Inject
    public SetupClientService(Config config) {
        this.config = config;
    }

    public TrackingSetupView buildTrackingSetup(String deviceIdentifier) {
        if (deviceIdentifier == null || deviceIdentifier.isBlank()) {
            return null;
        }

        var setup = new TrackingSetupView();
        setup.setServerUrl(getClientServerUrl());
        setup.setDeviceId(deviceIdentifier);
        return setup;
    }

    public String getClientServerUrl() {
        URI webUri = URI.create(WebHelper.retrieveWebUrl(config));
        String scheme = config.getBoolean(Keys.PROTOCOL_SSL.withPrefix(PROTOCOL)) ? "https" : "http";
        int port = config.getInteger(Keys.PROTOCOL_PORT.withPrefix(PROTOCOL));
        return URI.create(scheme + "://" + webUri.getHost() + ":" + port + "/").toString();
    }

}
