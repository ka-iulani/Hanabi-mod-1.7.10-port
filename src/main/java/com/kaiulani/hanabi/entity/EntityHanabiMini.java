package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiMini extends EntityThrowable
{
	protected int entityAge, entityMaxAge, particleColor;

	public EntityHanabiMini(World p_i1776_1_)
	{
		super(p_i1776_1_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1776_1_.rand.nextInt(5);
		particleColor = 0xFFFF00;
	}

	public EntityHanabiMini(World p_i1777_1_, EntityLivingBase p_i1777_2_)
	{
		this(p_i1777_1_, p_i1777_2_, 0xFFFF00);
	}

	public EntityHanabiMini(World p_i1778_1_, EntityLivingBase p_i1777_2_, int particleColor)
	{
		super(p_i1778_1_, p_i1777_2_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1778_1_.rand.nextInt(5);
		this.particleColor = particleColor;
	}

	public EntityHanabiMini(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
		entityAge = 0;
		entityMaxAge = 20 + p_i1775_1_.rand.nextInt(5);
		particleColor = 0xFFFF00;
	}

	public EntityHanabiMini(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_, double p_i1778_8_, double p_i1778_10_, double p_i1778_12_)
	{
		this(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_, p_i1778_8_, p_i1778_10_, p_i1778_12_, 0xFFFF00);
	}

	public EntityHanabiMini(World p_i1778_1_, double p_i1778_2_, double p_i1778_4_, double p_i1778_6_, double p_i1778_8_, double p_i1778_10_, double p_i1778_12_, int p_i1778_14_)
	{
		super(p_i1778_1_, p_i1778_2_, p_i1778_4_, p_i1778_6_);
		entityAge = 0;
		entityMaxAge = 10 + p_i1778_1_.rand.nextInt(2);
		motionX = p_i1778_8_;
		motionY = p_i1778_10_;
		motionZ = p_i1778_12_;
		particleColor = p_i1778_14_;
	}

	public void onUpdate()
	{
		super.onUpdate();
		if (entityAge++ == entityMaxAge && worldObj.isRemote)
		{
			explode();
			setDead();
		}
	}

	private void explode()
	{
		ClientProxy.hanabiExplode(this, "random.eat", 4f);
		Hanabi.proxy.generateMiniHanabiParticles(this, particleColor);
	}

	@Override
	protected void onImpact(MovingObjectPosition p_70184_1_)
	{
		if(worldObj.isRemote)
		{
			explode();
			setDead();
		}
	}
}
