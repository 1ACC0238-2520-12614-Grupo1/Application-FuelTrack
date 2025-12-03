import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../client_view_models.dart';
import '../navigation/client_navigation_data.dart';
import '../navigation/nav_extensions.dart';
import 'package:fueltrackprot_design/client/presentation/navigation/nav_extensions.dart';

// Esta es la pantalla principal del cliente
class ClientHomeScreen extends ConsumerStatefulWidget {
  const ClientHomeScreen({super.key});

  @override
  ConsumerState<ClientHomeScreen> createState() => _ClientHomeScreenState();
}

class _ClientHomeScreenState extends ConsumerState<ClientHomeScreen> {

  // 1. Equivalente al 'onStart' o al 'init' de un ViewModel/Composable
  @override
  void initState() {
    super.initState();
    // Agregamos un post-frame callback para asegurarnos de que el contexto esté disponible
    // y llamamos al método load() del Notifier.
    WidgetsBinding.instance.addPostFrameCallback((_) {
      // Usamos ref.read para obtener el Notifier y llamar a la función de carga
      ref.read(clientHomeProvider.notifier).load();
    });
  }

  @override
  Widget build(BuildContext context) {
    // 2. Escuchar el Estado (Equivalente a val state by vm.state)
    // El widget se reconstruye automáticamente cuando 'activeOrders' cambia
    final state = ref.watch(clientHomeProvider);

    // Si la pantalla debe navegar a una sub-ruta (ej. Cotizar)
    // Usaremos la extensión para simplificar
    final goToQuote = () {
      context.goQuote();
    };

    return Scaffold(
      appBar: AppBar(
        // Obtenemos el título de las constantes de navegación
        title: Text(getTitleForRoute(ClientRouteNames.home)),
      ),
      body: Center(
        child: Column(
          mainAxisAlignment: MainAxisAlignment.center,
          children: <Widget>[
            // Muestra la data cargada desde el Notifier
            Text(
              'Órdenes Activas Migradas:',
              style: Theme.of(context).textTheme.headlineSmall,
            ),
            Text(
              // Usamos el estado observado (activeOrders)
              '${state.activeOrders}',
              style: Theme.of(context).textTheme.headlineLarge,
            ),
            const SizedBox(height: 32),
            // Botón de ejemplo para navegar a la pantalla de cotización
            ElevatedButton(
              onPressed: goToQuote,
              child: const Text('Ir a Cotizar (Quote)'),
            ),
          ],
        ),
      ),
    );
  }
}