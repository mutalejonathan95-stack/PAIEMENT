package net.jonathan;

import java.time.LocalDate;

enum StatutFacture{
    NON_PAYEE,
    PARTIELLE,
    PAYE,
}
enum StatutPaiment{
    ABOUTI,
    ECHEC,
    ANNULE,
}
    //1 creer la classe

class Etudiant {
        //creer les attributs
        private static int numeroOrdre;
        private static String matricule;
        private static String nomComplet;
        private static String numeroTelephone;
        private static String promotion;
        private static String filiere;

        // 3. creer le constructeur
        public Etudiant(int numeroOrdre, String matricule,
                        String nomComplet,
                        String numeroTelephone,
                        String promotion, String filiere) {
            Etudiant.numeroOrdre = numeroOrdre;
            Etudiant.matricule = matricule;
            Etudiant.nomComplet = nomComplet;
            Etudiant.numeroTelephone = numeroTelephone;
            Etudiant.promotion = promotion;
            Etudiant.filiere = filiere;
        }

        //4.creer les getters et setters
        int getNumeroOrdre() {
            return numeroOrdre;
        }

        public void setNumeroTelephone(int numeroOrdre) {
            Etudiant.numeroOrdre = numeroOrdre;
        }

        String getMatricule() {
            return matricule;
        }

        public void setMatricule(String matricule) {
            Etudiant.matricule = matricule;
        }

        String getNomComplet() {
            return nomComplet;
        }

        public void setNomComplet(String nomComplet) {
            Etudiant.nomComplet = nomComplet;
        }

        String numeroTelephone() {
            return numeroTelephone;
        }

        public void setNumeroTelephone(String numeroTelephone) {
            Etudiant.numeroTelephone = numeroTelephone;
        }

        String getFiliere() {
            return filiere;
        }

        public void setFiliere(String filiere) {
            Etudiant.filiere = filiere;
        }

        String getPromotion() {
            return promotion;
        }

        public void setPromotion(String promotion) {
            Etudiant.promotion = promotion;
        }
    }
    //1.creer la classe

        class Facture {

            private static String id;
            private static String periode;
            private static double montantTotal;
            private static double montantPaye;
            private static StatutFacture statut;
            private static String EtudiantId;
            private static StatutFacture Statut;

            public Facture(String id, String periode,
                           double montantTotal,double montantPaye,
                           StatutFacture statut,
                           String EtudiantId) {
                Facture.id = id;
                Facture.periode = periode;
                Facture.montantTotal = montantTotal;
                Facture.montantPaye = montantPaye;
                Statut = StatutFacture.NON_PAYEE;
                Facture.EtudiantId = EtudiantId;
            }

            String getId() {
                return id;
            }

            public void setId(String id) {
                Facture.id = id;
            }

            String getPeriode() {
                return periode;
            }

            public void setPeriode(String periode) {
                Facture.periode = periode;
            }

            double getMontantTotal() {
                return montantTotal;
            }

            public void setMontantTotal(double montantTotal) {
                Facture.montantTotal = montantTotal;
            }

            String getEtudiantId() {
                return EtudiantId;
            }

            public void setEtudiantId(String etudiantId) {
                EtudiantId = EtudiantId;
            }

            double getMontantPaye() {
                return montantPaye;
            }

            public void setMontantPaye(double montantPaye) {
                Facture.montantPaye = montantPaye;
            }

            StatutFacture getStatut() {
                return statut;
            }

            public void setStatut(StatutFacture statut) {
                Facture.statut = statut;
            }
        }

        //1.creer la classe de paiement
class facture{}

class Paiement {
    private static String id;
    private static LocalDate date;
    private static double montant;
    private static String methode;
    private static String statut;
    private static String referenceProvider;
    private static String factureId;

    public Paiement(String id, LocalDate date,
                    String methode, String statut,
                    String referenceProvider, String factureId) {
        Paiement.id = id;
        Paiement.date = date;
        Paiement.methode = methode;
        Paiement.statut = statut;
        Paiement.referenceProvider = referenceProvider;
        Paiement.factureId = factureId;

    }

    public static String getId() {
        return id;
    }

    public static void setId(String id) {
        Paiement.id = id;
    }

    public static LocalDate getDate() {
        return date;
    }

    public static void setDate(LocalDate date) {
        Paiement.date = date;
    }

    public static String getMethode() {
        return methode;
    }

    public static void setMethode(String methode) {
        Paiement.methode = methode;
    }

    public static String getStatut() {
        return statut;
    }

    public static void setStatut(String statut) {
        Paiement.statut = statut;
    }

    public static String getReferenceProvider() {
        return referenceProvider;
    }

    public static void setReferenceProvider(String referenceProvider) {
        Paiement.referenceProvider = referenceProvider;
    }

    double getMontant(double montant) {
        return montant = montant;
    }

    public static void setMontant(double montant) {
        Paiement.montant = montant;
    }

    public static String getFactureId() {
        return factureId;
    }

    public static void setFactureId(String factureId) {
        Paiement.factureId = factureId;
    }
}
class paymentRequest{
    private static String paiementId;
    private static double montant;
    private static String compte;

    public paymentRequest(String paiementId,double montant,String compte){
        paymentRequest.paiementId=paiementId;
        paymentRequest.montant=montant;
        paymentRequest.compte=compte;
    }
    public static String getPaiementId(){
        return paiementId;
    }
    public static void setPaiementId(String paiementId){
        paymentRequest.paiementId=paiementId;
    }
    public static double getMontant(){
        return montant;
    }
    public static void setMontant(){
        paymentRequest.montant=montant;
    }
    public static String getCompte(){
        return compte;
    }
    public static void setCompte(String compte){
        paymentRequest.compte=compte;
    }
}



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

    }
}
