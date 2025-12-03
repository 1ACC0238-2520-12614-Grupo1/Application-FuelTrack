// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'models.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

/// @nodoc
mixin _$SupplierQuote {
  String get supplierId => throw _privateConstructorUsedError;
  String get supplierName => throw _privateConstructorUsedError;
  int get totalPriceCents =>
      throw _privateConstructorUsedError; // Long en Kotlin -> int en Dart si cabe en 64 bits
  int get etaMinutes => throw _privateConstructorUsedError;
  String get window => throw _privateConstructorUsedError;

  /// Create a copy of SupplierQuote
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $SupplierQuoteCopyWith<SupplierQuote> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $SupplierQuoteCopyWith<$Res> {
  factory $SupplierQuoteCopyWith(
    SupplierQuote value,
    $Res Function(SupplierQuote) then,
  ) = _$SupplierQuoteCopyWithImpl<$Res, SupplierQuote>;
  @useResult
  $Res call({
    String supplierId,
    String supplierName,
    int totalPriceCents,
    int etaMinutes,
    String window,
  });
}

/// @nodoc
class _$SupplierQuoteCopyWithImpl<$Res, $Val extends SupplierQuote>
    implements $SupplierQuoteCopyWith<$Res> {
  _$SupplierQuoteCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of SupplierQuote
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? supplierId = null,
    Object? supplierName = null,
    Object? totalPriceCents = null,
    Object? etaMinutes = null,
    Object? window = null,
  }) {
    return _then(
      _value.copyWith(
            supplierId: null == supplierId
                ? _value.supplierId
                : supplierId // ignore: cast_nullable_to_non_nullable
                      as String,
            supplierName: null == supplierName
                ? _value.supplierName
                : supplierName // ignore: cast_nullable_to_non_nullable
                      as String,
            totalPriceCents: null == totalPriceCents
                ? _value.totalPriceCents
                : totalPriceCents // ignore: cast_nullable_to_non_nullable
                      as int,
            etaMinutes: null == etaMinutes
                ? _value.etaMinutes
                : etaMinutes // ignore: cast_nullable_to_non_nullable
                      as int,
            window: null == window
                ? _value.window
                : window // ignore: cast_nullable_to_non_nullable
                      as String,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$SupplierQuoteImplCopyWith<$Res>
    implements $SupplierQuoteCopyWith<$Res> {
  factory _$$SupplierQuoteImplCopyWith(
    _$SupplierQuoteImpl value,
    $Res Function(_$SupplierQuoteImpl) then,
  ) = __$$SupplierQuoteImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    String supplierId,
    String supplierName,
    int totalPriceCents,
    int etaMinutes,
    String window,
  });
}

/// @nodoc
class __$$SupplierQuoteImplCopyWithImpl<$Res>
    extends _$SupplierQuoteCopyWithImpl<$Res, _$SupplierQuoteImpl>
    implements _$$SupplierQuoteImplCopyWith<$Res> {
  __$$SupplierQuoteImplCopyWithImpl(
    _$SupplierQuoteImpl _value,
    $Res Function(_$SupplierQuoteImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of SupplierQuote
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? supplierId = null,
    Object? supplierName = null,
    Object? totalPriceCents = null,
    Object? etaMinutes = null,
    Object? window = null,
  }) {
    return _then(
      _$SupplierQuoteImpl(
        supplierId: null == supplierId
            ? _value.supplierId
            : supplierId // ignore: cast_nullable_to_non_nullable
                  as String,
        supplierName: null == supplierName
            ? _value.supplierName
            : supplierName // ignore: cast_nullable_to_non_nullable
                  as String,
        totalPriceCents: null == totalPriceCents
            ? _value.totalPriceCents
            : totalPriceCents // ignore: cast_nullable_to_non_nullable
                  as int,
        etaMinutes: null == etaMinutes
            ? _value.etaMinutes
            : etaMinutes // ignore: cast_nullable_to_non_nullable
                  as int,
        window: null == window
            ? _value.window
            : window // ignore: cast_nullable_to_non_nullable
                  as String,
      ),
    );
  }
}

/// @nodoc

class _$SupplierQuoteImpl implements _SupplierQuote {
  const _$SupplierQuoteImpl({
    required this.supplierId,
    required this.supplierName,
    required this.totalPriceCents,
    required this.etaMinutes,
    required this.window,
  });

  @override
  final String supplierId;
  @override
  final String supplierName;
  @override
  final int totalPriceCents;
  // Long en Kotlin -> int en Dart si cabe en 64 bits
  @override
  final int etaMinutes;
  @override
  final String window;

  @override
  String toString() {
    return 'SupplierQuote(supplierId: $supplierId, supplierName: $supplierName, totalPriceCents: $totalPriceCents, etaMinutes: $etaMinutes, window: $window)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$SupplierQuoteImpl &&
            (identical(other.supplierId, supplierId) ||
                other.supplierId == supplierId) &&
            (identical(other.supplierName, supplierName) ||
                other.supplierName == supplierName) &&
            (identical(other.totalPriceCents, totalPriceCents) ||
                other.totalPriceCents == totalPriceCents) &&
            (identical(other.etaMinutes, etaMinutes) ||
                other.etaMinutes == etaMinutes) &&
            (identical(other.window, window) || other.window == window));
  }

  @override
  int get hashCode => Object.hash(
    runtimeType,
    supplierId,
    supplierName,
    totalPriceCents,
    etaMinutes,
    window,
  );

  /// Create a copy of SupplierQuote
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$SupplierQuoteImplCopyWith<_$SupplierQuoteImpl> get copyWith =>
      __$$SupplierQuoteImplCopyWithImpl<_$SupplierQuoteImpl>(this, _$identity);
}

abstract class _SupplierQuote implements SupplierQuote {
  const factory _SupplierQuote({
    required final String supplierId,
    required final String supplierName,
    required final int totalPriceCents,
    required final int etaMinutes,
    required final String window,
  }) = _$SupplierQuoteImpl;

  @override
  String get supplierId;
  @override
  String get supplierName;
  @override
  int get totalPriceCents; // Long en Kotlin -> int en Dart si cabe en 64 bits
  @override
  int get etaMinutes;
  @override
  String get window;

  /// Create a copy of SupplierQuote
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$SupplierQuoteImplCopyWith<_$SupplierQuoteImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$OrderSummary {
  String get id => throw _privateConstructorUsedError;
  String get supplierName => throw _privateConstructorUsedError;
  String? get scheduledWindow =>
      throw _privateConstructorUsedError; // String? en Dart equivale al String de Kotlin que acepta null
  OrderStatus get status => throw _privateConstructorUsedError;
  int get estimatedPriceCents => throw _privateConstructorUsedError;

  /// Create a copy of OrderSummary
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $OrderSummaryCopyWith<OrderSummary> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $OrderSummaryCopyWith<$Res> {
  factory $OrderSummaryCopyWith(
    OrderSummary value,
    $Res Function(OrderSummary) then,
  ) = _$OrderSummaryCopyWithImpl<$Res, OrderSummary>;
  @useResult
  $Res call({
    String id,
    String supplierName,
    String? scheduledWindow,
    OrderStatus status,
    int estimatedPriceCents,
  });
}

/// @nodoc
class _$OrderSummaryCopyWithImpl<$Res, $Val extends OrderSummary>
    implements $OrderSummaryCopyWith<$Res> {
  _$OrderSummaryCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of OrderSummary
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? supplierName = null,
    Object? scheduledWindow = freezed,
    Object? status = null,
    Object? estimatedPriceCents = null,
  }) {
    return _then(
      _value.copyWith(
            id: null == id
                ? _value.id
                : id // ignore: cast_nullable_to_non_nullable
                      as String,
            supplierName: null == supplierName
                ? _value.supplierName
                : supplierName // ignore: cast_nullable_to_non_nullable
                      as String,
            scheduledWindow: freezed == scheduledWindow
                ? _value.scheduledWindow
                : scheduledWindow // ignore: cast_nullable_to_non_nullable
                      as String?,
            status: null == status
                ? _value.status
                : status // ignore: cast_nullable_to_non_nullable
                      as OrderStatus,
            estimatedPriceCents: null == estimatedPriceCents
                ? _value.estimatedPriceCents
                : estimatedPriceCents // ignore: cast_nullable_to_non_nullable
                      as int,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$OrderSummaryImplCopyWith<$Res>
    implements $OrderSummaryCopyWith<$Res> {
  factory _$$OrderSummaryImplCopyWith(
    _$OrderSummaryImpl value,
    $Res Function(_$OrderSummaryImpl) then,
  ) = __$$OrderSummaryImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    String id,
    String supplierName,
    String? scheduledWindow,
    OrderStatus status,
    int estimatedPriceCents,
  });
}

/// @nodoc
class __$$OrderSummaryImplCopyWithImpl<$Res>
    extends _$OrderSummaryCopyWithImpl<$Res, _$OrderSummaryImpl>
    implements _$$OrderSummaryImplCopyWith<$Res> {
  __$$OrderSummaryImplCopyWithImpl(
    _$OrderSummaryImpl _value,
    $Res Function(_$OrderSummaryImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of OrderSummary
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? supplierName = null,
    Object? scheduledWindow = freezed,
    Object? status = null,
    Object? estimatedPriceCents = null,
  }) {
    return _then(
      _$OrderSummaryImpl(
        id: null == id
            ? _value.id
            : id // ignore: cast_nullable_to_non_nullable
                  as String,
        supplierName: null == supplierName
            ? _value.supplierName
            : supplierName // ignore: cast_nullable_to_non_nullable
                  as String,
        scheduledWindow: freezed == scheduledWindow
            ? _value.scheduledWindow
            : scheduledWindow // ignore: cast_nullable_to_non_nullable
                  as String?,
        status: null == status
            ? _value.status
            : status // ignore: cast_nullable_to_non_nullable
                  as OrderStatus,
        estimatedPriceCents: null == estimatedPriceCents
            ? _value.estimatedPriceCents
            : estimatedPriceCents // ignore: cast_nullable_to_non_nullable
                  as int,
      ),
    );
  }
}

/// @nodoc

class _$OrderSummaryImpl implements _OrderSummary {
  const _$OrderSummaryImpl({
    required this.id,
    required this.supplierName,
    this.scheduledWindow,
    required this.status,
    required this.estimatedPriceCents,
  });

  @override
  final String id;
  @override
  final String supplierName;
  @override
  final String? scheduledWindow;
  // String? en Dart equivale al String de Kotlin que acepta null
  @override
  final OrderStatus status;
  @override
  final int estimatedPriceCents;

  @override
  String toString() {
    return 'OrderSummary(id: $id, supplierName: $supplierName, scheduledWindow: $scheduledWindow, status: $status, estimatedPriceCents: $estimatedPriceCents)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$OrderSummaryImpl &&
            (identical(other.id, id) || other.id == id) &&
            (identical(other.supplierName, supplierName) ||
                other.supplierName == supplierName) &&
            (identical(other.scheduledWindow, scheduledWindow) ||
                other.scheduledWindow == scheduledWindow) &&
            (identical(other.status, status) || other.status == status) &&
            (identical(other.estimatedPriceCents, estimatedPriceCents) ||
                other.estimatedPriceCents == estimatedPriceCents));
  }

  @override
  int get hashCode => Object.hash(
    runtimeType,
    id,
    supplierName,
    scheduledWindow,
    status,
    estimatedPriceCents,
  );

  /// Create a copy of OrderSummary
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$OrderSummaryImplCopyWith<_$OrderSummaryImpl> get copyWith =>
      __$$OrderSummaryImplCopyWithImpl<_$OrderSummaryImpl>(this, _$identity);
}

abstract class _OrderSummary implements OrderSummary {
  const factory _OrderSummary({
    required final String id,
    required final String supplierName,
    final String? scheduledWindow,
    required final OrderStatus status,
    required final int estimatedPriceCents,
  }) = _$OrderSummaryImpl;

  @override
  String get id;
  @override
  String get supplierName;
  @override
  String? get scheduledWindow; // String? en Dart equivale al String de Kotlin que acepta null
  @override
  OrderStatus get status;
  @override
  int get estimatedPriceCents;

  /// Create a copy of OrderSummary
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$OrderSummaryImplCopyWith<_$OrderSummaryImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$PendingOrder {
  String get id => throw _privateConstructorUsedError;
  String get clientName => throw _privateConstructorUsedError;
  int get volumeLiters => throw _privateConstructorUsedError;
  String get address => throw _privateConstructorUsedError;
  String get window => throw _privateConstructorUsedError;

  /// Create a copy of PendingOrder
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $PendingOrderCopyWith<PendingOrder> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $PendingOrderCopyWith<$Res> {
  factory $PendingOrderCopyWith(
    PendingOrder value,
    $Res Function(PendingOrder) then,
  ) = _$PendingOrderCopyWithImpl<$Res, PendingOrder>;
  @useResult
  $Res call({
    String id,
    String clientName,
    int volumeLiters,
    String address,
    String window,
  });
}

/// @nodoc
class _$PendingOrderCopyWithImpl<$Res, $Val extends PendingOrder>
    implements $PendingOrderCopyWith<$Res> {
  _$PendingOrderCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of PendingOrder
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? clientName = null,
    Object? volumeLiters = null,
    Object? address = null,
    Object? window = null,
  }) {
    return _then(
      _value.copyWith(
            id: null == id
                ? _value.id
                : id // ignore: cast_nullable_to_non_nullable
                      as String,
            clientName: null == clientName
                ? _value.clientName
                : clientName // ignore: cast_nullable_to_non_nullable
                      as String,
            volumeLiters: null == volumeLiters
                ? _value.volumeLiters
                : volumeLiters // ignore: cast_nullable_to_non_nullable
                      as int,
            address: null == address
                ? _value.address
                : address // ignore: cast_nullable_to_non_nullable
                      as String,
            window: null == window
                ? _value.window
                : window // ignore: cast_nullable_to_non_nullable
                      as String,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$PendingOrderImplCopyWith<$Res>
    implements $PendingOrderCopyWith<$Res> {
  factory _$$PendingOrderImplCopyWith(
    _$PendingOrderImpl value,
    $Res Function(_$PendingOrderImpl) then,
  ) = __$$PendingOrderImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    String id,
    String clientName,
    int volumeLiters,
    String address,
    String window,
  });
}

/// @nodoc
class __$$PendingOrderImplCopyWithImpl<$Res>
    extends _$PendingOrderCopyWithImpl<$Res, _$PendingOrderImpl>
    implements _$$PendingOrderImplCopyWith<$Res> {
  __$$PendingOrderImplCopyWithImpl(
    _$PendingOrderImpl _value,
    $Res Function(_$PendingOrderImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of PendingOrder
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? clientName = null,
    Object? volumeLiters = null,
    Object? address = null,
    Object? window = null,
  }) {
    return _then(
      _$PendingOrderImpl(
        id: null == id
            ? _value.id
            : id // ignore: cast_nullable_to_non_nullable
                  as String,
        clientName: null == clientName
            ? _value.clientName
            : clientName // ignore: cast_nullable_to_non_nullable
                  as String,
        volumeLiters: null == volumeLiters
            ? _value.volumeLiters
            : volumeLiters // ignore: cast_nullable_to_non_nullable
                  as int,
        address: null == address
            ? _value.address
            : address // ignore: cast_nullable_to_non_nullable
                  as String,
        window: null == window
            ? _value.window
            : window // ignore: cast_nullable_to_non_nullable
                  as String,
      ),
    );
  }
}

/// @nodoc

class _$PendingOrderImpl implements _PendingOrder {
  const _$PendingOrderImpl({
    required this.id,
    required this.clientName,
    required this.volumeLiters,
    required this.address,
    required this.window,
  });

  @override
  final String id;
  @override
  final String clientName;
  @override
  final int volumeLiters;
  @override
  final String address;
  @override
  final String window;

  @override
  String toString() {
    return 'PendingOrder(id: $id, clientName: $clientName, volumeLiters: $volumeLiters, address: $address, window: $window)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$PendingOrderImpl &&
            (identical(other.id, id) || other.id == id) &&
            (identical(other.clientName, clientName) ||
                other.clientName == clientName) &&
            (identical(other.volumeLiters, volumeLiters) ||
                other.volumeLiters == volumeLiters) &&
            (identical(other.address, address) || other.address == address) &&
            (identical(other.window, window) || other.window == window));
  }

  @override
  int get hashCode =>
      Object.hash(runtimeType, id, clientName, volumeLiters, address, window);

  /// Create a copy of PendingOrder
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$PendingOrderImplCopyWith<_$PendingOrderImpl> get copyWith =>
      __$$PendingOrderImplCopyWithImpl<_$PendingOrderImpl>(this, _$identity);
}

abstract class _PendingOrder implements PendingOrder {
  const factory _PendingOrder({
    required final String id,
    required final String clientName,
    required final int volumeLiters,
    required final String address,
    required final String window,
  }) = _$PendingOrderImpl;

  @override
  String get id;
  @override
  String get clientName;
  @override
  int get volumeLiters;
  @override
  String get address;
  @override
  String get window;

  /// Create a copy of PendingOrder
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$PendingOrderImplCopyWith<_$PendingOrderImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$Tariff {
  String get id => throw _privateConstructorUsedError;
  String get zone => throw _privateConstructorUsedError;
  int get priceCents => throw _privateConstructorUsedError;
  int get freightCents => throw _privateConstructorUsedError;
  List<String> get windows => throw _privateConstructorUsedError;

  /// Create a copy of Tariff
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $TariffCopyWith<Tariff> get copyWith => throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $TariffCopyWith<$Res> {
  factory $TariffCopyWith(Tariff value, $Res Function(Tariff) then) =
      _$TariffCopyWithImpl<$Res, Tariff>;
  @useResult
  $Res call({
    String id,
    String zone,
    int priceCents,
    int freightCents,
    List<String> windows,
  });
}

/// @nodoc
class _$TariffCopyWithImpl<$Res, $Val extends Tariff>
    implements $TariffCopyWith<$Res> {
  _$TariffCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of Tariff
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? zone = null,
    Object? priceCents = null,
    Object? freightCents = null,
    Object? windows = null,
  }) {
    return _then(
      _value.copyWith(
            id: null == id
                ? _value.id
                : id // ignore: cast_nullable_to_non_nullable
                      as String,
            zone: null == zone
                ? _value.zone
                : zone // ignore: cast_nullable_to_non_nullable
                      as String,
            priceCents: null == priceCents
                ? _value.priceCents
                : priceCents // ignore: cast_nullable_to_non_nullable
                      as int,
            freightCents: null == freightCents
                ? _value.freightCents
                : freightCents // ignore: cast_nullable_to_non_nullable
                      as int,
            windows: null == windows
                ? _value.windows
                : windows // ignore: cast_nullable_to_non_nullable
                      as List<String>,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$TariffImplCopyWith<$Res> implements $TariffCopyWith<$Res> {
  factory _$$TariffImplCopyWith(
    _$TariffImpl value,
    $Res Function(_$TariffImpl) then,
  ) = __$$TariffImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    String id,
    String zone,
    int priceCents,
    int freightCents,
    List<String> windows,
  });
}

/// @nodoc
class __$$TariffImplCopyWithImpl<$Res>
    extends _$TariffCopyWithImpl<$Res, _$TariffImpl>
    implements _$$TariffImplCopyWith<$Res> {
  __$$TariffImplCopyWithImpl(
    _$TariffImpl _value,
    $Res Function(_$TariffImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of Tariff
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? id = null,
    Object? zone = null,
    Object? priceCents = null,
    Object? freightCents = null,
    Object? windows = null,
  }) {
    return _then(
      _$TariffImpl(
        id: null == id
            ? _value.id
            : id // ignore: cast_nullable_to_non_nullable
                  as String,
        zone: null == zone
            ? _value.zone
            : zone // ignore: cast_nullable_to_non_nullable
                  as String,
        priceCents: null == priceCents
            ? _value.priceCents
            : priceCents // ignore: cast_nullable_to_non_nullable
                  as int,
        freightCents: null == freightCents
            ? _value.freightCents
            : freightCents // ignore: cast_nullable_to_non_nullable
                  as int,
        windows: null == windows
            ? _value._windows
            : windows // ignore: cast_nullable_to_non_nullable
                  as List<String>,
      ),
    );
  }
}

/// @nodoc

class _$TariffImpl implements _Tariff {
  const _$TariffImpl({
    required this.id,
    required this.zone,
    required this.priceCents,
    required this.freightCents,
    required final List<String> windows,
  }) : _windows = windows;

  @override
  final String id;
  @override
  final String zone;
  @override
  final int priceCents;
  @override
  final int freightCents;
  final List<String> _windows;
  @override
  List<String> get windows {
    if (_windows is EqualUnmodifiableListView) return _windows;
    // ignore: implicit_dynamic_type
    return EqualUnmodifiableListView(_windows);
  }

  @override
  String toString() {
    return 'Tariff(id: $id, zone: $zone, priceCents: $priceCents, freightCents: $freightCents, windows: $windows)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$TariffImpl &&
            (identical(other.id, id) || other.id == id) &&
            (identical(other.zone, zone) || other.zone == zone) &&
            (identical(other.priceCents, priceCents) ||
                other.priceCents == priceCents) &&
            (identical(other.freightCents, freightCents) ||
                other.freightCents == freightCents) &&
            const DeepCollectionEquality().equals(other._windows, _windows));
  }

  @override
  int get hashCode => Object.hash(
    runtimeType,
    id,
    zone,
    priceCents,
    freightCents,
    const DeepCollectionEquality().hash(_windows),
  );

  /// Create a copy of Tariff
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$TariffImplCopyWith<_$TariffImpl> get copyWith =>
      __$$TariffImplCopyWithImpl<_$TariffImpl>(this, _$identity);
}

abstract class _Tariff implements Tariff {
  const factory _Tariff({
    required final String id,
    required final String zone,
    required final int priceCents,
    required final int freightCents,
    required final List<String> windows,
  }) = _$TariffImpl;

  @override
  String get id;
  @override
  String get zone;
  @override
  int get priceCents;
  @override
  int get freightCents;
  @override
  List<String> get windows;

  /// Create a copy of Tariff
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$TariffImplCopyWith<_$TariffImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$CreditCard {
  String get holder => throw _privateConstructorUsedError;
  String get number => throw _privateConstructorUsedError;
  String get exp => throw _privateConstructorUsedError;
  String get cvv => throw _privateConstructorUsedError;

  /// Create a copy of CreditCard
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $CreditCardCopyWith<CreditCard> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $CreditCardCopyWith<$Res> {
  factory $CreditCardCopyWith(
    CreditCard value,
    $Res Function(CreditCard) then,
  ) = _$CreditCardCopyWithImpl<$Res, CreditCard>;
  @useResult
  $Res call({String holder, String number, String exp, String cvv});
}

/// @nodoc
class _$CreditCardCopyWithImpl<$Res, $Val extends CreditCard>
    implements $CreditCardCopyWith<$Res> {
  _$CreditCardCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of CreditCard
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? holder = null,
    Object? number = null,
    Object? exp = null,
    Object? cvv = null,
  }) {
    return _then(
      _value.copyWith(
            holder: null == holder
                ? _value.holder
                : holder // ignore: cast_nullable_to_non_nullable
                      as String,
            number: null == number
                ? _value.number
                : number // ignore: cast_nullable_to_non_nullable
                      as String,
            exp: null == exp
                ? _value.exp
                : exp // ignore: cast_nullable_to_non_nullable
                      as String,
            cvv: null == cvv
                ? _value.cvv
                : cvv // ignore: cast_nullable_to_non_nullable
                      as String,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$CreditCardImplCopyWith<$Res>
    implements $CreditCardCopyWith<$Res> {
  factory _$$CreditCardImplCopyWith(
    _$CreditCardImpl value,
    $Res Function(_$CreditCardImpl) then,
  ) = __$$CreditCardImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({String holder, String number, String exp, String cvv});
}

/// @nodoc
class __$$CreditCardImplCopyWithImpl<$Res>
    extends _$CreditCardCopyWithImpl<$Res, _$CreditCardImpl>
    implements _$$CreditCardImplCopyWith<$Res> {
  __$$CreditCardImplCopyWithImpl(
    _$CreditCardImpl _value,
    $Res Function(_$CreditCardImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of CreditCard
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? holder = null,
    Object? number = null,
    Object? exp = null,
    Object? cvv = null,
  }) {
    return _then(
      _$CreditCardImpl(
        holder: null == holder
            ? _value.holder
            : holder // ignore: cast_nullable_to_non_nullable
                  as String,
        number: null == number
            ? _value.number
            : number // ignore: cast_nullable_to_non_nullable
                  as String,
        exp: null == exp
            ? _value.exp
            : exp // ignore: cast_nullable_to_non_nullable
                  as String,
        cvv: null == cvv
            ? _value.cvv
            : cvv // ignore: cast_nullable_to_non_nullable
                  as String,
      ),
    );
  }
}

/// @nodoc

class _$CreditCardImpl implements _CreditCard {
  const _$CreditCardImpl({
    required this.holder,
    required this.number,
    required this.exp,
    required this.cvv,
  });

  @override
  final String holder;
  @override
  final String number;
  @override
  final String exp;
  @override
  final String cvv;

  @override
  String toString() {
    return 'CreditCard(holder: $holder, number: $number, exp: $exp, cvv: $cvv)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$CreditCardImpl &&
            (identical(other.holder, holder) || other.holder == holder) &&
            (identical(other.number, number) || other.number == number) &&
            (identical(other.exp, exp) || other.exp == exp) &&
            (identical(other.cvv, cvv) || other.cvv == cvv));
  }

  @override
  int get hashCode => Object.hash(runtimeType, holder, number, exp, cvv);

  /// Create a copy of CreditCard
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$CreditCardImplCopyWith<_$CreditCardImpl> get copyWith =>
      __$$CreditCardImplCopyWithImpl<_$CreditCardImpl>(this, _$identity);
}

abstract class _CreditCard implements CreditCard {
  const factory _CreditCard({
    required final String holder,
    required final String number,
    required final String exp,
    required final String cvv,
  }) = _$CreditCardImpl;

  @override
  String get holder;
  @override
  String get number;
  @override
  String get exp;
  @override
  String get cvv;

  /// Create a copy of CreditCard
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$CreditCardImplCopyWith<_$CreditCardImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
