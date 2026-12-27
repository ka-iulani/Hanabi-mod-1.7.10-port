package com.kaiulani.hanabi.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabiYaeshin;
public class ItemHanabiYaeshin extends ItemHanabiBase
{
	public ItemHanabiYaeshin()
	{
		super();
		this.setCreativeTab(CreativeTabs.tabMisc);
	}

	@Override
	public Entity createEntityHanabi(ItemStack itemStack, World world, EntityPlayer entityPlayer)
	{
		return new EntityHanabiYaeshin(world, entityPlayer);
	}
}
