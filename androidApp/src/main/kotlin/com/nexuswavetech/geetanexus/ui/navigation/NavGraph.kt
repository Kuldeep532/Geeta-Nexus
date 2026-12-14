package com.nexuswavetech.geetanexus.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.nexuswavetech.geetanexus.ui.screens.*
import com.nexuswavetech.geetanexus.ui.viewmodel.AudioViewModel
import org.koin.androidx.compose.koinViewModel

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Scriptures : Screen("scriptures")
    object Chapters : Screen("chapters")
    object AiChat : Screen("ai_chat")
    object Quiz : Screen("quiz")
    object Notes : Screen("notes")
    object ReadingPlan : Screen("reading_plan")
    object Profile : Screen("profile")
    object More : Screen("more")
    object DeityIdentity : Screen("deity_identity")
    object Reading : Screen("reading")
    object Bookmarks : Screen("bookmarks")
    object Search : Screen("search")
    object Auth : Screen("auth")
    object Onboarding : Screen("onboarding")
    object ReadingHistory : Screen("reading_history")
    object MantraJapa : Screen("mantra_japa")
    object About : Screen("about")
    object Privacy : Screen("privacy_policy")
    object Terms : Screen("terms")

    object ScriptureDetail : Screen("scripture_detail/{scriptureType}") {
        fun route(type: String) = "scripture_detail/$type"
    }
    object ScriptureSectionDetail : Screen("scripture_section/{scriptureType}/{sectionId}") {
        fun route(type: String, sectionId: String) = "scripture_section/$type/$sectionId"
    }

    object ChapterDetail : Screen("chapter_detail/{chapterNumber}") {
        fun route(n: Int) = "chapter_detail/$n"
    }
    object VerseReader : Screen("verse_reader/{chapterNumber}/{verseNumber}") {
        fun route(ch: Int, v: Int) = "verse_reader/$ch/$v"
    }
}

val fullScreenRoutes = setOf(
    Screen.Onboarding.route,
    Screen.Auth.route,
    "verse_reader/"
)

@Composable
fun GeetaNexusNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Home.route
) {
    val audioViewModel = koinViewModel<AudioViewModel>()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        composable(Screen.MantraJapa.route) {
            MantraJapaScreen()
        }
        composable(Screen.Chapters.route) {
            ChaptersScreen(navController = navController)
        }
        composable(
            route = Screen.ChapterDetail.route,
            arguments = listOf(navArgument("chapterNumber") { type = NavType.IntType })
        ) { back ->
            ChapterDetailScreen(
                chapterNumber = back.arguments?.getInt("chapterNumber") ?: 1,
                navController = navController
            )
        }
        composable(
            route = Screen.VerseReader.route,
            arguments = listOf(
                navArgument("chapterNumber") { type = NavType.IntType },
                navArgument("verseNumber") { type = NavType.IntType }
            )
        ) { back ->
            VerseReaderScreen(
                chapterNumber = back.arguments?.getInt("chapterNumber") ?: 1,
                verseNumber = back.arguments?.getInt("verseNumber") ?: 1,
                navController = navController,
                audioViewModel = audioViewModel
            )
        }
        composable(Screen.Search.route) { SearchScreen(navController = navController) }
        composable(Screen.Bookmarks.route) { BookmarksScreen(navController = navController) }
        composable(Screen.ReadingHistory.route) { ReadingHistoryScreen(navController = navController) }
        composable(Screen.About.route) { AboutScreen(navController = navController) }
        composable(Screen.Privacy.route) { PrivacyPolicyScreen(navController = navController) }
        composable(Screen.Terms.route) { TermsScreen(navController = navController) }
        composable(Screen.Onboarding.route) { OnboardingScreen(navController = navController) }
        composable(Screen.Auth.route) {
            AuthScreen(
                navController = navController,
                onAuthSuccess = { navController.popBackStack() }
            )
        }
    }
}
