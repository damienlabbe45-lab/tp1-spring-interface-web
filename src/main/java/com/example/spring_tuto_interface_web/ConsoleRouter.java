package com.example.spring_tuto_interface_web;

import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CategoryRepository;
import utils.ScannerUtils;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class ConsoleRouter {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();
    private final AtomicBoolean running = new AtomicBoolean(true);

    public ConsoleRouter(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        routes.putAll(new ArticleRoutes(articleRepo, categoryRepo).getRoutes());
        routes.putAll(new CategoryRoutes(categoryRepo).getRoutes());
        routes.put("q", new MenuOption("Quitter", () -> running.set(false)));

        ScannerUtils.getInstance();
        runLoop();
        ScannerUtils.closeScanner();
    }

    private void runLoop() {
        while (running.get()) {
            printMenu();
            String choice = ScannerUtils.getString("Votre choix : ").trim().toLowerCase();
            MenuOption option = routes.get(choice);
            if (option == null) {
                System.out.println("Option invalide.");
                continue;
            }
            try {
                option.action().run();
            } catch (Exception e) {
                System.out.println("Erreur lors de l'exécution : " + e.getMessage());
            }
            if (!"q".equals(choice)) {
                ScannerUtils.getString("\nAppuyez sur Entrée pour revenir au menu...");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== MENU ===");
        routes.forEach((key, opt) -> System.out.println("[" + key + "] " + opt.label()));
    }
}