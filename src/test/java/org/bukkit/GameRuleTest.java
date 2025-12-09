package org.bukkit;

import static org.junit.jupiter.api.Assertions.*;
import java.util.Map;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.gamerules.GameRules;
import org.bukkit.craftbukkit.CraftWorld;
import org.bukkit.support.environment.VanillaFeature;
import org.junit.jupiter.api.Test;

@VanillaFeature
public class GameRuleTest {

    @Test
    public void testBukkitRules() {
        GameRule<?>[] rules = GameRule.values();

        for (GameRule<?> rule : rules) {
            GameRule<?> registeredRule = GameRule.getByName(rule.getName());
            assertNotNull(registeredRule, "Null GameRule");
            assertEquals(rule, registeredRule, "Invalid GameRule equality");
        }
    }

    @Test
    public void testMinecraftRules() {
        Map<String, net.minecraft.world.level.gamerules.GameRule<?>> minecraftRules = CraftWorld.getGameRulesNMS(new GameRules(FeatureFlags.REGISTRY.allFlags()));

        for (Map.Entry<String, net.minecraft.world.level.gamerules.GameRule<?>> entry : minecraftRules.entrySet()) {
            GameRule<?> bukkitRule = GameRule.getByName(entry.getKey());

            assertNotNull(bukkitRule, "Missing " + entry.getKey());
            assertEquals(bukkitRule.getKey().toString(), entry.getKey(), "Invalid GameRule Name");
        }
    }

    @Test
    public void nullGameRuleName() {
        assertThrows(NullPointerException.class, () -> GameRule.getByName(null));
    }

    @Test
    public void emptyGameRuleName() {
        assertNull(GameRule.getByName(""));
    }

    @Test
    public void incorrectGameRuleName() {
        assertNull(GameRule.getByName("doAnnounceAdvancements"));
        assertNull(GameRule.getByName("sendCommandBlockFeedback"));
    }

    @Test
    public void legacyGameRuleName() {
        assertNotNull(GameRule.getByName("enableCommandBlocks"));
        assertNotNull(GameRule.getByName("commandBlocksEnabled"));
    }

    @Test
    public void modernGameRuleName() {
        assertNotNull(GameRule.getByName("command_blocks_work"));
    }
}
