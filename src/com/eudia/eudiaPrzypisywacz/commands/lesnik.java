package com.eudia.eudiaPrzypisywacz.commands;
import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import com.eudia.eudiaPrzypisywacz.Main;


public class lesnik implements CommandExecutor{
	public lesnik(Main plugin) {
		plugin.getCommand("lesnik").setExecutor(this);
		File customConfigFile = new File("plugins/eudiaPrzypisywacz", "lesnik.yml");
		try {
			customConfigFile.createNewFile();
			FileConfiguration cfg = YamlConfiguration.loadConfiguration(customConfigFile);
			cfg.set("username", "");
			cfg.save(customConfigFile);
        } catch (Exception e) {
            e.printStackTrace();
        }
	}


	@Override
	public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
		if(!(sender instanceof Player)) {
			sender.sendMessage(ChatColor.RED + "tylko w grze!");
			return true;
		}
		
		Player p = (Player) sender;
		if(p.hasPermission("eudia.lesnik")) 
		{
			if(cmd.getName().equalsIgnoreCase("lesnik"))  
			{
				File file = new File("plugins/eudiaPrzypisywacz", "lesnik.yml");
				FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
				String starylesnik = cfg.getString("username");
				if (!starylesnik.isEmpty()){
					String command = "pex user "+starylesnik+" group set starszygracz";
					CommandSender console = Bukkit.getServer().getConsoleSender();
					Bukkit.dispatchCommand(console, command);
				}
					
				String command1 = "as unrent lesnikadz";
				CommandSender console1 = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console1, command1);
				String command3 ="pex user "+p.getDisplayName()+" group set gllesniczy";
				CommandSender console3 = Bukkit.getServer().getConsoleSender();
				Bukkit.dispatchCommand(console3, command3);
				p.sendMessage(ChatColor.RED + "Zostales lesnikiem. Lesnik moze byc tylko jeden, ten ktory wynajmuje ten pokoj. PRZEDLUZAJ CZAS klikajac w tabliczke. Mozesz tez wynajac dzialke lesnika obok. Jesli nie przedluzysz czasu wynajmu dzialka automatycznie czysci sie z itemow, oraz automatycznie przypisuje ciebie do rangi starszygracz");
				cfg.set("username", p.getDisplayName() );
				try {
	                cfg.save(file);
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
			}
			return true; 	
		}
	
		else  {
			sender.sendMessage(ChatColor.RED + "Nie masz permission Lesnik");
		}
		return false;				
				
				
				
			//	p.sendMessage(ChatColor.RED + "Wyczyszczono dzialke");
				
		//if(cmd.getName().equalsIgnoreCase("lesnik"))  {
			
			//plugin.getCustomConfig().getString("some-path");
			//odczyt FileConfiguration cfg = YamlConfiguration.loadConfiguration(new File("plugins/eudiaPrzypisywacz", "lesnik.yml"));
		//zapis  File file = new File("plugins/eudiaPrzypisywacz", "lesnik.yml");
	   // FileConfiguration cfg = YamlConfiguration.loadConfiguration(file);
	   // Location loc = Player.getLocation();
	   // cfg.set("lesnik", loc.getWorld().getName());
	//	try {
	 //       cfg.save(file);
	  //  } catch (IOException e) {
	   //     e.printStackTrace();
	  //  }
			//if (((CommandSender) cmd).getName().equalsIgnoreCase("lesnik")) {
		
			//	String kto=(plugin.getConfig().getString("lesnik"));
			
				
				//CommandSender console1 = Bukkit.getServer().getConsoleSender();
				//Bukkit.dispatchCommand(console1, command1);
				
			
				
			//	String nowylesnik = p.getDisplayName();
			//	plugin.getConfig().set("lesnik", nowylesnik);
			//	CommandSender console3 = Bukkit.getServer().getConsoleSender();
			//	Bukkit.dispatchCommand(console3, command3);
			//	p.sendMessage(ChatColor.RED + "Lesnik moze byc tylko jeden, ten ktory wynajmuje ten pokoj. PRZEDLUZAJ CZAS");
	    	//p.chat("//schematic load resetujdzialke.schem");
	    	//p.chat("//paste");
	    	//p.chat("/as addsign");
	    	//Double PoleX = p.getPlayer().getLocation().getX();
			//Double PoleY = p.getPlayer().getLocation().getY();
			//Double PoleZ = (p.getPlayer().getLocation().getZ())+2;
			
			
			//p.chat("/teleport "+PoleX+" "+PoleY+" "+PoleZ);
			//p.chat("/as sell");
			//p.chat("/as setprice 100");
	     ////   ProxyServer.getInstance().getPluginManager().dispatchCommand(ProxyServer.getInstance().getConsole(), "pex user "+p.getDisplayName()+" group set gracz");
	        

	}
}