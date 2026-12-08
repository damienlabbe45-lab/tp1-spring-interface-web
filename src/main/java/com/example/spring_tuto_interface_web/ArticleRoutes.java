package com.example.spring_tuto_interface_web;

import spring_shop_jpa.dao.ArticleRepository;
import spring_shop_jpa.dao.CategoryRepository;
import spring_shop_jpa.entities.Category;
import utils.PaginatorApp;
import utils.ScannerUtils;

import java.util.LinkedHashMap;
import java.util.Map;

import static utils.ScannerUtils.consumeLine;

public class ArticleRoutes {
    private final Map<String, MenuOption> routes = new LinkedHashMap<>();

    public ArticleRoutes(ArticleRepository articleRepo, CategoryRepository categoryRepo) {
        routes.put("1", new MenuOption("Articles - Lister tous (findAll)",
                () -> DisplayHelper.printList(articleRepo.findAll())));
        routes.put("2", new MenuOption("Articles - Lister tous via @Query (getAll)",
                () -> DisplayHelper.printList(articleRepo.getAll())));
        routes.put("3", new MenuOption("Articles - Navigation paginée", () -> {
            int pageSize = (int) ScannerUtils.getLong("Taille de page : ");
            consumeLine();
            new PaginatorApp(0, 1, pageSize).navigate(articleRepo::findAll);
        }));
        routes.put("4", new MenuOption("Articles - Rechercher par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article : ");
            consumeLine();
            DisplayHelper.printItems(articleRepo.findById(id));
        }));
        routes.put("5", new MenuOption("Articles - Rechercher par marque exacte", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            DisplayHelper.printList(articleRepo.findByBrand(brand));
        }));
        routes.put("6", new MenuOption("Articles - Premier article par marque", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            DisplayHelper.printItems(articleRepo.findFirstByBrand(brand));
        }));
        routes.put("7", new MenuOption("Articles - Rechercher par marque (contient)", () -> {
            String brandPart = ScannerUtils.getString("Extrait de marque : ");
            DisplayHelper.printList(articleRepo.findByBrandContains(brandPart));
        }));
        routes.put("8", new MenuOption("Articles - Rechercher par catégorie (ID)", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                DisplayHelper.printList(articleRepo.findByCategory(category));
            }
        }));
        routes.put("9", new MenuOption("Articles - Rechercher par catégorie (ID) et marque", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                String brand = ScannerUtils.getString("Marque : ");
                DisplayHelper.printList(articleRepo.findByCategoryAndBrand(category, brand));
            }
        }));
        routes.put("10", new MenuOption("Articles - Rechercher par nom de catégorie (contient)", () -> {
            String catPart = ScannerUtils.getString("Extrait nom catégorie : ");
            DisplayHelper.printList(articleRepo.findByCategoryNameContains(catPart));
        }));
        routes.put("11", new MenuOption("Articles - Catégorie (contient) et marque (contient)", () -> {
            String catPart = ScannerUtils.getString("Extrait nom catégorie : ");
            String brandPart = ScannerUtils.getString("Extrait de marque : ");
            DisplayHelper.printList(articleRepo.findByCategoryNameAndBrandContains(catPart, brandPart));
        }));
        routes.put("12", new MenuOption("Articles - Rechercher par prix exact", () -> {
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPrice(price));
        }));
        routes.put("13", new MenuOption("Articles - Prix supérieur à", () -> {
            double price = ScannerUtils.getDouble("Prix minimum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPriceGreaterThan(price));
        }));
        routes.put("14", new MenuOption("Articles - Prix inférieur à", () -> {
            double price = ScannerUtils.getDouble("Prix maximum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByPriceLessThan(price));
        }));
        routes.put("15", new MenuOption("Articles - Marque et prix exact", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByBrandAndPrice(brand, price));
        }));
        routes.put("16", new MenuOption("Articles - Catégorie (ID) et prix exact", () -> {
            Category category = promptCategoryById(categoryRepo);
            if (category != null) {
                double price = ScannerUtils.getDouble("Prix : ");
                consumeLine();
                DisplayHelper.printList(articleRepo.findByCategoryAndPrice(category, price));
            }
        }));
        routes.put("17", new MenuOption("Articles - Marque et prix supérieur à", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            double price = ScannerUtils.getDouble("Prix minimum : ");
            consumeLine();
            DisplayHelper.printList(articleRepo.findByBrandAndPriceGreaterThan(brand, price));
        }));
        routes.put("18", new MenuOption("Articles - Recherche marque ou description", () -> {
            String value = ScannerUtils.getString("Mot-clé : ");
            DisplayHelper.printList(articleRepo.findByBrandContainsOrDescriptionContains(value));
        }));
        routes.put("19", new MenuOption("Articles - Trouver ID par nom", () -> {
            String name = ScannerUtils.getString("Nom de l'article : ");
            DisplayHelper.printItems(articleRepo.findArticleIdByName(name));
        }));
        routes.put("20", new MenuOption("Articles - Insérer un article", () -> {
            String brand = ScannerUtils.getString("Marque : ");
            String description = ScannerUtils.getString("Description : ");
            String name = ScannerUtils.getString("Nom : ");
            long categoryId = ScannerUtils.getLong("ID catégorie : ");
            double price = ScannerUtils.getDouble("Prix : ");
            consumeLine();
            articleRepo.insertArticle(brand, description, name, categoryId, price);
            System.out.println("Article inséré.");
        }));
        routes.put("21", new MenuOption("Articles - Modifier un article par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article : ");
            consumeLine();
            String name = ScannerUtils.getString("Nouveau nom : ");
            String brand = ScannerUtils.getString("Nouvelle marque : ");
            String description = ScannerUtils.getString("Nouvelle description : ");
            double price = ScannerUtils.getDouble("Nouveau prix : ");
            consumeLine();
            articleRepo.updateArticle(description, brand, name, price, id);
            System.out.println("Article mis à jour.");
        }));
        routes.put("22", new MenuOption("Articles - Supprimer un article par ID", () -> {
            long id = ScannerUtils.getLong("ID de l'article à supprimer : ");
            consumeLine();
            articleRepo.deleteById(id);
            System.out.println("Article supprimé (si existant).");
        }));
    }

    public Map<String, MenuOption> getRoutes() {
        return routes;
    }

    private Category promptCategoryById(CategoryRepository categoryRepo) {
        long id = ScannerUtils.getLong("ID de la catégorie : ");
        consumeLine();
        Category category = categoryRepo.findById(id);
        if (category == null) {
            System.out.println("Catégorie introuvable.");
        }
        return category;
    }
}
