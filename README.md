# Exercice 1 – Hiérarchie de comptes bancaires

## 1. Objectif pédagogique

- Comprendre l’**héritage en Java** avec une hiérarchie de comptes.
- Démontrer le **polymorphisme** à travers l’utilisation d’une référence de type parent pour accéder à une sous-classe.
- Implémenter des comportements spécifiques selon le type de compte : **Compte**, **CompteEpargne**, **CompteCourant**.

---

## 2. Fonctionnalités à implémenter

- **Compte** :
  - Attributs : `numero`, `solde`, compteur statique.
  - Méthodes :
    - `deposer(double montant)`
    - `retirer(double montant)` (avec vérification du solde)
    - `afficherDetails()`

- **CompteEpargne** :
  - Attribut : `tauxInteret`
  - Méthodes :
    - `appliquerInterets()`
    - Override `afficherDetails()`

- **CompteCourant** :
  - Attribut : `decouvertAutorise`
  - Méthodes :
    - Override `retirer(double montant)` (autorise découvert jusqu’à la limite)
    - Override `afficherDetails()`

- **Programme principal** :
  - Crée différents comptes.
  - Effectue des dépôts et retraits.
  - Applique les intérêts pour les comptes épargne.
  - Montre le polymorphisme avec une référence `Compte` pointant vers un `CompteEpargne`.

---

## 3. Points clés

- **Héritage** : `CompteEpargne` et `CompteCourant` héritent de `Compte` et ajoutent des comportements spécifiques.
- **Polymorphisme** : une variable de type `Compte` peut référencer un objet `CompteEpargne` ou `CompteCourant`.
- **Encapsulation** : les attributs `solde` et `numero` sont protégés ou privés pour sécuriser l’accès.
- **Méthodes redéfinies (override)** : `retirer` et `afficherDetails` adaptées selon le type de compte.
- **Compteur statique** : permet de générer automatiquement un numéro unique pour chaque compte.

---

## 4. Résultat attendu

<img width="1115" height="550" alt="TP51" src="https://github.com/user-attachments/assets/7cd7e92d-12aa-4efa-8217-b029eb1e3397" />

---

# Exercice 2 – Héritage et gestion d’un zoo avec tableau dynamique d’animaux

## 1. Objectif pédagogique

- Mettre en œuvre l’**héritage en Java** sans utiliser d’abstrait ni d’interface.
- Gérer un **tableau dynamique d’animaux** dans un zoo.
- Utiliser le **polymorphisme** pour stocker différents types d’animaux dans un même tableau et invoquer des méthodes spécifiques.

---

## 2. Fonctionnalités à implémenter

- **Animal (classe de base)** :
  - Attributs : `id` (statique), `nom`, `age`.
  - Méthodes :
    - `seDeplacer()`
    - `toString()`

- **Mammifere** :
  - Attribut : `couleurFourrure`
  - Méthodes :
    - `allaiter()`
    - Override `toString()`

- **Oiseau** :
  - Attribut : `envergure`
  - Méthodes :
    - `voler()`
    - Override `toString()`

- **Reptile** :
  - Attribut : `typeEcailles`
  - Méthodes :
    - `seChauffer()`
    - Override `toString()`

- **Zoo** :
  - Attributs : `animaux[]`, `nbAnimaux`
  - Méthodes :
    - `ajouterAnimal(Animal a)` (double la taille du tableau si plein)
    - `afficherTous()`

- **Main** :
  - Crée un zoo, ajoute ≥6 animaux pour tester l’agrandissement.
  - Appelle les méthodes spécifiques aux sous-classes.

---

## 3. Points clés

- **Héritage** : `Mammifere`, `Oiseau` et `Reptile` héritent de `Animal`.
- **Tableau dynamique** : le tableau double sa taille lorsqu’il est plein.
- **Polymorphisme** : toutes les références sont de type `Animal`, mais peuvent pointer vers différentes sous-classes.
- **Casting** : nécessaire pour appeler les méthodes spécifiques (`allaiter()`, `voler()`, `seChauffer()`).

---

## 4. Résultat attendu

<img width="1112" height="396" alt="TP52" src="https://github.com/user-attachments/assets/038c72a3-fd83-4415-b088-8f324bb6bb4e" />

---

# Exercice 3 – Parc de véhicules : Héritage, composition et gestion de flotte

## 1. Objectif pédagogique

- Modéliser une **hiérarchie multi-niveaux** de véhicules :
  - `Vehicule → Motorise → Voiture, Camion, Moto, VoitureElectrique`
- Utiliser une **classe de composition `Moteur`**.
- Gérer le **carburant ou batterie** sans lever d’exceptions.
- Créer une **classe Flotte** qui stocke dynamiquement les véhicules et calcule des statistiques (distance totale parcourue).

---

## 2. Fonctionnalités principales

- **Moteur** : type et puissance.
- **Vehicule** : identifiant unique, modèle.
- **Motorise** : moteur, niveau de carburant/batterie, km total, méthodes `demarrer()`, `rouler(km)`, `refuel()`.
- **Voiture** : nombre de portes, `klaxonner()`.
- **Camion** : capacité de charge, `charger(poids)`.
- **Moto** : cylindrée, `faireWheelie()`.
- **VoitureElectrique** : batterie, surcharge via `refuel(kWh)`.
- **Flotte** : tableau dynamique de véhicules, méthodes `ajouter()`, `afficherTous()`, `distanceTotale()`.

---

## 3. Points clés

- **Héritage** : `Motorise` hérite de `Vehicule` et sert de base pour tous les véhicules motorisés.
- **Composition** : `Motorise` contient un objet `Moteur`.
- **Polymorphisme** : toutes les références de `Flotte` sont de type `Vehicule` mais peuvent pointer vers différentes sous-classes.
- **Tableau dynamique** : la flotte double sa capacité lorsqu’elle est pleine.
- **Gestion de carburant/batterie** : avertissement si insuffisant lors d’un trajet.

---

## 4. Résultat attendu

<img width="1115" height="513" alt="TP53" src="https://github.com/user-attachments/assets/987ab920-e025-4571-b662-ad7e4c86e9db" />

---

# Exercice 4 : Gestion d'une Bibliothèque
### Objectif

Implémenter en Java la gestion d’une bibliothèque de documents via un tableau dynamique.

Appliquer l’encapsulation et l’auto-incrémentation pour l’identifiant numEnreg.

Fournir des opérations de base : ajouter, supprimer, rechercher et afficher documents et auteurs.

Créer une interface console simple avec un menu pour interagir avec la bibliothèque.

---


### Points clés

Document : titre, auteur, numEnreg auto-incrémenté, toString() redéfini.

Bibliotheque : tableau dynamique de documents, méthodes :

ajouter(Document doc) → boolean

supprimer(Document doc) → boolean

document(int numEnreg) → Document

afficherDocuments() → void

afficherAuteurs() → void

Menu console : ajoute, supprime, affiche documents/auteurs et quitte.

---

### Résultat attendu 

<img width="1016" height="802" alt="TP54" src="https://github.com/user-attachments/assets/b90cd5b8-ecd8-468c-a83e-69da1cc69429" />


