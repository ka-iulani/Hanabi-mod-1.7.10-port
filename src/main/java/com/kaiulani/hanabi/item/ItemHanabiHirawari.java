package com.kaiulani.hanabi.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabiHirawari;
public class ItemHanabiHirawari extends ItemHanabiBase
{
	public ItemHanabiHirawari()
	{
		super();
		this.setCreativeTab(CreativeTabs.tabMisc);
	}

	@Override
	public Entity createEntityHanabi(ItemStack p0, World p1, EntityPlayer p2)
	{
		return new EntityHanabiHirawari((p1), p2);
	}
}
