package com.frozenara.sleepnotifier;

import com.hypixel.hytale.builtin.beds.sleep.systems.world.CanSleepInWorld;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.system.DelayedSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.event.events.player.PlayerDisconnectEvent;
import com.hypixel.hytale.server.core.event.events.player.PlayerReadyEvent;
import com.hypixel.hytale.server.core.modules.time.WorldTimeResource;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.universe.world.PlayerUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;
import org.checkerframework.checker.nullness.compatqual.NonNullDecl;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;

public class SleepNotifier extends JavaPlugin {

    public static SleepNotifier INSTANCE = null;

    public SleepNotifier(@NonNullDecl JavaPluginInit init) {
        super(init);
        INSTANCE = this;
    }


    @Override
    protected void setup()
    {
        this.getEntityStoreRegistry().registerSystem(new SleepingTimeAnnouncer());
    }

    public static SleepNotifier getInstance() {
        return INSTANCE;
    }
}
