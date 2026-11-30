package com.kaiulani.hanabi.entity.fx;

import net.minecraft.world.World;

public class EntityHanabiNoboriFX extends EntityHanabiBaseFX
{
	public EntityHanabiNoboriFX(World p_i1225_1_, double p_i1225_2_, double p_i1225_4_, double p_i1225_6_, double p_i1225_8_, double p_i1225_10_, double p_i1225_12_)
	{
		super(p_i1225_1_, p_i1225_2_, p_i1225_4_, p_i1225_6_, p_i1225_8_, p_i1225_10_, p_i1225_12_);
		particleMaxAge = 10;
		setParticleTextureIndex(2);
		motionX = p_i1225_8_ * 0.5;
		motionY = p_i1225_10_ * 0.5;
		motionZ = p_i1225_12_ * 0.5;
		setColor(16777198);
	}
}
