package com.frozenara.sleepnotifier;

import com.hypixel.hytale.builtin.beds.sleep.systems.world.CanSleepInWorld;
import com.hypixel.hytale.component.Store;
import com.hypixel.hytale.component.system.DelayedSystem;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.universe.world.PlayerUtil;
import com.hypixel.hytale.server.core.universe.world.World;
import com.hypixel.hytale.server.core.universe.world.storage.EntityStore;

import javax.annotation.Nonnull;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class SleepingTimeAnnouncer extends DelayedSystem<EntityStore> {

    // Make sure we don't remind someone twice in one night. Per world.
    private final Map<UUID, Boolean> canSleepMap = new HashMap<>();

    public SleepingTimeAnnouncer() {
        float tick_interval_seconds = 5.0F;
        super(tick_interval_seconds);
    }

    @Override
    public void delayedTick(float dt, int systemIndex, @Nonnull Store<EntityStore> store) {

        World world = store.getExternalData().getWorld();

        // This is what the hytale server does for its bed sleep checks.
        CanSleepInWorld.Result sleepCheck = CanSleepInWorld.check(world);
        boolean canSleepNow = (sleepCheck == CanSleepInWorld.Status.CAN_SLEEP);

        UUID worldId = world.getWorldConfig().getUuid();
        boolean already_reminded = canSleepMap.getOrDefault(worldId, false);

        if (canSleepNow && !already_reminded) {
            PlayerUtil.broadcastMessageToPlayers(null, Message.raw("You can sleep now!"), store);
        }

        canSleepMap.put(worldId, canSleepNow);
    }
}