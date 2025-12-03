import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
// Importamos el Notifier
import '../client_view_models.dart';
// Importamos la data de navegación y los modelos de datos
import '../navigation/client_navigation_data.dart';
import '../../../di/models.dart';

// Esta pantalla muestra la lista de órdenes del cliente
class OrdersScreen extends ConsumerStatefulWidget {
  const OrdersScreen({super.key});

  @override
  ConsumerState<OrdersScreen> createState() => _OrdersScreenState();
}

class _OrdersScreenState extends ConsumerState<OrdersScreen> {

  // Llama al método load() del Notifier una vez al iniciar el widget
  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addPostFrameCallback((_) {
      // Usamos ref.read para disparar la carga de datos
      ref.read(ordersProvider.notifier).load();
    });
  }

  @override
  Widget build(BuildContext context) {
    // 1. Escuchar el Estado (OrdersState)
    final state = ref.watch(ordersProvider);
    // Para simplificar la interfaz, podemos extraer la lista
    final orders = state.items;

    // 2. Determinar si hay datos para mostrar
    Widget content;
    if (orders.isEmpty) {
      content = const Center(
        child: Text('No tienes órdenes registradas.'),
      );
    } else {
      // 3. Mostrar la lista de órdenes
      content = ListView.builder(
        itemCount: orders.length,
        itemBuilder: (context, index) {
          final order = orders[index];
          return OrderCard(order: order); // Usaremos un Widget de componente
        },
      );
    }

    return Scaffold(
      appBar: AppBar(
        title: Text(getTitleForRoute(ClientRouteNames.orders)),
      ),
      body: content,
    );
  }
}

// ----------------------------------------------------------------
// Widget Componente para mostrar cada orden (equivalente a un Composable separado)
// ----------------------------------------------------------------

// Migración de un componente de UI (que debe ir en common/ui/components)
class OrderCard extends StatelessWidget {
  final OrderSummary order;

  const OrderCard({
    super.key,
    required this.order,
  });

  // Función auxiliar para obtener el color del estado
  Color _getStatusColor(OrderStatus status) {
    switch (status) {
      case OrderStatus.SCHEDULED:
      case OrderStatus.ASSIGNED:
        return Colors.blue.shade700;
      case OrderStatus.DELIVERED:
      case OrderStatus.RECONCILED:
        return Colors.green.shade700;
      case OrderStatus.CANCELLED:
        return Colors.red.shade700;
      default:
        return Colors.grey;
    }
  }

  @override
  Widget build(BuildContext context) {
    // Formato de precio simple: (simulando los PriceFormatters de Compose)
    final price = 'S/ ${(order.estimatedPriceCents / 100).toStringAsFixed(2)}';

    return Card(
      margin: const EdgeInsets.symmetric(horizontal: 16.0, vertical: 8.0),
      child: ListTile(
        leading: CircleAvatar(
          backgroundColor: _getStatusColor(order.status),
          child: Text(
            order.id.split('-').last, // Última parte del ID
            style: const TextStyle(color: Colors.white, fontWeight: FontWeight.bold),
          ),
        ),
        title: Text('${order.supplierName} - ${order.scheduledWindow ?? 'Pendiente'}'),
        subtitle: Text('ID: ${order.id}'),
        trailing: Column(
          crossAxisAlignment: CrossAxisAlignment.end,
          mainAxisAlignment: MainAxisAlignment.center,
          children: [
            Text(price, style: const TextStyle(fontWeight: FontWeight.bold)),
            Text(order.status.name, style: TextStyle(color: _getStatusColor(order.status), fontSize: 12)),
          ],
        ),
        onTap: () {
          // Acción al tocar la orden (ej: navegar a OrderDetailsScreen)
        },
      ),
    );
  }
}