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
			double phi1, phi2, r2;
			ClientProxy.playClientSound(this, "random.explode", 4f);

			if (worldObj.rand.nextInt(5) == 0)
			{
				r2 = 0.3;
				for (int i = 0; i < 10; ++i)
				{
					phi1 = Math.PI * worldObj.rand.nextDouble() * 2;
					phi2 = Math.PI * worldObj.rand.nextDouble() * 2;
					EntityHanabiMini entityHanabiMini = new EntityHanabiMini(worldObj, posX, posY, posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
					worldObj.spawnEntityInWorld(entityHanabiMini);
				}
			}

			r2 = 0.5;
			int color = getRandomColor();
			Hanabi.proxy.generateHanabiParticles1(this, getRandomColor(), color, r2);

			double phi1A = Math.PI * worldObj.rand.nextDouble() * 2;
			for (int k = 0; k < 6; ++k)
			{
				phi1 = Math.PI * (k / 6f) * 2;
				phi2 = phi1A;
				EntityHanabiTailYashi entityHanabiTailYashi = new EntityHanabiTailYashi(worldObj, posX, posY, posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
				worldObj.spawnEntityInWorld(entityHanabiTailYashi);
			}

			r2 = 0.2;
			int color2 = 16711935;
			Hanabi.proxy.generateHanabiParticles2(this, color2, color, r2);
		}
	}
}