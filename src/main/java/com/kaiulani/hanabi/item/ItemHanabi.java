package com.kaiulani.hanabi.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabi;
public class ItemHanabi extends ItemHanabiBase {

	public ItemHanabi()
	{
		super();
		this.setCreativeTab(CreativeTabs.tabMisc);
	}

	@Override
	public Entity createEntityHanabi(ItemStack itemStack, World world, EntityPlayer entityPlayer)
	{
		return new EntityHanabi(world, entityPlayer);
	}
}
