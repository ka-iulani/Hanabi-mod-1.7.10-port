package com.kaiulani.hanabi.dispenser;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.world.World;

import com.kaiulani.hanabi.entity.EntityHanabiHirawari;

public class BehaviorHanabiHirawariDispense extends BehaviorProjectileDispense
{
	@Override
	protected IProjectile getProjectileEntity(World p_82499_1_, IPosition p_82499_2_)
	{
		EntityHanabiHirawari entityHanabiHirawari = new EntityHanabiHirawari(p_82499_1_, p_82499_2_.getX(), p_82499_2_.getY(), p_82499_2_.getZ());
		return entityHanabiHirawari;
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
