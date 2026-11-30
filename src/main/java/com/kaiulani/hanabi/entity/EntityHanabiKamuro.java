package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiKamuro extends EntityHanabiBase
{
	protected int color;

	public EntityHanabiKamuro(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiKamuro(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiKamuro(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
	}

	@Override
	protected void nobori()
	{
		Hanabi.proxy.generateHanabiNoboriExtraParametersParticles(this, 16777198);
	}

	@Override
	protected void explode()
	{
		ClientProxy.playClientSound(this, "random.explode", 2f);
		if (worldObj.rand.nextInt(2) == 0)
		{
			color = 16766720;
		}
		else
		{
			color = 12632256;
		}
		Hanabi.proxy.generateHanabiKamuroParticles(this, color);
	}
}