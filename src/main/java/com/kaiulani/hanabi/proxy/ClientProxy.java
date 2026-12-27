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
		entityHanabiFX.setParticleScale(1f);
		entityHanabiFX.setColor(color);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiSenrinNoboriParticles(Entity theEntity)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX, theEntity.motionY, theEntity.motionZ);
		entityHanabiFX.setMaxAge(10);
		entityHanabiFX.setParticleScale(1f);
		entityHanabiFX.setColor(0xFFD700);
		entityHanabiFX.setKira(10);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiParticles1(Entity theEntity, int color, int color2, double radius)
	{
		double phi1, phi2;
		for (int i = 0; i < 120; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setAfterColor(20, 15, color2);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiParticles2(Entity theEntity, int color, int color2, double radius)
	{
		double phi1, phi2;
		for (int i = 0; i < 50; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(30 + theEntity.worldObj.rand.nextInt(3));
			entityHanabiFX.setColor(color2);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateMiniHanabiParticles(Entity theEntity, int particleColor)
	{
		double radius = 0.08;
		double phi1, phi2;
		for (int i = 0; i < 15; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2) + theEntity.motionX / 2.0, radius * Math.sin(phi1) + theEntity.motionY / 2.0, radius * Math.cos(phi1) * Math.cos(phi2) + theEntity.motionZ / 2.0);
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
		double radius = 0.4;
		double orientation = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
		double phi1, phi2, phi1r, phi2r;
		for (int i = 0; i < 6; i++)
		{
			phi1 = Math.PI * (i / 6f) * 2.0;
			phi2 = orientation;

			for (int j = 0; j < 4; j++)
			{
				phi1r = phi1 + theEntity.worldObj.rand.nextDouble() * 0.3;
				phi2r = phi2 + theEntity.worldObj.rand.nextDouble() * 0.3;
				EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1r) * Math.sin(phi2r), radius * Math.sin(phi1r), radius * Math.cos(phi1r) * Math.cos(phi2r));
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
		double radius = 0.3;
		double orientation = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
		double phi;
		for (int i = 0; i < 40; i++)
		{
			phi = Math.PI * (i / 40f) * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi) * Math.sin(orientation), radius * Math.sin(phi), radius * Math.cos(phi) * Math.cos(orientation));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
	}

	@Override
	public void generateHanabiYaeshinParticles(Entity theEntity, int color, int color2)
	{
		double radius = 0.2;
		double phi1, phi2, phi1r, phi2r;
		for (int i = 0; i < 60; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(40 + theEntity.worldObj.rand.nextInt(4));
			entityHanabiFX.setColor(0xFFFF00);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		radius = 0.4;

		for (int i = 0; i < 80; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(40 + theEntity.worldObj.rand.nextInt(4));
			entityHanabiFX.setColor(0x0000FF);
			entityHanabiFX.setShrink(10);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		radius = 0.8;

		for (int i = 0; i < 120; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setMaxAge(60 + theEntity.worldObj.rand.nextInt(6));
			entityHanabiFX.setColor(0xFF0000);
			entityHanabiFX.setShrink(5);
			entityHanabiFX.setKira(15);
			entityHanabiFX.setAfterColor(20, 15, 0x00FF00);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}

		radius = 0.7;
		double orientation = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;

		for (int i = 0; i < 6; i++)
		{
			phi1 = Math.PI * (i / 6f) * 2.0;
			phi2 = orientation;

			for (int j = 0; j < 4; j++)
			{
				phi1r = phi1 + theEntity.worldObj.rand.nextDouble() * 0.3;
				phi2r = phi2 + theEntity.worldObj.rand.nextDouble() * 0.3;
				EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1r) * Math.sin(phi2r), radius * Math.sin(phi1r), radius * Math.cos(phi1r) * Math.cos(phi2r));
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
		double radius = 0.2;
		double phi1, phi2;
		for (int i = 0; i < 50; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiKamuraFX entityHanabiKamuraFX = new EntityHanabiKamuraFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiKamuraFX.setMaxAge(100);
			entityHanabiKamuraFX.setGravity(0.1f);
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
		double radius = 0.2;
		double phi1, phi2;
		for (int i = 0; i < 80; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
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
		double radius = 0.3;
		double phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
		double phi1;
		for (int i = 0; i < 40; i++)
		{
			phi1 = Math.PI * (i / 40f) * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
			entityHanabiFX.setColor(color);
			entityHanabiFX.setKira(10);
			entityHanabiFX.setShrink(5);
			Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
		}
		
		radius = 0.2;
		
		for (int i = 0; i < 80; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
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
		double radius = 0.1;
		double phi1, phi2;
		for (int i = 0; i < 40; i++)
		{
			phi1 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			phi2 = Math.PI * theEntity.worldObj.rand.nextDouble() * 2.0;
			EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, radius * Math.cos(phi1) * Math.sin(phi2), radius * Math.sin(phi1), radius * Math.cos(phi1) * Math.cos(phi2));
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
		entityHanabiFX.setParticleScale(1f);
		entityHanabiFX.setColor(particleTailColor);
		entityHanabiFX.setShrink(10);
		Minecraft.getMinecraft().effectRenderer.addEffect(entityHanabiFX);
	}

	@Override
	public void generateHanabiKamuraTail(Entity theEntity, int particleTailColor)
	{
		EntityHanabiFX entityHanabiFX = new EntityHanabiFX(theEntity.worldObj, theEntity.posX, theEntity.posY, theEntity.posZ, theEntity.motionX * 0.5, theEntity.motionY * 0.5, theEntity.motionZ * 0.5);
		entityHanabiFX.setMaxAge(20);
		entityHanabiFX.setGravity(0.1f);
		entityHanabiFX.setParticleScale(1f);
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
