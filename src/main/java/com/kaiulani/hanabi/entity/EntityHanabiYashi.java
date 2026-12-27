package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiYashi extends EntityHanabiBase
{
	public int color, color2;

	public EntityHanabiYashi(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiYashi(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiYashi(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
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
		ClientProxy.hanabiExplode(this, "random.explode", 3f);
		color = getRandomColor();
		if (worldObj.rand.nextInt(2) == 0)
		{
			color2 = 0xFFD700;
		}
		else
		{
			color2 = 0xC0C0C0;
		}
		Hanabi.proxy.generateHanabiYashiParticles(this, color, color2);
	}
}