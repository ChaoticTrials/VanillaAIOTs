package de.melanx.vanillaaiots.compat;

import net.minecraft.world.item.ToolMaterial;
import net.neoforged.bus.api.Event;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class RegisterTiersEvent extends Event {

    private final Map<String, Map<String, ToolMaterial>> tiersByModid = new HashMap<>();

    /**
     * Used to create the entries for easily creating own aiots.
     *
     * @param modid           The mod id of the mod which is required to use the aiot
     * @param tiersToRegister A map with a {@link String} which defines the material and a {@link Supplier} with a tool tier for the aiot
     */
    public void add(String modid, Map<String, ToolMaterial> tiersToRegister) {
        this.tiersByModid.put(modid, Map.copyOf(tiersToRegister));
    }

    protected Map<String, Map<String, ToolMaterial>> getTiersByModid() {
        return Map.copyOf(this.tiersByModid);
    }
}
