package com.kaiulani.hanabi.proxy;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;

import com.kaiulani.hanabi.entity.EntityHanabi;
import com.kaiulani.hanabi.entity.EntityHanabiDosei;
import com.kaiulani.hanabi.entity.EntityHanabiHirawari;
import com.kaiulani.hanabi.entity.EntityHanabiKamuro;
import com.kaiulani.hanabi.entity.EntityHanabiMini;
import com.kaiulani.hanabi.entity.EntityHanabiRing;
import com.kaiulani.hanabi.entity.EntityHanabiSenrin;
import com.kaiulani.hanabi.entity.EntityHanabiSenrinChild;
import com.kaiulani.hanabi.entity.EntityHanabiYaeshin;
import com.kaiulani.hanabi.entity.EntityHanabiYashi;
import com.kaiulani.hanabi.entity.fx.EntityHanabiFX;
import com.kaiulani.hanabi.entity.fx.EntityHanabiKamuraFX;
import com.kaiulani.hanabi.entity.fx.EntityHanabiNoboriFX;
import com.kaiulani.hanabi.item.ItemHanabi;
import com.kaiulani.hanabi.sounds.PositionedHanabiSound;

import cpw.mods.fml.client.registry.RenderingRegistry;

public class ClientProxy extends ServerProxy
{
	@Override
	public void init()
	{
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabi.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiMini.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiYashi.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiRing.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiYaeshin.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiKamuro.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiHirawari.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiSenrin.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiSenrinChild.class, new RenderSnowball(new ItemHanabi()));
		RenderingRegistry.registerEntityRenderingHandler(EntityHanabiDosei.class, new RenderSnowball(new ItemHanabi()));
	}

	public static void hanabiExplode(Entity theEntity, String resourceLocation, float volume)
	{
		Minecraft.getMinecraft().getSoundHandler().playSound(new PositionedHanabiSound(theEntity, new ResourceLocation(resourceLocation), volume, (1.0f + (theEntity.worldObj.rand.nextFloat() - theEntity.worldObj.rand.nextFloat()) * 0.2f) * 0.7f));
	}

	public static void hanabiExplode(Entity theEntity, String resourceLocation, float volume, float pitch)
	{
		Minecraft.getMinecraft().getSoundHandler().playSound(new PositionedHanabiSound(theEntity, new ResourceLocation(resourceLocation), volume, pitch));
	}

	@Override
	public void generateHanabiNoboriParticles(Entity theEntity)
	{
		EntityHanabiNoboriFX entityHanabiNoboriFX = new EntityHanabiNoboriFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX, theEntity.motionY, theEntity.motionZ);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiNoboriFX);
	}

	@Override
	public void generateHanabiNoboriExtraParametersParticles(Entity theEntity, int color)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX, theEntity.motionY, theEntity.motionZ);
		entityHanabiFX.setMaxAge(10);
		entityHanabiFX.setParticleScale(1.0f);
		entityHanabiFX.setColor(color);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiSenrinNoboriParticles(Entity theEntity)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX, theEntity.motionY, theEntity.motionZ);
		entityHanabiFX.setMaxAge(10);
		entityHanabiFX.setParticleScale(1.0f);
		entityHanabiFX.setColor(0xFFD700);
		entityHanabiFX.setKira(10);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiParticles1(Entity theEntity, int color, int color2, double r2)
	{
		for (int i = 0; i < 120; ++i)
		{
			double phi3 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi4 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi3) * Math.sin(phi4), r2 * Math.sin(phi3), r2 * Math.cos(phi3) * Math.cos(phi4));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setAfterColor(20, 15, color2);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiParticles2(Entity theEntity, int color, int color2, double r2)
	{
		for (int k = 0; k < 50; ++k)
		{
			double phi5 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi6 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX2 = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi5) * Math.sin(phi6), r2 * Math.sin(phi5), r2 * Math.cos(phi5) * Math.cos(phi6));
			entityHanabiFX2.setMaxAge(30 + theEntity.worldObj.rand.nextInt(3));
			entityHanabiFX2.setColor(color2);
			entityHanabiFX2.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX2);
		}
	}

	@Override
	public void generateMiniHanabiParticles(Entity theEntity, int particleColor)
	{
		double r2 = 0.08;

		for (int i = 0; i < 15; ++i)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi1) * Math.sin(phi2) + theEntity.motionX / 2.0, r2 * Math.sin(phi1) + theEntity.motionY / 2.0, r2 * Math.cos(phi1) * Math.cos(phi2) + theEntity.motionZ / 2.0);
			entityHanabiFX.setColor(particleColor);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(5);
			entityHanabiFX.setAfterColor(8, 3, particleColor);
			entityHanabiFX.setParticleTextureIndex(4);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiYashiParticles(Entity theEntity, int color, int color2)
	{
		double r = 0.4;
		double phiA = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;

		for (int i = 0; i < 6; i++)
		{
			double phi1 = Math.PI * (i / 6.0F) * 2.0;
			double phi2 = phiA;

			for (int j = 0; j < 4; j++)
			{
				double phi1r = phi1 + theEntity.worldObj.rand.nextDouble() * 0.3;
				double phi2r = phi2 + theEntity.worldObj.rand.nextDouble() * 0.3;
				EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1r) * Math.sin(phi2r), r * Math.sin(phi1r), r * Math.cos(phi1r) * Math.cos(phi2r));
				entityHanabiFX.setMaxAge(40 + theEntity.worldObj.rand.nextInt(2));
				entityHanabiFX.setColor(color);
				entityHanabiFX.setTail(color2);
				entityHanabiFX.setKira(10);
				entityHanabiFX.setShrink(5);
				Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
			}
		}
	}

	@Override
	public void generateHanabiRingParticles(Entity theEntity, int color, int color2)
	{
		double r = 0.3;
		double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;

		for (int i = 0; i < 40; i++)
		{
			double phi1 = Math.PI * (i / 40.0F) * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1) * Math.sin(phi2), r * Math.sin(phi1), r * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiYaeshinParticles(Entity theEntity, int color, int color2)
	{
		double r = 0.2;

		for (int i = 0; i < 60; i++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1) * Math.sin(phi2), r * Math.sin(phi1), r * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(40 + theEntity.worldObj.rand.nextInt(4));
			entityHanabiFX.setColor(0xFFFF00);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		r = 0.4;

		for (int var18 = 0; var18 < 80; var18++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1) * Math.sin(phi2), r * Math.sin(phi1), r * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(40 + theEntity.worldObj.rand.nextInt(4));
			entityHanabiFX.setColor(0x0000FF);
			entityHanabiFX.setShrink(10);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		r = 0.8;

		for (int var19 = 0; var19 < 120; var19++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1) * Math.sin(phi2), r * Math.sin(phi1), r * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(60 + theEntity.worldObj.rand.nextInt(6));
			entityHanabiFX.setColor(0xFF0000);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(15);
			entityHanabiFX.setAfterColor(20, 15, 0x00FF00);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		r = 0.7;
		double phiA = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;

		for (int var20 = 0; var20 < 6; var20++)
		{
			double phi1 = Math.PI * (var20 / 6.0F) * 2.0;
			double phi2 = phiA;

			for (int j = 0; j < 4; j++)
			{
				double phi1r = phi1 + theEntity.worldObj.rand.nextDouble() * 0.3;
				double phi2r = phi2 + theEntity.worldObj.rand.nextDouble() * 0.3;
				EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1r) * Math.sin(phi2r), r * Math.sin(phi1r), r * Math.cos(phi1r) * Math.cos(phi2r));
				entityHanabiFX.setMaxAge(40);
				entityHanabiFX.setColor(0xD3D3D3);
				entityHanabiFX.setTail(0xFFA500);
				entityHanabiFX.setKira(10);
				entityHanabiFX.setShrink(5);
				Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
			}
		}
	}


	@Override
	public void generateHanabiKamuroParticles(Entity theEntity, int color)
	{
		double r2 = 0.2;

		for (int i = 0; i < 50; i++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiKamuraFX entityHanabiKamuraFX = new EntityHanabiKamuraFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiKamuraFX.setMaxAge(100);
			entityHanabiKamuraFX.setGravity(0.1F);
			entityHanabiKamuraFX.setColor(color);
			entityHanabiKamuraFX.setTail(color);
			entityHanabiKamuraFX.setShrink(40);
			entityHanabiKamuraFX.setKira(70);
			entityHanabiKamuraFX.setParticleTextureIndex(3);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiKamuraFX);
		}
	}

	@Override
	public void generateHanabiHirawariParticles(Entity theEntity, int color, int color2)
	{
		double r2 = 0.2;

		for (int i = 0; i < 80; i++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setAfterColor(20, 15, color2);
			entityHanabiFX.setParticleTextureIndex(6);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	public void generateHanabiDoseiParticles(Entity theEntity, int color, int color2, int color3)
	{
		double r = 0.3;
		double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
		
		for (int i = 0; i < 40; i++)
		{
			double phi1 = Math.PI * (i / 40.0F) * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r * Math.cos(phi1) * Math.sin(phi2), r * Math.sin(phi1), r * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
		
		double r2 = 0.2;
		
		for (int var11 = 0; var11 < 80; var11++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color2);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setAfterColor(20, 15, color3);
			entityHanabiFX.setParticleTextureIndex(6);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiSenrinChildParticles(Entity theEntity, int color)
	{
		double r2 = 0.1;

		for (int i = 0; i < 40; i++)
		{
			double phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, r2 * Math.cos(phi1) * Math.sin(phi2), r2 * Math.sin(phi1), r2 * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(15 + theEntity.worldObj.rand.nextInt(5));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setParticleTextureIndex(4);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiParticleTail(Entity theEntity, int particleTailColor)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX * 0.5, theEntity.motionY * 0.5, theEntity.motionZ * 0.5);
		entityHanabiFX.setMaxAge(20);
		entityHanabiFX.setParticleScale(1.0f);
		entityHanabiFX.setColor(particleTailColor);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiKamuraTail(Entity theEntity, int particleTailColor)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX * 0.5, theEntity.motionY * 0.5, theEntity.motionZ * 0.5);
		entityHanabiFX.setMaxAge(20);
		entityHanabiFX.setGravity(0.1F);
		entityHanabiFX.setParticleScale(1.0F);
		entityHanabiFX.setColor(particleTailColor);
		entityHanabiFX.setAfterColor(10, 0, 0x000000);
		entityHanabiFX.setShrink(20);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiTailYashiParticles(Entity theEntity)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX * 0.5, theEntity.motionY * 0.5, theEntity.motionZ * 0.5);
		entityHanabiFX.setMaxAge(20);
		entityHanabiFX.setParticleScale(1.5f);
		entityHanabiFX.setColor(0xFFFFEE);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}
}
