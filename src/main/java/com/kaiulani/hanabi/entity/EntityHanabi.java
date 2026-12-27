package com.kaiulani.hanabi.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;
import com.kaiulani.hanabi.proxy.ClientProxy;

public class EntityHanabi extends EntityHanabiBase
{
	public EntityHanabi(World p_i1773_1_)
	{
		super(p_i1773_1_);
	}

	public EntityHanabi(World p_i1774_1_, EntityLivingBase p_i1774_2_)
	{
		super(p_i1774_1_, p_i1774_2_);
	}

	public EntityHanabi(World p_i1775_1_, double p_i1775_2_, double p_i1775_4_, double p_i1775_6_)
	{
		super(p_i1775_1_, p_i1775_2_, p_i1775_4_, p_i1775_6_);
	}

	@Override
	protected void nobori()
	{
		Hanabi.proxy.generateHanabiNoboriParticles(this);
	}

	@Override
	protected void explode()
	{
		if(worldObj.isRemote)
		{
			double phi1, phi2, radius;
			ClientProxy.hanabiExplode(this, "random.explode", 4f);

			if (worldObj.rand.nextInt(5) == 0)
			{
				radius = 0.3;
				for (int i = 0; i < 10; i++)
				{
					phi1 = Math.PI * worldObj.rand.nextDouble() * 2;
					phi2 = Math.PI * worldObj.rand.nextDouble() * 2;
					EntityHanabiMini entityHanabiMini = new EntityHanabiMini(worldObj, posX, posY, posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
					worldObj.spawnEntityInWorld(entityHanabiMini);
				}
			}

			radius = 0.5;
			int color = getRandomColor();
			Hanabi.proxy.generateHanabiParticles1(this, getRandomColor(), color, radius);

			double orientation = Math.PI * worldObj.rand.nextDouble() * 2;
			for (int i = 0; i < 6; i++)
			{
				phi1 = Math.PI * (i / 6f) * 2;
				phi2 = orientation;
				EntityHanabiTailYashi entityHanabiTailYashi = new EntityHanabiTailYashi(worldObj, posX, posY, posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
				worldObj.spawnEntityInWorld(entityHanabiTailYashi);
			}

			radius = 0.2;
			int color2 = 0xFF00FF;
			Hanabi.proxy.generateHanabiParticles2(this, color2, color, radius);
		}
	}
}