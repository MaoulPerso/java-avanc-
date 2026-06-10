package partie1;

interface CanalEnvoi { // (1 pt)
 void envoyer(String destinataire, String message);
}

// Implémente CanalEmail : affiche "[EMAIL] -> dest : message" (1 pt)
class CanalEmail implements CanalEnvoi {
    @Override
    public void envoyer(String destinataire, String message) {
        System.out.println("[EMAIL] -> " + destinataire + " : " + message);
    }
}

// Implémente CanalSMS : affiche "[SMS] -> dest : message" (1 pt)
class CanalSMS implements CanalEnvoi {
    @Override
    public void envoyer(String destinataire, String message) {
        System.out.println("[SMS] -> " + destinataire + " : " + message); 
    }
}

public abstract class Notification { // (1 pt)
 protected CanalEnvoi canal;
 public Notification(CanalEnvoi canal) { this.canal = canal; }
 public abstract void notifier(String destinataire, String contenu);
}
 
// Implémente NotificationUrgente : (1 pt)
// préfixe le contenu avec "[URGENT] "
class NotificationUrgente extends Notification {
    public NotificationUrgente(CanalEnvoi canal) { 
        super(canal);
    }

    @Override
    public void notifier(String destinataire, String contenu) {
        String messageUrgent = "[URGENT] " + contenu;
        this.canal.envoyer(destinataire, messageUrgent);
    }
}

// Implémente NotificationNormale : (1 pt)  
// envoie le contenu sans modification 
class NotificationNormale extends Notification {
    public NotificationNormale(CanalEnvoi canal) {
        super(canal);
    }

    @Override
    public void notifier(String destinataire, String contenu) {
        this.canal.envoyer(destinataire, contenu);
    }
}   
