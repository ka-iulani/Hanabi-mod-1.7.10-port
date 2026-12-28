package com.kaiulani.hanabi.item;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemFuse extends Item
{
	public ItemFuse()
	{
		super();
		this.setCreativeTab(CreativeTabs.tabMaterials);
	}

	public int setHasSubtypes(int par1, int par2)
	{
		return 8421504;
	}
}
