package com.kaiulani.hanabi.entity;

import com.kaiulani.hanabi.Hanabi;

import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityHanabiTailYashi extends EntityHanabiTailBase
{
	public EntityHanabiTailYashi(World p_i1582_1_, double p_i1582_2_, double p_i1582_4_, double p_i1582_6_, double p_i1582_8_, double p_i1582_10_, double p_i1582_12_)
	{
		super(p_i1582_1_, p_i1582_2_, p_i1582_4_, p_i1582_6_, p_i1582_8_, p_i1582_10_, p_i1582_12_);
	}
	
	public void tail()
	{
		Hanabi.proxy.generateHanabiTailYashiParticles(this);
    }

	@Override
	protected void readEntityFromNBT(NBTTagCompound p_70037_1_) { }

	@Override
	protected void writeEntityToNBT(NBTTagCompound p_70014_1_) { }
}
