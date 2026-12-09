package org.traccar.api.resource;

import org.junit.jupiter.api.Test;
import org.traccar.config.Config;
import org.traccar.config.Keys;
import org.traccar.game.GameStorage;
import org.traccar.game.setup.SetupClientService;
import org.traccar.model.Device;
import org.traccar.model.Player;

import java.lang.reflect.Field;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

public class TrackingResourceTest {

    private static final long USER_ID = 5;
    private static final long DEVICE_ID = 11;

    private static class TestTrackingResource extends TrackingResource {
        @Override
        protected long getUserId() {
            return USER_ID;
        }
    }

    private TrackingResource createResource(GameStorage gameStorage) throws ReflectiveOperationException {
        Config config = new Config();
        config.setString(Keys.WEB_URL, "https://manager.example/");
        config.setString(Keys.PROTOCOL_SSL.withPrefix("osmand"), "true");
        config.setString(Keys.PROTOCOL_PORT.withPrefix("osmand"), "5055");

        var resource = new TestTrackingResource();
        setField(resource, "setupClientService", new SetupClientService(config));
        setField(resource, "gameStorage", gameStorage);
        return resource;
    }

    private void setField(Object target, String name, Object value) throws ReflectiveOperationException {
        Field field = TrackingResource.class.getDeclaredField(name);
        field.setAccessible(true);
        field.set(target, value);
    }

    @Test
    public void testReturnsOnlyTheSignedInUsersLinkedDevice() throws Exception {
        GameStorage gameStorage = mock(GameStorage.class);
        Player player = new Player();
        player.setUserId(USER_ID);
        player.setDeviceId(DEVICE_ID);
        Device device = new Device();
        device.setId(DEVICE_ID);
        device.setUniqueId("my-phone");
        when(gameStorage.getPlayerByUser(USER_ID)).thenReturn(player);
        when(gameStorage.getDevice(DEVICE_ID)).thenReturn(device);

        var connection = createResource(gameStorage).getServerUrl();

        assertEquals(Map.of(
                "serverUrl", "https://manager.example:5055/",
                "deviceId", "my-phone"), connection);
        verify(gameStorage).getPlayerByUser(USER_ID);
        verify(gameStorage).getDevice(DEVICE_ID);
        verifyNoMoreInteractions(gameStorage);
    }

    @Test
    public void testReturnsNoDeviceIdWhenUserHasNoLinkedPlayerDevice() throws Exception {
        GameStorage gameStorage = mock(GameStorage.class);
        when(gameStorage.getPlayerByUser(USER_ID)).thenReturn(null);

        var connection = createResource(gameStorage).getServerUrl();

        assertEquals(Map.of("serverUrl", "https://manager.example:5055/"), connection);
        verify(gameStorage).getPlayerByUser(USER_ID);
        verifyNoMoreInteractions(gameStorage);
    }
}
