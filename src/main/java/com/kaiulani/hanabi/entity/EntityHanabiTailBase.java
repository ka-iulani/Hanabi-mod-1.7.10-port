package com.kaiulani.hanabi.entity;

import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public abstract class EntityHanabiTailBase extends Entity
{
	protected int entityAge, entityMaxAge, particleColor;
	protected float entityGravity, hanabiParticleScale;

	public EntityHanabiTailBase(World p_i1582_1_, double p_i1582_2_, double p_i1582_4_, double p_i1582_6_, double p_i1582_8_, double p_i1582_10_, double p_i1582_12_)
	{
		super(p_i1582_1_);
		setSize(0.2f,0.2f);
		setPosition(p_i1582_2_, p_i1582_4_, p_i1582_6_);
		prevPosX = posX;
		prevPosY = posY;
		prevPosZ = posZ;
		motionX = p_i1582_8_;
		motionY = p_i1582_10_;
		motionZ = p_i1582_12_;
		entityMaxAge = 10;
		entityAge = 0;
		noClip = true;
		entityGravity = 0.2f;
	}

	@Override
	protected void entityInit() { }

	public void onUpdate()
	{
		prevPosX = posX;
		prevPosY = posY;
		prevPosZ = posZ;
		tail(worldObj, posX, posY, posZ, motionX, motionY, motionZ);
		if (entityAge++ >= entityMaxAge)
		{
			setDead();
		}
		motionY -= 0.04 * entityGravity;
		moveEntity(motionX, motionY, motionZ);
		motionX *= 0.98;
		motionY *= 0.98;
		motionZ *= 0.98;
	}

	public abstract void tail(World p1, double p2, double p3, double p4, double p5, double p6, double p7);

	public void setGravity(final float par1)
	{
		entityGravity = par1;
	}

	public void setMaxAge(final int par1)
	{
		entityMaxAge = par1;
	}

	public int getMaxAge()
	{
		return entityMaxAge;
	}
}
