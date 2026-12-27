package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabiSenrin extends EntityHanabiBase
{
	public int color;

	public EntityHanabiSenrin(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabiSenrin(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabiSenrin(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
	}


	@Override
	protected void nobori()
	{
		Hanabi.proxy.generateHanabiSenrinNoboriParticles(this);
	}

	@Override
	protected void explode()
	{
		ClientProxy.hanabiExplode(this, "random.explode", 8f);

		double phi1, phi2;
		double radius = 0.2;

		for (int i = 0; i < 5; i++)
		{
			phi1 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			EntityHanabiSenrinChild entityHanabiSenrinChild = new EntityHanabiSenrinChild(worldObj, posX, posY, posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiSenrinChild.color = getRandomColor();
			worldObj.spawnEntityInWorld(entityHanabiSenrinChild);
		}

		radius = 0.4;

		for (int i = 0; i < 10; i++)
		{
			phi1 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			EntityHanabiSenrinChild entityHanabiSenrinChild = new EntityHanabiSenrinChild(worldObj, posX, posY, posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiSenrinChild.color = getRandomColor();
			worldObj.spawnEntityInWorld(entityHanabiSenrinChild);
		}

		radius = 0.8;

		for (int i = 0; i < 20; i++)
		{
			phi1 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * worldObj.rand.nextDouble() * 2.0;
			EntityHanabiSenrinChild entityHanabiSenrinChild = new EntityHanabiSenrinChild(worldObj, posX, posY, posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiSenrinChild.color = getRandomColor();
			worldObj.spawnEntityInWorld(entityHanabiSenrinChild);
		}
	}

	@Override
	protected int getRandomColor()
	{
		switch (worldObj.rand.nextInt(3) + 1)
		{
		case 1:
			color = 0xFF0000;
			break;
		case 2:
			color = 0x00FF00;
			break;
		case 3:
			color = 0x0000FF;
			break;
		}
		return color;
	}
}