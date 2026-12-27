package com.kaiulani.hanabi.entity.fx;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;

public class EntityHanabiBaseFX extends EntityFX
{
	protected int particleColor;
	protected float hanabiParticleScale;

	public EntityHanabiBaseFX(World p_i1225_1_, double p_i1225_2_, double p_i1225_4_, double p_i1225_6_, double p_i1225_8_, double p_i1225_10_, double p_i1225_12_)
	{
		super(p_i1225_1_, p_i1225_2_, p_i1225_4_, p_i1225_6_, p_i1225_8_, p_i1225_10_, p_i1225_12_);
		posX = p_i1225_2_;
		posY = p_i1225_4_;
		posZ = p_i1225_6_;
		prevPosX = posX;
		prevPosY = posY;
		prevPosZ = posZ;
		hanabiParticleScale = particleScale = rand.nextFloat() * 0.5f + 2f;
		particleRed = particleGreen = particleBlue = 1f;
		particleMaxAge = 40 + worldObj.rand.nextInt(5);
		noClip = true;
		setParticleTextureIndex(7);
		setRBGColorF((float)posX, (float)posY, (float)posZ);
		motionX = p_i1225_8_;
		motionY = p_i1225_10_;
		motionZ = p_i1225_12_;
		particleGravity = 0.2f;
	}

	public void setParticleScale(float par1)
	{
		hanabiParticleScale = particleScale = par1;
	}

	public void setGravity(float par1) 
	{
		particleGravity = par1;
	}

	public void setMaxAge(int par1) 
	{
		particleMaxAge = par1;
	}

	public int getAge()
	{
		return particleAge;
	}

	public int getMaxAge() 
	{
		return particleMaxAge;
	}

	public float getScale()
	{
		return particleScale;
	}

	public void setParticleColor(int color)
	{
		particleRed = ((color & 0xFF0000) >> 16) / 255f;
		particleGreen = ((color & 0x00FF00) >> 8) / 255f;
		particleBlue = (color & 0x0000FF) / 255f;
	}

	public void setParticleColor(int color1, int color2, float color3)
	{
		particleRed = margeParticleColor(((color1 & 0xFF0000) >> 16) / 255f, ((color2 & 0xFF0000) >> 16) / 255f, color3);
		particleGreen = margeParticleColor(((color1 & 0x00FF00) >> 8) / 255f, ((color2 & 0x00FF00) >> 8) / 255f, color3);
		particleBlue = margeParticleColor((color1 & 0x0000FF) / 255f, (color2 & 0x0000FF) / 255f, color3);
	}

	private float margeParticleColor(float color1, float color2, float color3)
	{
		return color1 * (1.0F - color3) + color2 * color3;
	}

	public void setParticleRgb(float red, float green, float blue)
	{
		particleRed = red;
		particleGreen = green;
		particleBlue = blue;
	}

	public void setColor(int color)
	{
		particleColor = color;
		setParticleColor(particleColor);
	}

	public void renderParticle(Tessellator p_70539_1_, float p_70539_2_, float p_70539_3_, float p_70539_4_, float p_70539_5_, float p_70539_6_, float p_70539_7_)
	{
		super.renderParticle(p_70539_1_, p_70539_2_, p_70539_3_, p_70539_4_, p_70539_5_, p_70539_6_, p_70539_7_);
	}

	public int getBrightnessForRender(float p_70070_1_)
	{
		return 0xF000F0;
	}

	public float getBrightness(float p_70013_1_)
	{
		return 1F;
	}
}
