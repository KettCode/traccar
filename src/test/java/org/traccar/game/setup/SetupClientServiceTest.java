package org.traccar.game.setup;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.traccar.config.Config;
import org.traccar.config.Keys;
import org.traccar.game.view.TrackingSetupView;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class SetupClientServiceTest {

    @Test
    public void testBuildsTrackingConnectionWithoutClientDefaults() {
        Config config = new Config();
        config.setString(Keys.WEB_URL, "https://manager.example/");
        config.setString(Keys.PROTOCOL_SSL.withPrefix("osmand"), "true");
        config.setString(Keys.PROTOCOL_PORT.withPrefix("osmand"), "5055");
        SetupClientService service = new SetupClientService(config);

        TrackingSetupView setup = service.buildTrackingSetup("phone-123");

        assertEquals("https://manager.example:5055/", setup.getServerUrl());
        assertEquals("phone-123", setup.getDeviceId());
    }

    @Test
    public void testMissingDeviceDoesNotProduceSetupData() {
        SetupClientService service = new SetupClientService(new Config());

        assertNull(service.buildTrackingSetup(" "));
    }

    @Test
    public void testTrackingSetupContainsOnlyConnectionData() throws Exception {
        var setup = new TrackingSetupView();
        setup.setServerUrl("https://tracker.example:5055/");
        setup.setDeviceId("phone-123");

        var json = new ObjectMapper().readTree(new ObjectMapper().writeValueAsBytes(setup));
        assertEquals("https://tracker.example:5055/", json.path("serverUrl").asText());
        assertEquals("phone-123", json.path("deviceId").asText());
        assertEquals(2, json.size());
    }

}
