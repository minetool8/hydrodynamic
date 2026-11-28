package mhz.hydroupgrade.Utils;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class playerDataStorage {
    private static final Map<UUID, Vec3> PlayerVelocity = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<UUID, Double> PlayerLungPressure = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<UUID, Double> PlayerLungPressureVal = new ConcurrentHashMap<>();
    private static final Map<UUID, Integer> cooldowns = new ConcurrentHashMap<>();

    private playerDataStorage() {}

    public static void storePlayerVelocity(Player player) {
        PlayerVelocity.put(player.getUUID(), player.getDeltaMovement());
    }

    public static Vec3 getStoredPlayerVelocity(Player player) {
        Vec3 v = PlayerVelocity.get(player.getUUID());
        return v != null ? v : player.getDeltaMovement();
    }

    public static void storePlayerLungPressure(Player player, Double value) {
        PlayerLungPressure.put(player.getUUID(), value);
    }

    public static Double getStoredPlayerLungPressure(Player player) {
        Double v = PlayerLungPressure.get(player.getUUID());
        if (v != null) return v;
        storePlayerLungPressure(player, player.position().y);
        return player.position().y;
    }

    public static void storePlayerLungPressureVal(Player player, Double value) {
        PlayerLungPressureVal.put(player.getUUID(), value);
    }

    public static Double getStoredPlayerLungPressureVal(Player player) {
        Double v = PlayerLungPressureVal.get(player.getUUID());
        return v != null ? v : 0.0;
    }

    public static boolean canDamage(Player player) {
        Integer cd = cooldowns.get(player.getUUID());
        return cd == null || cd <= 0;
    }

    public static void setCooldown(Player player, int ticks) {
        cooldowns.put(player.getUUID(), ticks);
    }

    public static void tick() {
        for (UUID id : cooldowns.keySet()) {
            cooldowns.put(id, cooldowns.get(id) - 1);
        }
    }

    public static void removePlayer(ServerPlayer player) {
        PlayerVelocity.remove(player.getUUID());
        PlayerLungPressure.remove(player.getUUID());
    }
}
