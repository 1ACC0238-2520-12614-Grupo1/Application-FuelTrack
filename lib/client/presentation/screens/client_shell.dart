import 'package:flutter/material.dart';
import 'package:go_router/go_router.dart';
import '../navigation/client_navigation_data.dart'; // Importa la data de la barra inferior

// El Widget que envuelve a las pantallas principales y proporciona la barra inferior
class ClientShell extends StatelessWidget {
  // El 'child' es la pantalla actual (HomeScreen, OrdersScreen, etc.)
  final Widget child;

  const ClientShell({
    super.key,
    required this.child,
  });

  // Función auxiliar para navegar
  void _onItemTapped(BuildContext context, int index) {
    // Usamos el nombre de la ruta definida en client_navigation_data.dart
    final routeName = clientBottomItems[index].name;

    // Navegamos al nombre de la ruta. GoRouter se encarga del resto.
    context.goNamed(routeName);
  }

  // Función para determinar el índice seleccionado en la barra inferior
  int _calculateSelectedIndex(BuildContext context) {
    // 1. Obtenemos la ubicación actual de GoRouter (el path en el navegador)
    final String location = GoRouterState.of(context).matchedLocation;

    // 2. Buscamos el índice que corresponde a esa ruta
    final index = clientBottomItems.indexWhere((item) {
      // Compara si el path actual contiene el nombre de la ruta,
      // asegurando que la ruta es correcta incluso con sub-rutas.
      return location.contains(item.name);
    });

    // 3. Si no encuentra la ruta (ej. está en /login), devuelve -1 (no seleccionado)
    return index < 0 ? 0 : index;
  }

  @override
  Widget build(BuildContext context) {
    final selectedIndex = _calculateSelectedIndex(context);

    return Scaffold(
      // La pantalla actual (child) se muestra en el cuerpo del Scaffold
      body: child,

      bottomNavigationBar: BottomNavigationBar(
        type: BottomNavigationBarType.fixed, // Mantiene los labels visibles
        currentIndex: selectedIndex,
        onTap: (index) => _onItemTapped(context, index),

        // Mapea la lista de datos a los Widgets BottomNavigationBarItem
        items: clientBottomItems.map((item) {
          return BottomNavigationBarItem(
            icon: Icon(item.icon),
            label: item.label,
          );
        }).toList(),
      ),
    );
  }
}