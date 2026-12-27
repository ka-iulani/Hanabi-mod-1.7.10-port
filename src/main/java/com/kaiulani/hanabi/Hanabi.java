package com.kaiulani.hanabi;

import net.minecraft.block.BlockDispenser;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

import com.kaiulani.hanabi.dispenser.BehaviorHanabiDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiDoseiDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiHirawariDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiKamuroDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiMiniDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiRingDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiSenrinDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiYaeshinDispense;
import com.kaiulani.hanabi.dispenser.BehaviorHanabiYashiDispense;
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
import com.kaiulani.hanabi.item.ItemFuse;
import com.kaiulani.hanabi.item.ItemHanabi;
import com.kaiulani.hanabi.item.ItemHanabiDosei;
import com.kaiulani.hanabi.item.ItemHanabiHirawari;
import com.kaiulani.hanabi.item.ItemHanabiKamuro;
import com.kaiulani.hanabi.item.ItemHanabiMini;
import com.kaiulani.hanabi.item.ItemHanabiRing;
import com.kaiulani.hanabi.item.ItemHanabiSenrin;
import com.kaiulani.hanabi.item.ItemHanabiYaeshin;
import com.kaiulani.hanabi.item.ItemHanabiYashi;
import com.kaiulani.hanabi.lib.Strings;
import com.kaiulani.hanabi.proxy.ServerProxy;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.Mod.EventHandler;
import cpw.mods.fml.common.Mod.Instance;
import cpw.mods.fml.common.SidedProxy;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.registry.GameRegistry;

@Mod(modid = Strings.MODID, name = Strings.NAME, version = Strings.VERSION)
public class Hanabi
{
	@SidedProxy(clientSide = Strings.CLIENTSIDE, serverSide = Strings.SERVERSIDE)
	public static ServerProxy proxy;

	@Instance(Strings.MODID)
	public static Hanabi modInstance;

	public static Item itemFuse;
	public static Item itemHanabiBase;
	public static Item itemHanabi;
	public static Item itemHanabiMini;
	public static Item itemHanabiYashi;
	public static Item itemHanabiRing;
	public static Item itemHanabiYaeshin;
	public static Item itemHanabiKamuro;
	public static Item itemHanabiHirawari;
	public static Item itemHanabiSenrin;
	public static Item itemHanabiDosei;

	@EventHandler
	public void preInit(FMLPreInitializationEvent event)
	{
		//Item/Block init and registering
		//Config handling
		itemFuse = new ItemFuse().setUnlocalizedName("Fuse").setTextureName("hanabi:fuse");
		itemHanabi = new ItemHanabi().setUnlocalizedName("Hanabi").setTextureName("hanabi:hanabi");
		itemHanabiMini = new ItemHanabiMini().setUnlocalizedName("MiniHanabi").setTextureName("hanabi:hanabi");
		itemHanabiYashi = new ItemHanabiYashi().setUnlocalizedName("HanabiYashi").setTextureName("hanabi:hanabi");
		itemHanabiRing = new ItemHanabiRing().setUnlocalizedName("HanabiRing").setTextureName("hanabi:hanabi");
		itemHanabiYaeshin = new ItemHanabiYaeshin().setUnlocalizedName("HanabiYaeshin").setTextureName("hanabi:hanabi");
		itemHanabiKamuro = new ItemHanabiKamuro().setUnlocalizedName("HanabiKamuro").setTextureName("hanabi:hanabi");
		itemHanabiHirawari = new ItemHanabiHirawari().setUnlocalizedName("HanabiHirawari").setTextureName("hanabi:hanabi");
		itemHanabiSenrin = new ItemHanabiSenrin().setUnlocalizedName("HanabiSenrin").setTextureName("hanabi:hanabi");
		itemHanabiDosei = new ItemHanabiDosei().setUnlocalizedName("HanabiDosei").setTextureName("hanabi:hanabi");
		GameRegistry.registerItem(itemFuse, itemFuse.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabi, itemHanabi.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiMini, itemHanabiMini.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiYashi, itemHanabiYashi.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiRing, itemHanabiRing.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiYaeshin, itemHanabiYaeshin.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiKamuro, itemHanabiKamuro.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiHirawari, itemHanabiHirawari.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiSenrin, itemHanabiSenrin.getUnlocalizedName().substring(5));
		GameRegistry.registerItem(itemHanabiDosei, itemHanabiDosei.getUnlocalizedName().substring(5));
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabi,new BehaviorHanabiDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiMini,new BehaviorHanabiMiniDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiYashi,new BehaviorHanabiYashiDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiRing,new BehaviorHanabiRingDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiYaeshin,new BehaviorHanabiYaeshinDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiKamuro,new BehaviorHanabiKamuroDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiHirawari,new BehaviorHanabiHirawariDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiSenrin,new BehaviorHanabiSenrinDispense());
		BlockDispenser.dispenseBehaviorRegistry.putObject(itemHanabiDosei,new BehaviorHanabiDoseiDispense());
	}

	@EventHandler
	public void init(FMLInitializationEvent event)
	{
		//Proxy, TileEntity, entity, GUI and Packet Registering
		GameRegistry.addRecipe(new ItemStack(itemHanabi, 1), new Object[]{"psf", "sgs", "psp", 'f', itemFuse, 'p', Items.paper, 'g', Items.gunpowder, 's', Items.glowstone_dust});
		GameRegistry.addShapelessRecipe(new ItemStack(itemFuse, 1), new Object[]{new ItemStack(Items.string, 1), new ItemStack(Items.gunpowder, 1)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabi), new Object[]{new ItemStack(itemHanabiDosei)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiYashi), new Object[]{new ItemStack(itemHanabiRing)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiRing), new Object[]{new ItemStack(itemHanabiHirawari)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiYaeshin), new Object[]{new ItemStack(itemHanabiKamuro)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiKamuro), new Object[]{new ItemStack(itemHanabiYashi)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiHirawari), new Object[]{new ItemStack(itemHanabi)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiSenrin), new Object[]{new ItemStack(itemHanabiYaeshin)});
		GameRegistry.addShapelessRecipe(new ItemStack(itemHanabiDosei), new Object[]{new ItemStack(itemHanabiSenrin)});
		EntityRegistry.registerModEntity(EntityHanabi.class, "hanabi", 0, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiMini.class, "hanabimini", 1, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiYashi.class, "hanabiyashi", 2, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiRing.class, "hanabiring", 3, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiYaeshin.class, "hanabiyaeshin", 4, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiKamuro.class, "hanabikamuro", 5, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiHirawari.class, "hanabihirawari", 6, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiSenrin.class, "hanabisenrin", 7, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiSenrinChild.class, "hanabisenrinchild", 8, this, 80, 1, true);
		EntityRegistry.registerModEntity(EntityHanabiDosei.class, "hanabidosei", 9, this, 80, 1, true);
		proxy.init();
	}

	@EventHandler
	public void postInit(FMLPostInitializationEvent event) { }
}
