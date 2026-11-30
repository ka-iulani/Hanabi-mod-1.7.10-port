package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiHirawari extends EntityHanabiBase
{
	protected int color, color2;

	public EntityHanabiHirawari(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiHirawari(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiHirawari(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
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
		color = getRandomColor();
		if (worldObj.rand.nextInt(2) == 0)
		{
			color2 = 16766720;
		}
		else
		{
			color2 = 12632256;
		}
		Hanabi.proxy.generateHanabiHirawariParticles(this, color, color2);
	}

	@Override
	protected int getRandomColor()
	{
		switch (worldObj.rand.nextInt(7) + 1)
		{
		case 1:
			color = 16711680;
			break;
		case 2:
			color = 65280;
			break;
		case 3:
			color = 255;
			break;
		case 4:
			color = 16776960;
			break;
		case 5:
			color = 65535;
			break;
		case 6:
			color = 16711935;
			break;
		default:
			color = 16777215;
		}
		return color;
	}
}