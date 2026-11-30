package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiSenrinChild extends EntityHanabiBase
{
	protected int color;

	public EntityHanabiSenrinChild(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiSenrinChild(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiSenrinChild(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
	}

	public EntityHanabiSenrinChild(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_, double p_i1778_8_, double p_i1778_10_, double p_i1778_12_)
	{
		super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
		motionX = p_i1778_8_;
		motionY = p_i1778_10_;
		motionZ = p_i1778_12_;
	}

	@Override
	protected void nobori() { }

	@Override
	protected void explode()
	{
		ClientProxy.playClientSound(this, "random.explode", 2f);
		Hanabi.proxy.generateHanabiSenrinChildParticles(this, color);
	}
}
