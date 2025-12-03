// Necesitarías agregar las dependencias freezed y build_runner en pubspec.yaml
import 'package:freezed_annotation/freezed_annotation.dart';

part 'models.freezed.dart';

// --- ENUMS ---
enum OrderStatus {
  DRAFT,
  SCHEDULED,
  ASSIGNED,
  EN_ROUTE,
  ON_SITE,
  DELIVERED,
  RECONCILED,
  CANCELLED,
}

// Enum o constante para el rol
enum AppRole { CLIENT, SUPPLIER }

// --- MODELOS DE DATOS (DATA CLASSES) ---

@freezed
class SupplierQuote with _$SupplierQuote {
  const factory SupplierQuote({
    required String supplierId,
    required String supplierName,
    required int totalPriceCents, // Long en Kotlin -> int en Dart si cabe en 64 bits
    required int etaMinutes,
    required String window,
  }) = _SupplierQuote;
}

@freezed
class OrderSummary with _$OrderSummary {
  const factory OrderSummary({
    required String id,
    required String supplierName,
    String? scheduledWindow, // String? en Dart equivale al String de Kotlin que acepta null
    required OrderStatus status,
    required int estimatedPriceCents,
  }) = _OrderSummary;
}

@freezed
class PendingOrder with _$PendingOrder {
  const factory PendingOrder({
    required String id,
    required String clientName,
    required int volumeLiters,
    required String address,
    required String window,
  }) = _PendingOrder;
}

@freezed
class Tariff with _$Tariff {
  const factory Tariff({
    required String id,
    required String zone,
    required int priceCents,
    required int freightCents,
    required List<String> windows,
  }) = _Tariff;
}

@freezed
class CreditCard with _$CreditCard {
  const factory CreditCard({
    required String holder,
    required String number,
    required String exp,
    required String cvv,
  }) = _CreditCard;
}