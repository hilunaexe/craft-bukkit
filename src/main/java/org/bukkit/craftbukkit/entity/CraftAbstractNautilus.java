package org.bukkit.craftbukkit.entity;

import org.bukkit.craftbukkit.CraftServer;
import org.bukkit.entity.AbstractNautilus;

public abstract class CraftAbstractNautilus extends CraftTameableAnimal implements AbstractNautilus {

    public CraftAbstractNautilus(CraftServer server, net.minecraft.world.entity.animal.nautilus.AbstractNautilus entity) {
        super(server, entity);
    }
}
