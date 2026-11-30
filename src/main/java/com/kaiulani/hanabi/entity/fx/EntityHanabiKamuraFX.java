package com.kaiulani.hanabi.entity.fx;

import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;

public class EntityHanabiKamuraFX extends EntityHanabiFX
{
	public EntityHanabiKamuraFX(World p_i1225_1_, double p_i1225_2_, double p_i1225_4_, double p_i1225_6_, double p_i1225_8_, double p_i1225_10_, double p_i1225_12_)
	{
		super(p_i1225_1_, p_i1225_2_, p_i1225_4_, p_i1225_6_, p_i1225_8_, p_i1225_10_, p_i1225_12_);
	}

	@Override
	public void onUpdate()
	{
		super.onUpdate();
		if ((worldObj.getWorldTime() & 3L) == 0L)
		{
			Hanabi.proxy.generateHanabiKamuraTail(this, particleTailColor);
		}
	}
}
