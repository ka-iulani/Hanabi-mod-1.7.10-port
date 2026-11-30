package com.kaiulani.hanabi.entity.fx;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;

import com.kaiulani.hanabi.Hanabi;

public class EntityHanabiFX extends EntityHanabiBaseFX
{
	protected boolean hidden, kira, tail, change, shrink;
	protected int particleAfterColor, particleTailColor, particleColorAge, particleColorFinishAge, particleShrinkAge, particleKiraAge, particleTailAge;

	public EntityHanabiFX(World p_i1225_1_, double p_i1225_2_, double p_i1225_4_, double p_i1225_6_, double p_i1225_8_, double p_i1225_10_, double p_i1225_12_)
	{
		super(p_i1225_1_, p_i1225_2_, p_i1225_4_, p_i1225_6_, p_i1225_8_, p_i1225_10_, p_i1225_12_);
	}

	public void setKira(int fadeOutTime)
	{
		particleKiraAge = particleMaxAge - fadeOutTime;
		kira = true;
	}

	public void setShrink(int shrinkTime)
	{
		particleShrinkAge = particleMaxAge - shrinkTime;
		shrink = true;
	}

	public void setAfterColor(int particleColorChangeTime, int particleColorChangeFinishTime, int particleAfterColor)
	{
		particleColorAge = particleMaxAge - particleColorChangeTime;
		particleColorFinishAge = particleMaxAge - particleColorChangeFinishTime;
		this.particleAfterColor = particleAfterColor;
		change = true;
	}

	public void setTail()
	{
		particleTailColor = 16777198;
		tail = true;
	}

	public void setTail(int particleTailColor)
	{
		this.particleTailColor = particleTailColor;
		tail = true;
	}

	public void onUpdate()
	{
		super.onUpdate();
		if (change && particleAge >= particleColorAge)
		{
			if (particleAge < particleColorFinishAge)
			{
				setParticleColor(particleColor, particleAfterColor, (particleAge - particleColorAge) / (float)(particleColorFinishAge - particleColorAge));
			}
			else
			{
				setParticleColor(this.particleAfterColor);
			}
		}
		if (kira && particleAge >= particleKiraAge)
		{
			hidden = (worldObj.rand.nextInt(4) != 0);
		}
		if (shrink && particleAge >= particleShrinkAge)
		{
			particleScale = hanabiParticleScale / (particleMaxAge - particleShrinkAge) * (particleMaxAge - particleAge);
		}
		if (tail && (worldObj.getWorldTime() & 0x1L) == 0x1L)
		{
			Hanabi.proxy.generateHanabiParticleTail(this, particleTailColor);
		}
	}

	@Override
	public void renderParticle(Tessellator p_70539_1_, float p_70539_2_, float p_70539_3_, float p_70539_4_, float p_70539_5_, float p_70539_6_, float p_70539_7_) {
		if (!this.hidden)
		{
			super.renderParticle(p_70539_1_, p_70539_2_, p_70539_3_, p_70539_4_, p_70539_5_, p_70539_6_, p_70539_7_);
		}
	}
}
