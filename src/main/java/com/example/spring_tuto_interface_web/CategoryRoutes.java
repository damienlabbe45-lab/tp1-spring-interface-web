package com.example.spring_tuto_interface_web;

import spring_shop_jpa.dao.CategoryRepository;
import utils.ScannerUtils;

import java.util.LinkedHashMap;
import java.util.Map;

import static utils.ScannerUtils.consumeLine;

public class CategoryRoutes {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();

    public CategoryRoutes(CategoryRepository categoryRepo) {
        routes.put("23", new MenuOption("Catégories - Lister triées par nom (A-Z)",
                () -> DisplayHelper.printList(categoryRepo.readAllByOrderByNameAsc())));
        routes.put("24", new MenuOption("Catégories - Lister triées par nom (Z-A)",
                () -> DisplayHelper.printList(categoryRepo.readAllByOrderByNameDesc())));
        routes.put("25", new MenuOption("Catégories - Rechercher par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie : ");
            consumeLine();
            DisplayHelper.printItems(categoryRepo.findById(id));
        }));
        routes.put("26", new MenuOption("Catégories - Rechercher par nom", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            DisplayHelper.printItems(categoryRepo.findCategoryByName(name));
        }));
        routes.put("27", new MenuOption("Catégories - Trouver ID par nom", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            DisplayHelper.printItems(categoryRepo.findCategoryIdByName(name));
        }));
        routes.put("28", new MenuOption("Catégories - Insérer une catégorie", () -> {
            String name = ScannerUtils.getString("Nom de la catégorie : ");
            categoryRepo.insertCategory(name);
            System.out.println("Catégorie insérée.");
        }));
        routes.put("29", new MenuOption("Catégories - Modifier le nom par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie : ");
            consumeLine();
            String name = ScannerUtils.getString("Nouveau nom : ");
            categoryRepo.UpdateCategoryById(id, name);
            System.out.println("Catégorie mise à jour.");
        }));
        routes.put("30", new MenuOption("Catégories - Supprimer une catégorie par ID", () -> {
            long id = ScannerUtils.getLong("ID de la catégorie à supprimer : ");
            consumeLine();
            categoryRepo.deleteById(id);
            System.out.println("Catégorie supprimée (si existante).");
        }));
    }

    public Map<String, MenuOption> getRoutes() {
        return routes;
    }


}
