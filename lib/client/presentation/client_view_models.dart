
import 'package:riverpod/riverpod.dart';
import 'client_states.dart';
import '../../../di/fake_repos_provider.dart';
import '../../di/models.dart';
// ----------------------------------------------------
// 1. ClientHomeVM (Ahora ClientHomeNotifier)
// ----------------------------------------------------

// Definición del Provider para ser usado en la UI
final clientHomeProvider = NotifierProvider<ClientHomeNotifier, ClientHomeState>(
  ClientHomeNotifier.new,
);

class ClientHomeNotifier extends Notifier<ClientHomeState> {
  // El método 'build' se ejecuta la primera vez y devuelve el estado inicial
  @override
  ClientHomeState build() {
    // Aquí puedes acceder a las dependencias usando 'ref'
    // final repo = ref.read(fakeReposProvider); // Descomentar si usas DI más complejo
    return const ClientHomeState();
  }

  void load() {
    // Acceder al repositorio a través del ref de Riverpod
    final repo = ref.read(fakeReposProvider);

    // Las operaciones de repositorio deberían ser asíncronas (usando Future/async/await)
    // Asumiendo que getMyOrders es síncrono por simplicidad aquí
    final count = repo.getMyOrders().where(
            (it) => it.status != OrderStatus.RECONCILED && it.status != OrderStatus.CANCELLED
    ).length;

    // Actualizamos el estado de manera inmutable (como 'state = state.copy(...)')
    state = state.copyWith(activeOrders: count);
  }
}

// ----------------------------------------------------
// 2. QuoteVM (Ahora QuoteNotifier)
// ----------------------------------------------------

final quoteProvider = NotifierProvider<QuoteNotifier, QuoteState>(
  QuoteNotifier.new,
);

class QuoteNotifier extends Notifier<QuoteState> {
  @override
  QuoteState build() => const QuoteState();

  void changeVolume(int v) {
    state = state.copyWith(volumeLiters: v);
  }

  void changeWindow(String w) {
    state = state.copyWith(window: w);
  }

  // Ahora usamos async/await para manejar la asincronía
  Future<void> requestQuotes() async {
    final repo = ref.read(fakeReposProvider);

    state = state.copyWith(loading: true);

    // Simulamos una operación asíncrona que tarda tiempo
    final items = await repo.getQuotes(state.volumeLiters, state.window);

    // Actualizamos el estado con los resultados
    state = state.copyWith(loading: false, quotes: items);
  }

  // La función puede ser síncrona o asíncrona dependiendo de la implementación de 'repo'
  String? selectQuoteCreateOrder(int index) {
    final repo = ref.read(fakeReposProvider);
    final q = state.quotes.length > index ? state.quotes[index] : null; // Dart usa [] para acceder

    if (q == null) return null;
    return repo.createOrderFromQuote(q);
  }
}

// ----------------------------------------------------
// 3. OrdersVM (Ahora OrdersNotifier)
// ----------------------------------------------------

final ordersProvider = NotifierProvider<OrdersNotifier, OrdersState>(
  OrdersNotifier.new,
);

class OrdersNotifier extends Notifier<OrdersState> {
  @override
  OrdersState build() => const OrdersState();

  // Siempre es mejor usar async/await para cargas de datos
  Future<void> load() async {
    final repo = ref.read(fakeReposProvider);
    // Asumimos que getMyOrders es asíncrono
    final items = await repo.getMyOrders();
    state = OrdersState(items: items);
  }
}