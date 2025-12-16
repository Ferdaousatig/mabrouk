package Stepdef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Page.Homepage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Homepagemabroukstepdef {
 
	
	
	@Given("utilisteur est sur la page d acceuil")
	public void utilisteur_est_sur_la_page_d_acceuil() {
		Config.driver=new ChromeDriver();
		Config.maximizewindow();
		Config.driver.get("https://mabrouk.tn/categorie-produit/vetements-femmes/chemises-blouses/");
		
	}  
	@When("utilisateur survolle sur le menu {string} et clique sur le sous menu {string}")
	public void utilisateur_survolle_sur_le_menu_et_clique_sur_le_sous_menu(String menutitle, String submenutitle) {
		Homepage page= new Homepage ();
		page.clickonmenu(menutitle, submenutitle);
	    
	}
	@Then("utilisateur est dirige vers la page qui contient {string}")
	public void utilisateur_est_dirige_vers_la_page_qui_contient(String submenutitle) {
		Homepage page= new Homepage ();
		page.verif(submenutitle);
	}


}
