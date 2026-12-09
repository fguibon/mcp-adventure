package fr.fguibon.adventure.domain.world;

import java.util.List;
import java.util.Optional;

import fr.fguibon.adventure.domain.world.dto.WorldDto;
import fr.fguibon.adventure.domain.world.dto.WorldLocationDto;
import fr.fguibon.adventure.domain.world.dto.WorldNpcDto;
import fr.fguibon.adventure.domain.world.dto.WorldReferenceDto;
import fr.fguibon.adventure.domain.world.exception.LocationUnknownException;
import fr.fguibon.adventure.domain.world.exception.NpcUnknownException;
import org.springframework.stereotype.Service;

/* Responsible for static world information. */
@Service
public class WorldService {

    private final WorldAdapter worldAdapter;

    public WorldService(WorldAdapter worldAdapter) {
        this.worldAdapter = worldAdapter;
    }

    public synchronized WorldDto getWorldMap() {
        return WorldMapper.toWorldDto(worldAdapter.getMap());
    }

    public synchronized WorldLocationDto getLocationInformation(String locationId) throws LocationUnknownException {
        return worldAdapter.getLocation(locationId).map(WorldMapper::toLocationDto).orElseThrow(() ->
                new LocationUnknownException(
                        "Unknown location : " + locationId
                )
        );
    }

    public synchronized List<WorldReferenceDto> getAvailableLocations(String locationId) throws LocationUnknownException {
        Optional<LocationDefinition> location = worldAdapter.getLocation(locationId);
        if(location.isPresent()) {
            return location.get().exits().stream().map(ex -> WorldMapper.toReferenceDto(ex.id(), ex.name())).toList();
        } else {
            throw new LocationUnknownException("Unknown location");
        }

    }

    public synchronized WorldNpcDto getNpcDefinition(String npcId) throws NpcUnknownException {
        return worldAdapter.getNpc(npcId).map(WorldMapper::toNpcDto).orElseThrow(() ->
                new NpcUnknownException(
                        "Unknown npc : " + npcId
                )
        );
    }

}
