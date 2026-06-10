# Réponses aux questions théoriques - Évaluation Java Avancé

## PARTIE 01 : Design Patterns

### 1.A : Singleton — Le serveur de jeu

**1. Pourquoi le mot-clé `volatile` est-il indispensable sur l'instance dans le Double-Checked Locking ?**

Le mot-clé `volatile` est obligatoire pour empêcher le réordonnancement des instructions par le compilateur ou le processeur lors de la création de l'objet. 
Sans `volatile` un thread pourrait voir l'instance comme non nulle (mémoire allouée) avant que le constructeur n'ait fini de s'exécuter complètement. Si un second thread arrive à ce moment-là, il recevrait une instance instable et incomplète ce qui provoquerait des bugs ou des crashs intermittents en environnement multi-threadé.

**2. Donne une alternative plus simple et tout aussi thread-safe en Java. Pourquoi est-elle préférable ?**

L'alternative la plus simple est le **"Bill Pugh Singleton"** (qui utilise une classe interne statique), ou directement l'initialisation statique classique (Eager Initialization) si le coût de création n'est pas un problème.

Exemple (Holder) :
```java
public class GameServer {
    private GameServer() {}
    
    private static class Holder {
        private static final GameServer INSTANCE = new GameServer();
    }
    
    public static GameServer getInstance() {
        return Holder.INSTANCE;
    }
}
```

### § 1.F : State — Le personnage et ses états

**3. Quelle est la différence entre le pattern State et un simple if/else sur un attribut enum ? Donne un avantage concret du State dans ce contexte.**

* **Le if/else (avec enum) :** On se retrouve avec des gros blocs de `if (etat == MORT)` ou `else if (etat == EMPOISONNE)` copiés-collés dans TOUTES les méthodes du personnage (attaquer, courir, parler...) C'est lourd super dur à lire et on s'y perd vite.
* **Le pattern State :** On vire tous les `if`. À la place, on crée une classe propre pour chaque état (une classe `EtatVivant`, une classe `EtatMort`, etc.). Le personnage a juste à appeler l'état en cours, et c'est la classe de cet état qui fait le boulot.

**Avantage concret :**
C'est beaucoup plus propre pour ajouter des choses plus tard. Si demain on veut rajouter un état "Gelé" dans le jeu, on crée juste une nouvelle classe `EtatGele`. On n'a pas besoin de toucher à la classe du personnage, et on prend zéro risque de casser les états qui marchent déjà (comme l'état `Mort` ou `Vivant`).