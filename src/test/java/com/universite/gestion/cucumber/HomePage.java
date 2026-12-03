package com.universite.gestion.cucumber;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Page Object : regroupe les localisateurs et les actions de la page d'accueil. */
public class HomePage {

    private static final By NOM = By.id("nom");
    private static final By EMAIL = By.id("email");
    private static final By AJOUTER = By.id("ajouter");
    private static final By MESSAGE = By.id("message");
    private static final By ETUDIANTS = By.cssSelector("#liste .etudiant");

    private final WebDriver driver;
    private final String baseUrl;

    public HomePage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
    }

    public void ouvrir() {
        driver.get(baseUrl);
    }

    public void recharger() {
        driver.navigate().refresh();
    }

    public void ajouter(String nom, String email) {
        saisir(NOM, nom);
        saisir(EMAIL, email);
        driver.findElement(AJOUTER).click();
    }

    public List<String> noms() {
        return driver.findElements(ETUDIANTS).stream().map(WebElement::getText).toList();
    }

    public void attendreEtudiant(String nom) {
        attendre().until(d -> noms().stream().anyMatch(texte -> texte.contains(nom)));
    }

    public void attendreMessage(String message) {
        attendre().until(d -> message.equals(d.findElement(MESSAGE).getText()));
    }

    private void saisir(By champ, String valeur) {
        if (!valeur.isEmpty()) {
            driver.findElement(champ).sendKeys(valeur);
        }
    }

    private WebDriverWait attendre() {
        return new WebDriverWait(driver, Duration.ofSeconds(5));
    }
}