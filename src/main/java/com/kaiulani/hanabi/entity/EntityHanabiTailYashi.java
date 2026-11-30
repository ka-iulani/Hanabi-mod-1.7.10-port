package com.kaiulani.hanabi.entity;

import com.kaiulani.hanabi.Hanabi;

import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityHanabiTailYashi extends EntityHanabiTailBase
{
	public EntityHanabiTailYashi(World p_i1582_1_, double par2, double par4, double par6, double par8, double par10, double par12)
	{
		super(p_i1582_1_, par2, par4, par6, par8, par10, par12);
	}
	
	public void tail(final World par2, final double par3, final double par5, final double par7, final double par9, final double par11, final double par13)
	{
		Hanabi.proxy.generateHanabiTailYashiParticles(this);
    }

	@Override
	protected void readEntityFromNBT(NBTTagCompound p_70037_1_) { }

	@Override
	protected void writeEntityToNBT(NBTTagCompound p_70014_1_) { }
}
