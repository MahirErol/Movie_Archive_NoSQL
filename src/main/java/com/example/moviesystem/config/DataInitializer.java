package com.example.moviesystem.config;

import com.example.moviesystem.entity.*;
import com.example.moviesystem.enums.ContentType;
import com.example.moviesystem.enums.WatchStatus;
import com.example.moviesystem.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final GenreRepository genreRepository;
    private final ContentRepository contentRepository;
    private final SeasonRepository seasonRepository;
    private final EpisodeRepository episodeRepository;
    private final ReviewRepository reviewRepository;
    private final FavoriteRepository favoriteRepository;
    private final WatchlistRepository watchlistRepository;

    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
            initRoles();
            initUsers();
            initGenres();
            initContentsAndRelations();
        };
    }

    private void initRoles() {
        if (roleRepository.count() == 0) {
            Role admin = Role.builder().name("ROLE_ADMIN").build();
            Role user = Role.builder().name("ROLE_USER").build();
            roleRepository.saveAll(List.of(admin, user));
        }
    }

    private void initUsers() {
        if (userRepository.count() == 0) {
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseThrow();
            Role userRole = roleRepository.findByName("ROLE_USER").orElseThrow();

            User admin = User.builder()
                    .username("admin")
                    .email("admin@gmail.com")
                    .password(passwordEncoder.encode("123456"))
                    .enabled(true)
                    .roles(new HashSet<>(Set.of(adminRole)))
                    .build();

            User user1 = User.builder()
                    .username("user1")
                    .email("user1@example.com")
                    .password(passwordEncoder.encode("123456"))
                    .enabled(true)
                    .roles(new HashSet<>(Set.of(userRole)))
                    .build();

            User user2 = User.builder()
                    .username("user2")
                    .email("user2@example.com")
                    .password(passwordEncoder.encode("123456"))
                    .enabled(true)
                    .roles(new HashSet<>(Set.of(userRole)))
                    .build();

            userRepository.saveAll(List.of(admin, user1, user2));
        }
    }

    private void initGenres() {
        if (genreRepository.count() == 0) {
            List<String> names = List.of("Action", "Drama", "Sci-Fi", "Thriller", "Fantasy");
            names.forEach(n -> genreRepository.save(Genre.builder().name(n).build()));
        }
    }

    private void initContentsAndRelations() {
        if (contentRepository.count() > 0) {
            return;
        }

        Genre action = genreRepository.findByName("Action").orElseThrow();
        Genre drama = genreRepository.findByName("Drama").orElseThrow();
        Genre scifi = genreRepository.findByName("Sci-Fi").orElseThrow();
        Genre thriller = genreRepository.findByName("Thriller").orElseThrow();
        Genre fantasy = genreRepository.findByName("Fantasy").orElseThrow();

        Content inception = Content.builder()
                .title("Inception")
                .description("Rüya içinde rüya konseptiyle zihin bükücü bir bilimkurgu filmi.")
                .releaseYear(2010)
                .duration(148)
                .type(ContentType.MOVIE)
                .imdbScore(8.8)
                .posterUrl("https://image.tmdb.org/t/p/w500/qmDpIHrmpJINaRKAfWQfftjCdyi.jpg")
                .genres(new HashSet<>(Set.of(action, scifi, thriller)))
                .build();

        Content interstellar = Content.builder()
                .title("Interstellar")
                .description("İnsanlığın geleceği için yıldızlararası bir yolculuk.")
                .releaseYear(2014)
                .duration(169)
                .type(ContentType.MOVIE)
                .imdbScore(8.6)
                .posterUrl("https://image.tmdb.org/t/p/w500/rAiYTfKGqDCRIIqoNMq8J3n0a6g.jpg")
                .genres(new HashSet<>(Set.of(drama, scifi)))
                .build();

        Content darkKnight = Content.builder()
                .title("The Dark Knight")
                .description("Batman ve Joker arasındaki efsanevi mücadele.")
                .releaseYear(2008)
                .duration(152)
                .type(ContentType.MOVIE)
                .imdbScore(9.0)
                .posterUrl("https://image.tmdb.org/t/p/w500/qJ2tW6WMUDux911r6m7haRef0WH.jpg")
                .genres(new HashSet<>(Set.of(action, thriller)))
                .build();

        Content matrix = Content.builder()
                .title("The Matrix")
                .description("Gerçeklik algısını sorgulatan kült bilimkurgu.")
                .releaseYear(1999)
                .duration(136)
                .type(ContentType.MOVIE)
                .imdbScore(8.7)
                .posterUrl("https://image.tmdb.org/t/p/w500/f89U3ADr1oiB1s9GkdPOEpXUk5H.jpg")
                .genres(new HashSet<>(Set.of(action, scifi)))
                .build();

        Content breakingBad = Content.builder()
                .title("Breaking Bad")
                .description("Kimya öğretmeni Walter White'ın karanlık dönüşüm hikayesi.")
                .releaseYear(2008)
                .duration(47)
                .type(ContentType.SERIES)
                .imdbScore(9.5)
                .posterUrl("https://image.tmdb.org/t/p/w500/ggFHVNu6YYI5L9pCfOacjizRGt.jpg")
                .genres(new HashSet<>(Set.of(drama, thriller)))
                .build();

        Content strangerThings = Content.builder()
                .title("Stranger Things")
                .description("80'ler atmosferinde doğaüstü olaylar ve kaybolan bir çocuk.")
                .releaseYear(2016)
                .duration(50)
                .type(ContentType.SERIES)
                .imdbScore(8.7)
                .posterUrl("https://image.tmdb.org/t/p/w500/x2LSRK2Cm7MZhjluni1msVJ3wDF.jpg")
                .genres(new HashSet<>(Set.of(drama, fantasy, thriller)))
                .build();

        Content got = Content.builder()
                .title("Game of Thrones")
                .description("Demir Taht için verilen destansı mücadele.")
                .releaseYear(2011)
                .duration(57)
                .type(ContentType.SERIES)
                .imdbScore(9.2)
                .posterUrl("https://image.tmdb.org/t/p/w500/u3bZgnGQ9T01sWNhyveQz0wH0Hl.jpg")
                .genres(new HashSet<>(Set.of(drama, fantasy)))
                .build();

        Content parasite = Content.builder()
                .title("Parasite")
                .description("Sınıf çatışmasını çarpıcı bir dille anlatan Güney Kore filmi.")
                .releaseYear(2019)
                .duration(132)
                .type(ContentType.MOVIE)
                .imdbScore(8.5)
                .posterUrl("https://image.tmdb.org/t/p/w500/7IiTTgloJzvGI1TAYymCfbfl3vT.jpg")
                .genres(new HashSet<>(Set.of(drama, thriller)))
                .build();

        contentRepository.saveAll(List.of(
                inception, interstellar, darkKnight, matrix,
                breakingBad, strangerThings, got, parasite
        ));

        initSeasonsAndEpisodes(breakingBad, strangerThings);
        initReviewsFavoritesWatchlist();
    }

    private void initSeasonsAndEpisodes(Content breakingBad, Content strangerThings) {
        if (seasonRepository.count() > 0 || episodeRepository.count() > 0) {
            return;
        }

        // Breaking Bad - 2 sezon, her biri 2 bölüm
        Season bbS1 = Season.builder()
                .content(breakingBad)
                .seasonNumber(1)
                .build();
        Season bbS2 = Season.builder()
                .content(breakingBad)
                .seasonNumber(2)
                .build();

        // Stranger Things - 2 sezon, her biri 3 bölüm
        Season stS1 = Season.builder()
                .content(strangerThings)
                .seasonNumber(1)
                .build();
        Season stS2 = Season.builder()
                .content(strangerThings)
                .seasonNumber(2)
                .build();

        seasonRepository.saveAll(List.of(bbS1, bbS2, stS1, stS2));

        List<Episode> episodes = Arrays.asList(
                Episode.builder().season(bbS1).episodeNumber(1).title("Pilot").duration(58).build(),
                Episode.builder().season(bbS1).episodeNumber(2).title("Cat's in the Bag...").duration(48).build(),
                Episode.builder().season(bbS2).episodeNumber(1).title("Seven Thirty-Seven").duration(47).build(),
                Episode.builder().season(bbS2).episodeNumber(2).title("Grilled").duration(47).build(),

                Episode.builder().season(stS1).episodeNumber(1).title("Chapter One: The Vanishing of Will Byers").duration(47).build(),
                Episode.builder().season(stS1).episodeNumber(2).title("Chapter Two: The Weirdo on Maple Street").duration(55).build(),
                Episode.builder().season(stS1).episodeNumber(3).title("Chapter Three: Holly, Jolly").duration(51).build(),
                Episode.builder().season(stS2).episodeNumber(1).title("MADMAX").duration(48).build(),
                Episode.builder().season(stS2).episodeNumber(2).title("Trick or Treat, Freak").duration(56).build(),
                Episode.builder().season(stS2).episodeNumber(3).title("The Pollywog").duration(51).build()
        );

        episodeRepository.saveAll(episodes);
    }

    private void initReviewsFavoritesWatchlist() {
        if (reviewRepository.count() > 0
                || favoriteRepository.count() > 0
                || watchlistRepository.count() > 0) {
            return;
        }

        List<User> users = userRepository.findAll();
        List<Content> contents = contentRepository.findAll();
        if (users.size() < 2 || contents.size() < 3) {
            return;
        }

        User admin = users.stream().filter(u -> u.getEmail().equals("admin@gmail.com")).findFirst().orElse(users.get(0));
        User user1 = users.stream().filter(u -> u.getUsername().equals("user1")).findFirst().orElse(users.get(1));
        User user2 = users.stream().filter(u -> u.getUsername().equals("user2")).findFirst().orElse(users.get(2));

        Content inception = contents.stream().filter(c -> "Inception".equals(c.getTitle())).findFirst().orElse(contents.get(0));
        Content interstellar = contents.stream().filter(c -> "Interstellar".equals(c.getTitle())).findFirst().orElse(contents.get(1));
        Content breakingBad = contents.stream().filter(c -> "Breaking Bad".equals(c.getTitle())).findFirst().orElse(contents.get(2));

        // Reviews
        Review r1 = Review.builder()
                .user(user1)
                .content(inception)
                .rating(9)
                .comment("Senaryo ve görsellik harika, tekrar tekrar izlenir.")
                .build();
        Review r2 = Review.builder()
                .user(user2)
                .content(interstellar)
                .rating(10)
                .comment("Müthiş bir bilimkurgu deneyimi, müzikler efsane.")
                .build();
        Review r3 = Review.builder()
                .user(admin)
                .content(breakingBad)
                .rating(10)
                .comment("Televizyon tarihinin en iyi dizilerinden biri.")
                .build();

        reviewRepository.saveAll(List.of(r1, r2, r3));

        // Favorites
        Favorite f1 = Favorite.builder()
                .user(user1)
                .content(inception)
                .build();
        Favorite f2 = Favorite.builder()
                .user(user1)
                .content(breakingBad)
                .build();
        Favorite f3 = Favorite.builder()
                .user(user2)
                .content(interstellar)
                .build();
        favoriteRepository.saveAll(List.of(f1, f2, f3));

        // Watchlist
        Watchlist w1 = Watchlist.builder()
                .user(user1)
                .content(interstellar)
                .status(WatchStatus.PLAN_TO_WATCH)
                .build();
        Watchlist w2 = Watchlist.builder()
                .user(user1)
                .content(breakingBad)
                .status(WatchStatus.WATCHING)
                .build();
        Watchlist w3 = Watchlist.builder()
                .user(user2)
                .content(inception)
                .status(WatchStatus.COMPLETED)
                .build();

        watchlistRepository.saveAll(List.of(w1, w2, w3));
    }
}

