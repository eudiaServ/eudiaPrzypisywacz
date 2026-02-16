package com.eudia.eudiaPrzypisywacz;
import org.bukkit.plugin.java.JavaPlugin;

import com.eudia.eudiaPrzypisywacz.commands.arena;
//import com.eudia.eudiaPrzypisywacz.commands.czekamnaklick;
//import com.eudia.eudiaPrzypisywacz.commands.czasrangi;
import com.eudia.eudiaPrzypisywacz.commands.czyszczenie;
import com.eudia.eudiaPrzypisywacz.commands.komendy;
import com.eudia.eudiaPrzypisywacz.commands.lesnik;
//import com.eudia.eudiaPrzypisywacz.commands.listener;
//import com.eudia.eudiaPrzypisywacz.commands.listener;
import com.eudia.eudiaPrzypisywacz.commands.przeladuj;
import com.eudia.eudiaPrzypisywacz.commands.przypisz;
import com.eudia.eudiaPrzypisywacz.commands.rangezmien;
import com.eudia.eudiaPrzypisywacz.commands.rezygnuje;
import com.eudia.eudiaPrzypisywacz.commands.youtuber;




public class Main extends JavaPlugin{
	@Override
	public void onEnable() {
		saveDefaultConfig();
		System.out.println("Hi :P");
		new czyszczenie(this);
		new przeladuj(this);
		new rangezmien(this);
		new komendy(this);
		new rezygnuje(this);
		new przypisz(this);
		new lesnik(this);
		new arena(this);
		new youtuber(this);
		//new czekamnaklick();
		}
	public void onDisable() {
		System.out.println("Bye :(");
	}

}

