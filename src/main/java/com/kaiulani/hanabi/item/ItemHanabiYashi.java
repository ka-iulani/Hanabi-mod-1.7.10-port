package com.kaiulani.hanabi.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabiYashi;
public class ItemHanabiYashi extends ItemHanabiBase
{
	public ItemHanabiYashi()
	{
		super();
		this.setCreativeTab(CreativeTabs.tabMisc);
	}

	@Override
	public Entity createEntityHanabi(ItemStack p0, World p1, EntityPlayer p2)
	{
		return new EntityHanabiYashi((p1), p2);
	}
}
