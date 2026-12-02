package net.Alterated.mods.NatImm.registries.registry.block.wood;

import net.minecraft.world.level.block.RotatedPillarBlock;

public class FlammableRotatedWoodBlock extends RotatedPillarBlock {
    private final int flammability;
    private final int spreadSpeed;

    public FlammableRotatedWoodBlock(int flammability, int spreadSpeed, Properties properties) {
        super(properties);

        this.flammability = flammability;
        this.spreadSpeed = spreadSpeed;
    }

    public int getFlammability() {
        return flammability;
    }

    public int getSpreadSpeed() {
        return spreadSpeed;
    }
}
