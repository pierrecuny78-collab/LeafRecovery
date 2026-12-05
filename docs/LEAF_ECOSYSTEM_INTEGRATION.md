# LeafRecovery — intégration de l'écosystème Leaf

## Direction produit
LeafRecovery est le centre de découverte, de prévisualisation, de partage et de routage des contenus vers les applications Leaf spécialisées.

## Parcours cible
1. Rechercher un contenu par réseau ou par recherche globale.
2. Afficher une fiche de résultat (source, titre, miniature, auteur, date et lien lorsque disponibles).
3. Ouvrir un aperçu intégré lorsque l'API et les conditions du fournisseur le permettent.
4. Enregistrer une référence ou un média que l'utilisateur est autorisé à conserver.
5. Envoyer la fiche/le fichier via un contrat Leaf commun vers LeafYoutubeRecovery, LeafPinterestRecovery ou LeafInstagramRecovery.
6. Choisir la catégorie et la sous-catégorie de destination, avec création de « À classer » si nécessaire.

## Réseaux à prévoir
YouTube, Pinterest, Instagram, Reddit, TikTok, Facebook, X, Threads, Twitch, Vimeo, Dailymotion, Tumblr, Snapchat (liens/partages autorisés), ainsi que les sources web génériques.

## Contrat de partage Leaf
Données normalisées : sourceId, sourceName, canonicalUrl, title, description, thumbnailUrl, authorName, mediaType, sharedText, contentUri (facultatif), createdAt, destinationApp, tags.
Les URI de fichiers doivent conserver les autorisations temporaires de lecture. Si l'application source ne fournit qu'un lien, LeafRecovery transmet une référence et ne prétend pas posséder le média.

## Architecture de navigation
- Accueil : recherche globale, derniers contenus et raccourcis Leaf.
- Réseaux : onglets par source, résultats autorisés et filtres.
- Aperçu : détails, lecture/visite officielle, enregistrer, partager vers Leaf.
- Bibliothèque : collections, catégories hiérarchiques, favoris, historique, corbeille.
- Transferts : file d'attente, application cible, état et reprise.
- Applications : catalogue des applications Leaf, ouverture et gestion des raccourcis.
- LeafColour : palette commune et choix de thème.

## Sécurité et conformité
Utiliser les API officielles et les permissions accordées. Ne pas scraper des espaces privés, contourner les protections, ni télécharger des contenus protégés sans autorisation. YouTube : résultats API et lecteur officiel, pas de copie locale des vidéos sans autorisation écrite. Pinterest et Meta/Instagram : respecter OAuth, scopes et accès approuvés. Sans identifiants/API autorisés, proposer une recherche officielle externe et l'import via le menu Partager Android.

## Qualité attendue
Interface légère, peu de boutons, cartes lisibles, états vides utiles, erreurs explicites, mode hors connexion pour la bibliothèque locale, export/import JSON/ZIP et tests de partage SEND/SEND_MULTIPLE.
