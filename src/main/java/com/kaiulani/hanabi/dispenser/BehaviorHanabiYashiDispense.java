package com.kaiulani.hanabi.dispenser;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabiYashi;

public class BehaviorHanabiYashiDispense extends BehaviorProjectileDispense
{
	@Override
	protected IProjectile getProjectileEntity(World p_82499_1_, IPosition p_82499_2_)
	{
		EntityHanabiYashi entityHanabiYashi = new EntityHanabiYashi(p_82499_1_, p_82499_2_.getX(), p_82499_2_.getY(), p_82499_2_.getZ());
		return entityHanabiYashi;
	}

	@Override
	protected float func_82500_b() //Velocity
	{
		return 1.7f;
	}

	@Override
	protected float func_82498_a() //Random spread
	{
		return 12f;
	}
}
