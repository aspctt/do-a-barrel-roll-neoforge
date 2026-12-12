package nl.enjarai.doabarrelroll;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
//? if >=1.21.11 {
/*import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.client.gui.components.debug.DebugScreenProfile;
import nl.enjarai.doabarrelroll.render.RollDebugEntry;
*///?}
//? if >=1.21.11 && <26.4
//import net.neoforged.neoforge.client.event.RegisterDebugEntriesEvent;
//? if >=26.4 {
/*import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.client.event.AppendDebugScreenProfilesEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
*///?}

public class ModBusEventsClient {
    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        // A modded category has to be declared from 1.21.11 on, where it is an id rather than a
        // translation key. Earlier versions take the key straight off the binding.
        //? if >=1.21.11 {
        /*event.registerCategory(ModKeybindings.CATEGORY);
        event.registerCategory(ModKeybindings.MOVEMENT_CATEGORY);
        *///?}
        ModKeybindings.ALL.forEach(event::register);
    }

    // The roll readout on the debug screen. Up to 1.21.10 it is appended to the vanilla facing
    // line from the game bus instead, in ModEventsClient. 26.4 made the entries a registry, so there
    // the entry is registered like any other object and only its place in the profile has an event.
    //? if >=1.21.11 && <26.4 {
    /*@SubscribeEvent
    public static void registerDebugEntries(RegisterDebugEntriesEvent event) {
        var id = DoABarrelRoll.id("roll");
        event.register(id, new RollDebugEntry());
        event.includeInProfile(id, DebugScreenProfile.DEFAULT, DebugScreenEntryStatus.IN_OVERLAY);
    }
    *///?}
    //? if >=26.4 {
    /*@SubscribeEvent
    public static void registerDebugEntry(RegisterEvent event) {
        event.register(ClientRegistries.DEBUG_SCREEN_ENTRY, DoABarrelRoll.id("roll"), RollDebugEntry::new);
    }

    @SubscribeEvent
    public static void includeDebugEntryInProfile(AppendDebugScreenProfilesEvent event) {
        var key = ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, DoABarrelRoll.id("roll"));
        event.includeInProfile(key, DebugScreenProfile.DEFAULT, DebugScreenEntryStatus.IN_OVERLAY);
    }
    *///?}
}
