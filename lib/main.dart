// lib/main.dart
import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'router/app_router.dart';
import 'di/fake_repos_provider.dart'; // Importa el repositorio

void main() async {
  // Asegura que Flutter esté inicializado para llamadas asíncronas
  WidgetsFlutterBinding.ensureInitialized();

  // Inicialización Asíncrona del Repositorio
  final repo = FakeRepos();
  await repo.init(); // Carga SharedPreferences y datos iniciales

  runApp(
    // Proporciona el ámbito de Riverpod
    ProviderScope(
      overrides: [
        // Sobrescribe el provider para usar la instancia inicializada
        fakeReposProvider.overrideWithValue(repo),
      ],
      child: const MyApp(),
    ),
  );
}

class MyApp extends ConsumerWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context, WidgetRef ref) {
    // Escucha el GoRouter inyectado
    final router = ref.watch(goRouterProvider);

    return MaterialApp.router(
      title: 'FuelTrack Pro (Migrated)',
      routerConfig: router,
    );
  }
}