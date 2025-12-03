import '../../di/models.dart';
import 'package:freezed_annotation/freezed_annotation.dart';
part 'client_states.freezed.dart'; // Archivo generado por el comando de Flutter


// --- ClientHomeState ---
@freezed
class ClientHomeState with _$ClientHomeState {
  const factory ClientHomeState({
    @Default(0) int activeOrders,
  }) = _ClientHomeState;
}

// --- QuoteState ---
@freezed
class QuoteState with _$QuoteState {
  const factory QuoteState({
    @Default(5000) int volumeLiters,
    @Default("8-12") String window,
    @Default(false) bool loading,
    @Default([]) List<SupplierQuote> quotes,
  }) = _QuoteState;
}

// --- OrdersState ---
@freezed
class OrdersState with _$OrdersState {
  const factory OrdersState({
    @Default([]) List<OrderSummary> items,
  }) = _OrdersState;
}