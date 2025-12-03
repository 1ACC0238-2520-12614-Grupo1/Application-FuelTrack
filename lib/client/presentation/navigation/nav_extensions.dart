// lib/client/presentation/navigation/nav_extensions.dart

import 'package:flutter/material.dart'; // NECESARIO: Define BuildContext
import 'package:go_router/go_router.dart'; // NECESARIO: Define goNamed/pushNamed
// Importa las constantes de ruta. La ruta relativa a 'router' es:
import '../../../router/app_router.dart';
// También necesitamos las constantes de nombres para la extensión
import 'client_navigation_data.dart';

// Extensión para simplificar la navegación con BuildContext
extension NavExtensions on BuildContext {

  // Métodos que resuelven 'The method goQuote isn't defined...'
  void goQuote() => goNamed(ClientRouteNames.quote);
  void goHome() => goNamed(ClientRouteNames.home);
  void goOrders() => goNamed(ClientRouteNames.orders);
  void goProfile() => goNamed(ClientRouteNames.profile);

  // Ejemplo de navegación con parámetro
  void goToPayment(String orderId) {
    goNamed(
      ClientRouteNames.payment,
      pathParameters: {'orderId': orderId},
    );
  }
}