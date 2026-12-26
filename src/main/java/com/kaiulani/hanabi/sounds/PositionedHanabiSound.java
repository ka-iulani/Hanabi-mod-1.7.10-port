package com.kaiulani.hanabi.sounds;

import net.minecraft.client.audio.PositionedSound;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

public class PositionedHanabiSound extends PositionedSound
{
	@SideOnly(Side.CLIENT)
	public PositionedHanabiSound(Entity theEntity, ResourceLocation p_i45103_1_, float volume, float pitch)
	{
		super(p_i45103_1_);
		xPosF = (float)theEntity.posX;
		yPosF = (float)theEntity.posY;
		zPosF = (float)theEntity.posZ;
		this.volume = volume;
		field_147663_c = pitch;
	}

}
