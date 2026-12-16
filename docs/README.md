# Mashup de films

Application distribuée qui combine les films vus et notés par l'utilisateur avec les informations de [TMDb](https://www.themoviedb.org/).

## Modules

| Module    | Rôle                                                                              |
|-----------|-----------------------------------------------------------------------------------|
| `model`   | Films vus (date et note), gardés en mémoire et initialisés par `movies_100.json`  |
| `thrift`  | Service Thrift qui expose le modèle, et son client                                |
| `tmdb`    | Client de l'API TMDb                                                              |
| `virtual` | Service REST qui fusionne les informations de Thrift et de TMDb                   |
| `client`  | Client en ligne de commande                                                       |

```
client ── REST ──> virtual ── Thrift ──> thrift ──> model
   │                  └────── HTTP ────> TMDb
   └───── Thrift (ajout d'un film) ────> thrift
```

## Prérequis

- JDK 21
- Le compilateur Thrift 0.19.0, installé dans `/usr/bin/thrift` (chemin configuré dans `../thrift/build.gradle`)
- Une clé d'API TMDb, dans un fichier `.env` à la racine du projet :

```
TMDB_API_KEY=votre_cle
```

Le code Java de `../thrift/generated` n'est pas versionné : il est généré à la compilation à partir de `../src/main/thrift/movie.thrift`.

## Lancement

Démarrer les services sur le port 8080, qui doit être libre :

```
./gradlew farmRun
```

Puis, dans un autre terminal, démarrer le client :

```
./gradlew -q --console=plain :client:run
```

Les films ajoutés sont perdus à l'arrêt du serveur.

## Service REST

`GET http://localhost:8080/virtual/movies?title=The+Godfather`

| Code | Signification                                |
|------|----------------------------------------------|
| 200  | Film trouvé                                  |
| 400  | Titre vide                                   |
| 404  | Film absent du modèle ou de TMDb             |
| 502  | Service Thrift ou TMDb indisponible          |

## Compilation et tests

```
./gradlew build
```
