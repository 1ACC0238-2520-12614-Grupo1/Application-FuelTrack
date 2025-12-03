import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';

// Definición de las Rutas (nombres usados por GoRouter)
class ClientRouteNames {
  static const home = 'client-home';
  static const orders = 'client-orders';
  static const payment = 'client-payment';
  static const profile = 'client-profile';
  static const quote = 'client-quote';
}

// ----------------------------------------------------
// Data para la Barra de Navegación Inferior (BottomItem)
// ----------------------------------------------------

class BottomItem {
  final String name;      // Nombre para el GoRouter (ClientRouteNames)
  final String label;     // Texto que se muestra en la barra
  final IconData icon;    // Icono de Flutter (sustituye ImageVector)

  const BottomItem(this.name, this.label, this.icon);
}

// Lista de ítems para la Bottom Bar
const clientBottomItems = [
  BottomItem(ClientRouteNames.home, 'Inicio', Icons.home_outlined),
  BottomItem(ClientRouteNames.orders, 'Órdenes', Icons.list_alt_outlined),
  // Nota: La ruta de Payment está en la Bottom Bar en tu Kotlin.
  BottomItem(ClientRouteNames.payment, 'Pago', Icons.account_balance_outlined),
  BottomItem(ClientRouteNames.profile, 'Perfil', Icons.account_circle_outlined),
];

// Función auxiliar para obtener el título (similar a titleFor(route))
String getTitleForRoute(String? route) {
  switch (route) {
    case ClientRouteNames.home: return "Inicio";
    case ClientRouteNames.orders: return "Mis órdenes";
    case ClientRouteNames.payment: return "Pago";
    case ClientRouteNames.profile: return "Perfil";
    case ClientRouteNames.quote: return "Cotizar";
    default: return "Cliente";
  }
}