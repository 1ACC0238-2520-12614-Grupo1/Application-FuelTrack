import 'package:flutter/material.dart';
import 'package:flutter/services.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import 'package:uuid/uuid.dart'; // Necesario para generar IDs

// Importamos el repositorio y modelos de datos
import '../../../di/fake_repos_provider.dart';
import '../../../di/models.dart';
import '../../../common/ui/card_utils.dart'; // Aquí irá CardBrand, luhnCheck, etc.

class PaymentScreen extends ConsumerStatefulWidget {
  const PaymentScreen({super.key});

  @override
  ConsumerState<PaymentScreen> createState() => _PaymentScreenState();
}

class _PaymentScreenState extends ConsumerState<PaymentScreen> {
  // Estado local (similar a 'var holder by remember { mutableStateOf(...) }')
  late CreditCard? savedCard;
  late String holder;
  late String numberRaw;
  late String exp;
  late String cvv;
  bool rememberCard = true;
  String? feedback;

  @override
  void initState() {
    super.initState();
    final repo = ref.read(fakeReposProvider);
    savedCard = repo.getCard();

    // Inicialización del estado
    holder = savedCard?.holder ?? "";
    numberRaw = savedCard?.number?.replaceAll(RegExp(r'\D'), '') ?? "";
    exp = savedCard?.exp ?? "";
    cvv = savedCard?.cvv ?? "";
  }

  @override
  Widget build(BuildContext context) {
    final repo = ref.read(fakeReposProvider);

    // Lógica de validaciones (análoga a remember(numberRaw) { ... })
    final brand = detectBrand(numberRaw); // Necesita la utilidad CardBrand
    final canSave = holder.isNotEmpty && !numberError(numberRaw, brand) && !expError(exp) && !cvvError(cvv, brand);

    return Scaffold(
      appBar: AppBar(title: const Text("Método de Pago")), // El Shell no pone el AppBar
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          children: [
            // CardMock(holder: holder, number: ..., exp: exp, brand: brand), // Componente UI a migrar

            // Campo Titular
            TextField(
              controller: TextEditingController(text: holder),
              onChanged: (v) => setState(() => holder = v),
              decoration: const InputDecoration(labelText: "Titular"),
            ),
            // ... (Otros campos y botones, usando repo.saveCard(CreditCard(...)) )

            // Botón Guardar
            ElevatedButton(
                onPressed: canSave ? () async {
                  if (rememberCard) {
                    await repo.saveCard(CreditCard(
                        holder: holder,
                        number: numberRaw,
                        exp: exp,
                        cvv: cvv
                    ));
                  }
                  setState(() => feedback = "Tarjeta guardada correctamente");
                } : null,
                child: const Text("Guardar tarjeta")
            ),

            // Botón Eliminar
            if (savedCard?.number.isNotEmpty == true)
              OutlinedButton(
                onPressed: () async {
                  await repo.saveCard(const CreditCard(holder: "", number: "", exp: "", cvv: ""));
                  setState(() {
                    holder = ""; numberRaw = ""; exp = ""; cvv = "";
                    feedback = "Tarjeta eliminada";
                  });
                },
                child: const Text("Eliminar tarjeta guardada"),
              ),
          ],
        ),
      ),
    );
  }
}