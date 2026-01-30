package com.kodnest.MappingProjectThreeOnetoManyHibernate;

import java.util.ArrayList;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("Enter the name, email, phone, height");
    	
    	Player player = new Player(scanner.next(), scanner.next(), scanner.nextInt(), scanner.nextFloat());
    	
    	//System.out.println("Enter name and location of Game1");
    	//Game game1 = new Game(scanner.next(), scanner.next());
    	//Game game2 = new Game(scanner.next(), scanner.next());
    	//Game game3 = new Game(scanner.next(), scanner.next());
    	//Game game4 = new Game(scanner.next(), scanner.next()); 
    	
    	ArrayList<Game> gameList = new ArrayList<Game>();
    	
    	System.out.println("Enter number of games");
    	int n = scanner.nextInt();
    	
    	for (int i=1; i<=n; i++) {
    		System.out.println("Enter game name and location for game " + i);
    		gameList.add(new Game(scanner.next(),scanner.next()));
    	}
    	
    	for (int i = 0; i <= gameList.size()-1; i++) {
    		gameList.get(i).setPlayer(player);
    	}
    	
    	player.setGames(gameList);
    	
    	// Hibernate Steps
    	
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	session.persist(player);
    	transaction.commit();
    	session.close();
    	factory.close();
    	scanner.close();
    	
    }

	
}
