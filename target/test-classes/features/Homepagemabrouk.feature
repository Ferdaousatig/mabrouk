Feature: mabrouk home page
Scenario: acceder a la page sous menu
 
 Given utilisteur est sur la page d acceuil
 When utilisateur survolle sur le menu "Femme" et clique sur le sous menu "Chemises & Blouses"
 Then utilisateur est dirige vers la page qui contient "Chemises & Blouses"

