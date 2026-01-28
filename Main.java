import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // ===== Affichage du titre du programme =====
        System.out.println("Bibliotheaue System ");

        // ===== Scanner pour lire le choix de l'utilisateur =====
        Scanner input = new Scanner(System.in);

        // ===== Menu principal =====
        System.out.println(
            "1-See Books\n" +
            "2-add Book\n" +
            "3-delete Book\n" +
            "4-emprunt Books\n" +
            "5-return Book\n" +
            "6-See author info\n" +
            "8-place info\n" +
            "9-house info"
        );

        // ===== Lecture du choix =====
        int choice = input.nextInt();

        // ===== Initialisation des objets (données de départ) =====

        // Création de la bibliothèque
        Bibliotheque b = new Bibliotheque();

        // Création des auteurs
        Author moh   = new Author("moh", 18, "Alg");
        Author karim = new Author("karim", 1, "Deutch");
        Author ahmed = new Author("ahmed", 188, "France");

        // Création des lecteurs
        Lecteur mh   = new Lecteur("moh", 18);
        Lecteur karm = new Lecteur("karim", 1);
        Lecteur ahed = new Lecteur("ahmed", 188);

        // Création des maisons (House)
        House Alger = new House("Alger", 1);
        House Oran  = new House("Oran", 6);

        // Création des places
        Place A = new Place(1, "A", 2, 6);
        Place B = new Place(1, "B", 6, 9);

        // Création des livres
        Book Jijo ;
        Jijo = new Comic("Quran", ahmed, 2025, Oran, A, 9);
        Book Arabe ;
     Arabe = new Historybook("Arabe", karim, 2025, Oran, A, 99);
          Book Mokadima ;
    Mokadima   = new Historybook("Quran", ahmed, 2025, Oran, A, 999);
        Book gogo;
        gogo = new Comic("Arabe", karim, 2025, Oran, A, 98);

        // ===== Ajout des objets dans la bibliothèque =====
        b.add(Arabe);
        b.add(Jijo);
  b.add(Mokadima);
        b.add(gogo);



        b.add(karim);
        b.add(moh);
        b.add(ahmed);

        b.add(Alger);
        b.add(Oran);

        b.add(A);
        b.add(B);

        b.add(mh);
        b.add(karm);
        b.add(ahed);
b.getBooks();
        // Livre supplémentaire (pas encore ajouté)

        // ===== Traitement du choix utilisateur =====
     /*   switch (choice) {

            // 1️⃣ Afficher tous les livres
            case 1: {
                b.getBooks();
                break;
            }

            // 2️⃣ Ajouter un livre puis afficher la liste
            case 2: {
                // Normalement : on devrait demander les infos à l'utilisateur
                b.add(French);
                b.getBooks();
                break;
            }

            // 3️⃣ Supprimer un livre
            case 3: {
                b.remove(Arabe);
                b.getBooks();
                break;
            }

            // 4️⃣ Emprunter des livres
            case 4: {
                mh.borrowBook(Arabe);  // emprunt par objet
                mh.borrowBook(Quran);
                mh.borrowBook(99);     // emprunt par ID
                mh.borrowedBook();     // afficher les livres empruntés
                break;
            }

            // 5️⃣ Retourner un livre
            case 5: {
                mh.borrowBook(99); // ⚠️ ici logique j'ai utilise polymorphisme → devrait être returnBook()
                break;
            }

            // 6️⃣ Voir les livres d’un auteur (par ID)
            case 6: {
                b.authorbook(1);
                break;
            }

            // 7️⃣ Afficher les places
            case 7: {
                b.getPlace();
                break;
            }

            // 8️⃣ Afficher les maisons
            case 8: {
                b.getHouses();
                break;
            }

            // ❌ Choix invalide
            default: {
                System.out.println("invalid");
                break;
            }
        }
    }*/
}}
