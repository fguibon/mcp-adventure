package fr.fguibon.adventure.domain.world;

import java.util.List;

import fr.fguibon.adventure.domain.world.dto.WorldDefinitionDto;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDefinitionDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import fr.fguibon.adventure.domain.npc.NpcDefinition;
import org.springframework.stereotype.Service;

/* Responsible for static world information. */
@Service
public class WorldService {

    private final WorldAdapter worldAdapter;

    public WorldService(WorldAdapter worldAdapter) {
        this.worldAdapter = worldAdapter;
    }

    public synchronized WorldDefinitionDto getWorldMap() {
        return WorldDefinitionMapper.toDto(worldAdapter.getMap());
    }

    public synchronized WorldLocationDefinitionDto getLocationInformation(String locationId) throws LocationUnknownException {
        return worldAdapter.getLocation(locationId).map(WorldDefinitionMapper::toDto).orElseThrow(() ->
                new LocationUnknownException(
                        "Unknown location : " + locationId
                )
        );
    }

    public synchronized List<ExitDefinition> getAvailableLocations(String locationId) {
        return worldAdapter.getLocation(locationId).get().exits();
    }

    public synchronized NpcDefinition getNpcDefinition(String npcId) throws NpcUnknownException {
        return worldAdapter.getNpc(npcId).orElseThrow(() ->
                new NpcUnknownException(
                        "Unknown npc : " + npcId
                )
        );
    }

}
