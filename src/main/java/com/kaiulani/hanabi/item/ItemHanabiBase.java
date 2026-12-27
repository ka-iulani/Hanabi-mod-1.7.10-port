package com.kaiulani.hanabi.item;

import java.util.Random;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public abstract class ItemHanabiBase extends Item
{
	public ItemHanabiBase()
	{
		super();
	}

	public ItemStack onItemRightClick(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_)
	{
		if (!p_77659_3_.capabilities.isCreativeMode)
		{
			--p_77659_1_.stackSize;
		}
		p_77659_2_.playSoundAtEntity(p_77659_3_, "random.bow", 0.5F, 0.4F / (itemRand.nextFloat() * 0.4F + 0.8F));

		if(!p_77659_2_.isRemote)
		{
			p_77659_2_.spawnEntityInWorld(createEntityHanabi(p_77659_1_, p_77659_2_, p_77659_3_));
		}
		return p_77659_1_;
	}

	public int quantityDropped(final Random par1Random)
	{
		return 1;
	}

	public abstract Entity createEntityHanabi(ItemStack itemStack, World world, EntityPlayer entityPlayer);
}
