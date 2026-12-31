# Home Care API

API REST de gestion pour un service d'aide à domicile. Elle permet aujourd'hui
de gérer les bénéficiaires ; les aidants et leurs interventions viendront ensuite.

Elle est destinée aux administrateurs, aux coordinateurs et aux aidants de la structure.

Les données traitées concernent des personnes souvent vulnérables. Or les outils
de reconnaissance, de scan et d'exploitation sont aujourd'hui accessibles à tous,
notamment avec l'IA. La sécurité est donc un axe central du projet : elle est
intégrée étape par étape (voir les fonctionnalités à venir).

## Stack technique

- Java 21 / Spring Boot 4.2
- Spring Data JPA + MySQL + Liquibase
- Docker Compose (base de données)
- Lombok
- Maven

## Fonctionnalités

| Module | Statut |
|---|---|
| Bénéficiaires (CRUD) | ✅ Terminé |
| Aidants | 🔜 À venir |
| Interventions | 🔜 À venir |
| Authentification JWT | 🔜 À venir |
| Contrôle d'accès par rôle (RBAC) | 🔜 À venir |
| Rate limiting (Bucket4j) | 🔜 À venir |
| Journal d'audit RGPD | 🔜 À venir |

## Sécurité — mesures déjà en place

- Entités JPA protégées : identifiant non modifiable après création (`@Setter(AccessLevel.NONE)` sur `id`), constructeur vide restreint (`PROTECTED`) pour éviter toute instanciation incontrôlée
- Pas de @Data sur les entités, pour éviter un toString généré qui exposerait des données personnelles dans les logs.
- DTO immuables (`record`) pour séparer strictement les données exposées via l'API des entités internes
- Stack traces exclues des réponses d'erreur (spring.web.error.include-stacktrace=never)
- Secrets (identifiants base de données) externalisés via variables d'environnement, jamais commités dans le code

## Endpoints

| Verbe | URL | Description | Succès |                                                                                                                                                                                           
|---|---|---|---|
| GET | `/api/ping` | Vérifier que l'API répond | 200 |                                                                                                                                                                          
| POST | `/api/beneficiaires` | Créer un bénéficiaire | 201 |                                                                                                                                                                    
| GET | `/api/beneficiaires` | Lister les bénéficiaires | 200 |                                                                                                                                                                  
| GET | `/api/beneficiaires/{id}` | Consulter un bénéficiaire | 200 |                                                                                                                                                            
| PUT | `/api/beneficiaires/{id}` | Remplacer un bénéficiaire | 200 |                                                                                                                                                            
| DELETE | `/api/beneficiaires/{id}` | Supprimer un bénéficiaire | 204 |

  ## Lancement du projet
  ### Prérequis
  - Java 21                                                                                                        
  - Docker / Docker Compose

  ### Démarrage
  ```bash                                                                                                                                                                                                                          
  cp .env.example .env        # puis adapter les valeurs                                            
  docker compose up -d                                                                                             
  set -a; source .env; set +a                                                                        
  ./mvnw spring-boot:run                                                                                                                                                                                                           
  ```
  L'API est alors disponible sur `http://localhost:8080`
  
## Auteur
  Essou Alengila