import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../client_view_models.dart';
import '../../../di/fake_repos_provider.dart';
import '../navigation/nav_extensions.dart'; // Para navegar a Pago y Órdenes

enum QuoteSort { PRICE, ETA }

class QuoteCompareScreen extends ConsumerStatefulWidget {
  const QuoteCompareScreen({super.key});

  @override
  ConsumerState<QuoteCompareScreen> createState() => _QuoteCompareScreenState();
}

class _QuoteCompareScreenState extends ConsumerState<QuoteCompareScreen> {
  // Estado local
  final volumeController = TextEditingController(text: '5000');
  double volumeSlider = 5000;
  QuoteSort sort = QuoteSort.PRICE;
  Set<String> selectedSuppliers = {};

  @override
  void initState() {
    super.initState();
    // Inicia la búsqueda al crear la pantalla (LaunchedEffect(Unit))
    WidgetsBinding.instance.addPostFrameCallback((_) {
      ref.read(quoteProvider.notifier).requestQuotes();
    });
  }

  @override
  Widget build(BuildContext context) {
    final state = ref.watch(quoteProvider);
    final notifier = ref.read(quoteProvider.notifier);
    final repo = ref.read(fakeReposProvider);

    // Lógica para ordenar y filtrar (procesamiento de lista)
    final processedQuotes = _processQuotes(state.quotes, selectedSuppliers, sort);

    return Scaffold(
      appBar: AppBar(title: const Text("Comparar proveedores")),
      body: ListView(
        padding: const EdgeInsets.all(16.0),
        children: [
          // Input de Volumen
          TextField(
            controller: volumeController,
            onChanged: (txt) {
              // Lógica de validación y actualización del Notifier
            },
            keyboardType: TextInputType.number,
            decoration: const InputDecoration(labelText: "Volumen (L)"),
          ),

          // Botón Buscar
          ElevatedButton(
            onPressed: () => notifier.requestQuotes(),
            child: const Text("Buscar"),
          ),

          // Indicador de Carga
          if (state.loading) const LinearProgressIndicator(),

          // Lista de Resultados
          ...processedQuotes.map((q) => ListTile(
              title: Text(q.supplierName),
              subtitle: Text('Precio: S/${(q.totalPriceCents / 100).toStringAsFixed(2)}'),
              onTap: () {
                final hasCard = repo.getCard()?.number.isNotEmpty == true;
                if (!hasCard) {
                  // Redirección a Pago (onRequirePayment())
                  context.goToPayment('temp_order_id');
                } else {
                  notifier.selectQuoteCreateOrder(state.quotes.indexOf(q));
                  context.goOrders(); // Redirección a Órdenes (onOrderCreated())
                }
              }
          )).toList(),
        ],
      ),
    );
  }

  // Lógica de ordenamiento (simulando derivedStateOf)
  List<SupplierQuote> _processQuotes(
      List<SupplierQuote> quotes, Set<String> selectedSuppliers, QuoteSort sort) {
    var list = quotes;
    if (selectedSuppliers.isNotEmpty) {
      list = list.where((it) => selectedSuppliers.contains(it.supplierName)).toList();
    }
    list.sort((a, b) {
      if (sort == QuoteSort.PRICE) {
        return a.totalPriceCents.compareTo(b.totalPriceCents);
      } else {
        return a.etaMinutes.compareTo(b.etaMinutes);
      }
    });
    return list;
  }
}