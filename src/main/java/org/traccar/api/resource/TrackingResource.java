package org.traccar.api.resource;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.traccar.api.BaseResource;
import org.traccar.game.GameStorage;
import org.traccar.game.setup.SetupClientService;
import org.traccar.model.Device;
import org.traccar.model.Player;
import org.traccar.storage.StorageException;

import java.util.HashMap;
import java.util.Map;

@Path("tracking")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TrackingResource extends BaseResource {

    @Inject
    private SetupClientService setupClientService;

    @Inject
    private GameStorage gameStorage;

    @Path("server-url")
    @GET
    public Map<String, String> getServerUrl() throws StorageException {
        var connection = new HashMap<String, String>();
        connection.put("serverUrl", setupClientService.getClientServerUrl());
        Player player = gameStorage.getPlayerByUser(getUserId());
        if (player != null && player.getDeviceId() != 0) {
            Device device = gameStorage.getDevice(player.getDeviceId());
            if (device != null) {
                connection.put("deviceId", device.getUniqueId());
            }
        }
        return connection;
    }

}
