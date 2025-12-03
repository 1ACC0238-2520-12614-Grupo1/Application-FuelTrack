import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import 'package:riverpod/riverpod.dart';
import 'models.dart'; // Importa AppRole y Session
import '../client/presentation/navigation/client_navigation_data.dart';
import '../client/presentation/screens/client_shell.dart';
import '../client/presentation/screens/client_home_screen.dart';
import '../client/presentation/screens/orders_screen.dart';
import '../client/presentation/screens/client_shell.dart';
import '../client/presentation/screens/client_home_screen.dart';
import '../client/presentation/screens/orders_screen.dart';

final sessionProvider = StateProvider<Session?>((ref) => Session(token: 'fake', role: AppRole.CLIENT));
// Si quieres empezar en login, cámbialo a: StateProvider<Session?>((ref) => null);

// 2. Rutas del Cliente (similar a lo que definimos en la respuesta anterior)
final List<RouteBase> clientRoutes = [
  ShellRoute(
    builder: (context, state, child) => ClientShell(child: child),
    routes: [
      GoRoute(path: '/home', name: ClientRouteNames.home, builder: (context, state) => const ClientHomeScreen()),
      GoRoute(path: '/orders', name: ClientRouteNames.orders, builder: (context, state) => const OrdersScreen()),
      GoRoute(path: '/payment', name: ClientRouteNames.payment, builder: (context, state) => const PaymentScreen()),
      GoRoute(path: '/profile', name: ClientRouteNames.profile, builder: (context, state) => const ProfileScreen()),
      // Nota: Quote no está en el shell, por lo que debería ir fuera si no usa la barra inferior.
    ],
  ),
  GoRoute(path: '/quote', name: ClientRouteNames.quote, builder: (context, state) => const QuoteCompareScreen()),
];

// 3. Router Global que decide la navegación
final goRouterProvider = Provider<GoRouter>((ref) {
  final session = ref.watch(sessionProvider);

  return GoRouter(
    // Redirección central para manejar el estado de autenticación (similar a RoleRouter)
    redirect: (context, state) {
      final loggedIn = session != null;
      final loggingIn = state.uri.path == '/login';

      if (!loggedIn) {
        // Si no está autenticado y no está en la pantalla de login, envíalo a login.
        return loggingIn ? null : '/login';
      }

      // Si está autenticado y está tratando de ir a login, envíalo a su home.
      if (loggingIn) {
        return session.role == AppRole.CLIENT ? '/home' : '/supplier/home';
      }

      // Si está autenticado, asegura que está en la sección correcta de su rol.
      // (Lógica adicional de redirección por rol si la ruta actual no le pertenece)

      return null; // Continuar con la ruta deseada
    },

    routes: [
      // Ruta de Login (para usuarios no autenticados)
      GoRoute(path: '/login', builder: (context, state) => const LoginScreen()),

      // Rutas por Rol
      ...clientRoutes,
      // ... supplierRoutes (Aún no migradas)
    ],
  );
});