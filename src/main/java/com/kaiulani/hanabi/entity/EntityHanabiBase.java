package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

public abstract class EntityHanabiBase extends EntityThrowable
{
	protected int entityMaxAge, entityAge;

	public EntityHanabiBase(World p_i1773_1_)
	{
		super(p_i1773_1_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1773_1_.rand.nextInt(10);
	}

	public EntityHanabiBase(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1774_1_.rand.nextInt(10);
	}

	public EntityHanabiBase(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1775_1_.rand.nextInt(10);
	}

	public EntityHanabiBase setMaxAge(int entityMaxAge)
	{
		this.entityMaxAge = entityMaxAge;
		return this;
	}

	public void onUpdate()
	{
		super.onUpdate();
		if(worldObj.isRemote)
		{
			nobori();

			if (entityAge++ == entityMaxAge)
			{
				explode();
				setDead();
			}
		}
	}

	protected abstract void nobori();

	protected abstract void explode();

	@Override
	protected void onImpact(MovingObjectPosition p_70184_1_)
	{
		if(worldObj.isRemote)
		{
			explode();
			setDead();
		}
	}

	protected int getRandomColor()
	{
		int color = 0;
		switch (worldObj.rand.nextInt(7) + 1)
		{
		case 1:
			color = 0x0000FF;
			break;
		case 2:
			color = 0x00FF00;
			break;
		case 3:
			color = 0x00FFFF;
			break;
		case 4:
			color = 0xFF0000;
			break;
		case 5:
			color = 0xFF00FF;
			break;
		case 6:
			color = 0xFFFF00;
			break;
		case 7:
			color = 0xFFFFFF;
			break;
		}
		return color;
	}
}