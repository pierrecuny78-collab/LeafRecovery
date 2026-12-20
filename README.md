# LeafRecovery

Sas générique de récupération : tout fichier ou lien partagé depuis n'importe
quelle application arrive ici, se classe (catégories, favoris, étiquettes,
recherche, récents, aléatoire, corbeille restaurable), puis repart vers le
Leaf spécialisé (LeafPinterestRecovery, LeafInstagramRecovery, LeafMeme,
LeafGIF) par partage ou export JSON au format `leaf-pinterest-exchange`.
Import de fichiers de tous types et de JSON, santé de la bibliothèque
(doublons, fichiers manquants), thème clair/sombre.

Territoire distinct des bibliothèques spécialisées : LeafRecovery ne remplace
ni LeafInstagramRecovery, ni LeafYoutubeRecovery, ni LeafPinterestRecovery.
Données locales (format historique `db` conservé), originaux jamais modifiés.
Aucun scraping ni téléchargement contourné.

Nouveautés 0.3.0 : actions groupées sur la sélection (classer/favoris/corbeille), doublons exacts vers corbeille, vider/restaurer la corbeille, auto-classement des « À classer », filtres par source, tris taille/favoris/source, plusieurs liens collés d'un coup, import JSON multiple, export de la sélection affichée, rapport partageable, pagination 40 (20 en mode calme), miniatures en pool borné + cache 40, recherche différée, mode calme, barre basse redondante retirée. Format `db` inchangé, originaux intacts.
