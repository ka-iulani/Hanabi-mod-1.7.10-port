package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiRing extends EntityHanabiBase
{
	protected int color, color2;

	public EntityHanabiRing(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiRing(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiRing(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
	}

	@Override
	protected void nobori()
	{
		Hanabi.proxy.generateHanabiNoboriExtraParametersParticles(this, 0xFFFFEE);
	}

	@Override
	protected void explode()
	{
		ClientProxy.hanabiExplode(this, "random.explode", 2f);
		color = color2 = getRandomColor();
		Hanabi.proxy.generateHanabiRingParticles(this, color, color2);
	}
}