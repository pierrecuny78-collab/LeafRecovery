# LeafRecovery

**LeafRecovery** est la boîte de réception multimédia centrale de l’écosystème Leaf. Il reçoit les contenus partagés depuis Android, conserve les vrais fichiers lorsqu’ils sont transmis, puis permet de les classer et de les distribuer vers les applications Leaf spécialisées.

## Architecture

- **LeafRecovery** : réception universelle, bibliothèque centrale, lecteur multimédia, catégories, partage et routage.
- **LeafPinterestRecovery** : bibliothèque spécialisée Pinterest.
- **LeafYoutubeRecovery** : bibliothèque spécialisée YouTube.
- **LeafInstagramRecovery** : bibliothèque spécialisée Instagram.

Les applications spécialisées restent autonomes. LeafRecovery est le point d’entrée commun et le centre de distribution, pas un remplacement de ces applications.

## Parcours principal

1. Depuis Pinterest, YouTube, Instagram, Facebook ou une autre application Android, choisir **Partager**, puis **LeafRecovery**.
2. Recevoir tous les éléments réellement transmis : fichiers, images, vidéos, texte et/ou URL.
3. Identifier la plateforme lorsque c’est possible et créer une fiche dans **Récents**.
4. Si un fichier média est transmis, le conserver localement, créer une miniature et proposer l’aperçu ou la lecture si le format est compatible.
5. Si seule une URL est transmise, conserver un élément de type **Lien** et proposer son ouverture. Ne jamais faire croire que la vidéo ou l’image a été téléchargée.
6. Ajouter titre, notes, étiquettes et catégorie, puis conserver l’élément dans LeafRecovery ou l’envoyer vers le Leaf spécialisé.
7. Afficher le résultat du transfert : en attente, transféré, échec ou application destinataire absente. Permettre de réessayer.

## Bibliothèque centrale

- Récents, grille visuelle et vue liste.
- Aperçu image plein écran et lecteur vidéo intégré pour les fichiers locaux compatibles.
- Recherche dans titre, description, URL, notes et étiquettes.
- Catégories et sous-catégories hiérarchiques : créer, renommer, déplacer, supprimer avec confirmation.
- Déplacement et partage de plusieurs éléments à la fois.
- Favoris et filtres par plateforme, type, date et état du transfert.
- Détection des doublons sans suppression automatique.
- Corbeille et restauration.
- Stockage configurable et sélecteur de dossier Android, y compris carte SD lorsque le système l’autorise.

## Routage vers les Leaf spécialisés

- Pinterest → LeafPinterestRecovery.
- YouTube → LeafYoutubeRecovery.
- Instagram → LeafInstagramRecovery.
- Les autres sources (Facebook, navigateur, fichiers…) restent dans la bibliothèque générale jusqu’au choix d’une destination.
- L’utilisateur peut choisir manuellement une destination si la détection est incertaine.
- Transfert par lot d’une sélection ou d’une catégorie entière.
- Le transfert inclut le fichier média quand il est disponible, ainsi que les métadonnées.
- Contrat d’échange versionné : identifiant unique, source, type (image/vidéo/lien/fichier), URI ou fichier copié, URL d’origine, titre, date, catégorie, étiquettes et identifiant de transfert.
- Le destinataire doit accuser réception pour que l’expéditeur puisse afficher « transféré ».

## Partage sortant

Partager un élément, plusieurs éléments, une collection ou une catégorie. Envoyer le fichier local lorsqu’il existe, ou l’URL d’origine lorsqu’il n’existe pas. Exporter une sélection ou une catégorie en ZIP avec manifeste JSON.

## Limites techniques et respect des plateformes

Android ne permet pas de lire automatiquement les sauvegardes privées ou l’historique interne des autres applications. Le parcours fiable est **Partager / Ouvrir avec**. Le contenu reçu dépend de ce que l’application source transmet : certaines transmettent un fichier, d’autres seulement un lien. Une URL YouTube, Instagram ou Pinterest ne donne pas automatiquement accès au fichier original. Toute synchronisation de compte doit utiliser les API officielles et leurs autorisations ; aucune protection ne doit être contournée.

## Sauvegarde et confidentialité

- Export/import JSON pour les métadonnées.
- Archive ZIP pour les fichiers et leur manifeste.
- Vérification d’intégrité lors de la restauration.
- Données locales par défaut ; aucun média privé envoyé vers un serveur sans consentement explicite.
- Permissions Android minimales ; jetons et clés API jamais stockés dans Git.

## Feuille de route

### V1 — utilisable
1. Réception Android de textes, liens, images et vidéos partagés.
2. Persistance locale des fichiers réellement reçus.
3. Récents, aperçus et lecteur local.
4. Catégories hiérarchiques, recherche, favoris et filtres.
5. Routage et transfert vérifié vers LeafPinterestRecovery.
6. Historique, gestion des erreurs et nouvelle tentative.
7. Export/import JSON et ZIP.

### V1.1 — écosystème
1. Même contrat de transfert dans LeafYoutubeRecovery et LeafInstagramRecovery.
2. Envoi par lot d’une sélection ou d’une catégorie.
3. Import via sélecteur Android et carte SD.
4. Détection des doublons et conversion non destructive.

### Plus tard
Synchronisation officielle des comptes si les API et autorisations le permettent ; collections partagées entre appareils avec un service sécurisé si nécessaire.

## Règle de qualité

Aucun bouton fictif. Chaque action doit fonctionner, afficher son résultat et gérer les erreurs. Aucun fichier ni catégorie ne doit disparaître silencieusement. Les bibliothèques spécialisées restent séparées, même lorsqu’un contenu peut être transféré entre elles.
