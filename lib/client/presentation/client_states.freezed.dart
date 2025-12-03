// coverage:ignore-file
// GENERATED CODE - DO NOT MODIFY BY HAND
// ignore_for_file: type=lint
// ignore_for_file: unused_element, deprecated_member_use, deprecated_member_use_from_same_package, use_function_type_syntax_for_parameters, unnecessary_const, avoid_init_to_null, invalid_override_different_default_values_named, prefer_expression_function_bodies, annotate_overrides, invalid_annotation_target, unnecessary_question_mark

part of 'client_states.dart';

// **************************************************************************
// FreezedGenerator
// **************************************************************************

T _$identity<T>(T value) => value;

final _privateConstructorUsedError = UnsupportedError(
  'It seems like you constructed your class using `MyClass._()`. This constructor is only meant to be used by freezed and you are not supposed to need it nor use it.\nPlease check the documentation here for more information: https://github.com/rrousselGit/freezed#adding-getters-and-methods-to-our-models',
);

/// @nodoc
mixin _$ClientHomeState {
  int get activeOrders => throw _privateConstructorUsedError;

  /// Create a copy of ClientHomeState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $ClientHomeStateCopyWith<ClientHomeState> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $ClientHomeStateCopyWith<$Res> {
  factory $ClientHomeStateCopyWith(
    ClientHomeState value,
    $Res Function(ClientHomeState) then,
  ) = _$ClientHomeStateCopyWithImpl<$Res, ClientHomeState>;
  @useResult
  $Res call({int activeOrders});
}

/// @nodoc
class _$ClientHomeStateCopyWithImpl<$Res, $Val extends ClientHomeState>
    implements $ClientHomeStateCopyWith<$Res> {
  _$ClientHomeStateCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of ClientHomeState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? activeOrders = null}) {
    return _then(
      _value.copyWith(
            activeOrders: null == activeOrders
                ? _value.activeOrders
                : activeOrders // ignore: cast_nullable_to_non_nullable
                      as int,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$ClientHomeStateImplCopyWith<$Res>
    implements $ClientHomeStateCopyWith<$Res> {
  factory _$$ClientHomeStateImplCopyWith(
    _$ClientHomeStateImpl value,
    $Res Function(_$ClientHomeStateImpl) then,
  ) = __$$ClientHomeStateImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({int activeOrders});
}

/// @nodoc
class __$$ClientHomeStateImplCopyWithImpl<$Res>
    extends _$ClientHomeStateCopyWithImpl<$Res, _$ClientHomeStateImpl>
    implements _$$ClientHomeStateImplCopyWith<$Res> {
  __$$ClientHomeStateImplCopyWithImpl(
    _$ClientHomeStateImpl _value,
    $Res Function(_$ClientHomeStateImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of ClientHomeState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? activeOrders = null}) {
    return _then(
      _$ClientHomeStateImpl(
        activeOrders: null == activeOrders
            ? _value.activeOrders
            : activeOrders // ignore: cast_nullable_to_non_nullable
                  as int,
      ),
    );
  }
}

/// @nodoc

class _$ClientHomeStateImpl implements _ClientHomeState {
  const _$ClientHomeStateImpl({this.activeOrders = 0});

  @override
  @JsonKey()
  final int activeOrders;

  @override
  String toString() {
    return 'ClientHomeState(activeOrders: $activeOrders)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$ClientHomeStateImpl &&
            (identical(other.activeOrders, activeOrders) ||
                other.activeOrders == activeOrders));
  }

  @override
  int get hashCode => Object.hash(runtimeType, activeOrders);

  /// Create a copy of ClientHomeState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$ClientHomeStateImplCopyWith<_$ClientHomeStateImpl> get copyWith =>
      __$$ClientHomeStateImplCopyWithImpl<_$ClientHomeStateImpl>(
        this,
        _$identity,
      );
}

abstract class _ClientHomeState implements ClientHomeState {
  const factory _ClientHomeState({final int activeOrders}) =
      _$ClientHomeStateImpl;

  @override
  int get activeOrders;

  /// Create a copy of ClientHomeState
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$ClientHomeStateImplCopyWith<_$ClientHomeStateImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$QuoteState {
  int get volumeLiters => throw _privateConstructorUsedError;
  String get window => throw _privateConstructorUsedError;
  bool get loading => throw _privateConstructorUsedError;
  List<SupplierQuote> get quotes => throw _privateConstructorUsedError;

  /// Create a copy of QuoteState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $QuoteStateCopyWith<QuoteState> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $QuoteStateCopyWith<$Res> {
  factory $QuoteStateCopyWith(
    QuoteState value,
    $Res Function(QuoteState) then,
  ) = _$QuoteStateCopyWithImpl<$Res, QuoteState>;
  @useResult
  $Res call({
    int volumeLiters,
    String window,
    bool loading,
    List<SupplierQuote> quotes,
  });
}

/// @nodoc
class _$QuoteStateCopyWithImpl<$Res, $Val extends QuoteState>
    implements $QuoteStateCopyWith<$Res> {
  _$QuoteStateCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of QuoteState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? volumeLiters = null,
    Object? window = null,
    Object? loading = null,
    Object? quotes = null,
  }) {
    return _then(
      _value.copyWith(
            volumeLiters: null == volumeLiters
                ? _value.volumeLiters
                : volumeLiters // ignore: cast_nullable_to_non_nullable
                      as int,
            window: null == window
                ? _value.window
                : window // ignore: cast_nullable_to_non_nullable
                      as String,
            loading: null == loading
                ? _value.loading
                : loading // ignore: cast_nullable_to_non_nullable
                      as bool,
            quotes: null == quotes
                ? _value.quotes
                : quotes // ignore: cast_nullable_to_non_nullable
                      as List<SupplierQuote>,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$QuoteStateImplCopyWith<$Res>
    implements $QuoteStateCopyWith<$Res> {
  factory _$$QuoteStateImplCopyWith(
    _$QuoteStateImpl value,
    $Res Function(_$QuoteStateImpl) then,
  ) = __$$QuoteStateImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({
    int volumeLiters,
    String window,
    bool loading,
    List<SupplierQuote> quotes,
  });
}

/// @nodoc
class __$$QuoteStateImplCopyWithImpl<$Res>
    extends _$QuoteStateCopyWithImpl<$Res, _$QuoteStateImpl>
    implements _$$QuoteStateImplCopyWith<$Res> {
  __$$QuoteStateImplCopyWithImpl(
    _$QuoteStateImpl _value,
    $Res Function(_$QuoteStateImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of QuoteState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({
    Object? volumeLiters = null,
    Object? window = null,
    Object? loading = null,
    Object? quotes = null,
  }) {
    return _then(
      _$QuoteStateImpl(
        volumeLiters: null == volumeLiters
            ? _value.volumeLiters
            : volumeLiters // ignore: cast_nullable_to_non_nullable
                  as int,
        window: null == window
            ? _value.window
            : window // ignore: cast_nullable_to_non_nullable
                  as String,
        loading: null == loading
            ? _value.loading
            : loading // ignore: cast_nullable_to_non_nullable
                  as bool,
        quotes: null == quotes
            ? _value._quotes
            : quotes // ignore: cast_nullable_to_non_nullable
                  as List<SupplierQuote>,
      ),
    );
  }
}

/// @nodoc

class _$QuoteStateImpl implements _QuoteState {
  const _$QuoteStateImpl({
    this.volumeLiters = 5000,
    this.window = "8-12",
    this.loading = false,
    final List<SupplierQuote> quotes = const [],
  }) : _quotes = quotes;

  @override
  @JsonKey()
  final int volumeLiters;
  @override
  @JsonKey()
  final String window;
  @override
  @JsonKey()
  final bool loading;
  final List<SupplierQuote> _quotes;
  @override
  @JsonKey()
  List<SupplierQuote> get quotes {
    if (_quotes is EqualUnmodifiableListView) return _quotes;
    // ignore: implicit_dynamic_type
    return EqualUnmodifiableListView(_quotes);
  }

  @override
  String toString() {
    return 'QuoteState(volumeLiters: $volumeLiters, window: $window, loading: $loading, quotes: $quotes)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$QuoteStateImpl &&
            (identical(other.volumeLiters, volumeLiters) ||
                other.volumeLiters == volumeLiters) &&
            (identical(other.window, window) || other.window == window) &&
            (identical(other.loading, loading) || other.loading == loading) &&
            const DeepCollectionEquality().equals(other._quotes, _quotes));
  }

  @override
  int get hashCode => Object.hash(
    runtimeType,
    volumeLiters,
    window,
    loading,
    const DeepCollectionEquality().hash(_quotes),
  );

  /// Create a copy of QuoteState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$QuoteStateImplCopyWith<_$QuoteStateImpl> get copyWith =>
      __$$QuoteStateImplCopyWithImpl<_$QuoteStateImpl>(this, _$identity);
}

abstract class _QuoteState implements QuoteState {
  const factory _QuoteState({
    final int volumeLiters,
    final String window,
    final bool loading,
    final List<SupplierQuote> quotes,
  }) = _$QuoteStateImpl;

  @override
  int get volumeLiters;
  @override
  String get window;
  @override
  bool get loading;
  @override
  List<SupplierQuote> get quotes;

  /// Create a copy of QuoteState
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$QuoteStateImplCopyWith<_$QuoteStateImpl> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
mixin _$OrdersState {
  List<OrderSummary> get items => throw _privateConstructorUsedError;

  /// Create a copy of OrdersState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  $OrdersStateCopyWith<OrdersState> get copyWith =>
      throw _privateConstructorUsedError;
}

/// @nodoc
abstract class $OrdersStateCopyWith<$Res> {
  factory $OrdersStateCopyWith(
    OrdersState value,
    $Res Function(OrdersState) then,
  ) = _$OrdersStateCopyWithImpl<$Res, OrdersState>;
  @useResult
  $Res call({List<OrderSummary> items});
}

/// @nodoc
class _$OrdersStateCopyWithImpl<$Res, $Val extends OrdersState>
    implements $OrdersStateCopyWith<$Res> {
  _$OrdersStateCopyWithImpl(this._value, this._then);

  // ignore: unused_field
  final $Val _value;
  // ignore: unused_field
  final $Res Function($Val) _then;

  /// Create a copy of OrdersState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? items = null}) {
    return _then(
      _value.copyWith(
            items: null == items
                ? _value.items
                : items // ignore: cast_nullable_to_non_nullable
                      as List<OrderSummary>,
          )
          as $Val,
    );
  }
}

/// @nodoc
abstract class _$$OrdersStateImplCopyWith<$Res>
    implements $OrdersStateCopyWith<$Res> {
  factory _$$OrdersStateImplCopyWith(
    _$OrdersStateImpl value,
    $Res Function(_$OrdersStateImpl) then,
  ) = __$$OrdersStateImplCopyWithImpl<$Res>;
  @override
  @useResult
  $Res call({List<OrderSummary> items});
}

/// @nodoc
class __$$OrdersStateImplCopyWithImpl<$Res>
    extends _$OrdersStateCopyWithImpl<$Res, _$OrdersStateImpl>
    implements _$$OrdersStateImplCopyWith<$Res> {
  __$$OrdersStateImplCopyWithImpl(
    _$OrdersStateImpl _value,
    $Res Function(_$OrdersStateImpl) _then,
  ) : super(_value, _then);

  /// Create a copy of OrdersState
  /// with the given fields replaced by the non-null parameter values.
  @pragma('vm:prefer-inline')
  @override
  $Res call({Object? items = null}) {
    return _then(
      _$OrdersStateImpl(
        items: null == items
            ? _value._items
            : items // ignore: cast_nullable_to_non_nullable
                  as List<OrderSummary>,
      ),
    );
  }
}

/// @nodoc

class _$OrdersStateImpl implements _OrdersState {
  const _$OrdersStateImpl({final List<OrderSummary> items = const []})
    : _items = items;

  final List<OrderSummary> _items;
  @override
  @JsonKey()
  List<OrderSummary> get items {
    if (_items is EqualUnmodifiableListView) return _items;
    // ignore: implicit_dynamic_type
    return EqualUnmodifiableListView(_items);
  }

  @override
  String toString() {
    return 'OrdersState(items: $items)';
  }

  @override
  bool operator ==(Object other) {
    return identical(this, other) ||
        (other.runtimeType == runtimeType &&
            other is _$OrdersStateImpl &&
            const DeepCollectionEquality().equals(other._items, _items));
  }

  @override
  int get hashCode =>
      Object.hash(runtimeType, const DeepCollectionEquality().hash(_items));

  /// Create a copy of OrdersState
  /// with the given fields replaced by the non-null parameter values.
  @JsonKey(includeFromJson: false, includeToJson: false)
  @override
  @pragma('vm:prefer-inline')
  _$$OrdersStateImplCopyWith<_$OrdersStateImpl> get copyWith =>
      __$$OrdersStateImplCopyWithImpl<_$OrdersStateImpl>(this, _$identity);
}

abstract class _OrdersState implements OrdersState {
  const factory _OrdersState({final List<OrderSummary> items}) =
      _$OrdersStateImpl;

  @override
  List<OrderSummary> get items;

  /// Create a copy of OrdersState
  /// with the given fields replaced by the non-null parameter values.
  @override
  @JsonKey(includeFromJson: false, includeToJson: false)
  _$$OrdersStateImplCopyWith<_$OrdersStateImpl> get copyWith =>
      throw _privateConstructorUsedError;
}
