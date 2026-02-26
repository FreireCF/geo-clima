🧠 Projeto: Sistema de Rastreamento de CEP + Clima Integrado

APIs para consumir

📍 ViaCEP
🌦️ OpenWeather

🎯 Ideia

O usuário digita um CEP e o sistema:

1. Consulta endereço pelo ViaCEP
2. Pega a cidade retornada
3. Consulta o clima atual da cidade
4. Mostra um relatório completo

💻 Fluxo no Terminal

Digite o CEP:
65000-000

📍 Endereço:
Logradouro: ...
Bairro: ...
Cidade: São Luís
Estado: MA

🌦️ Clima Atual:
Temperatura: 31°C
Sensação térmica: 34°C
Umidade: 70%
Descrição: céu parcialmente nublado

🏗️ Estrutura sugerida


src/
 ├── Main.java
 ├── service/
 │     ├── CepService.java
 │     └── WeatherService.java
 ├── model/
 │     ├── Address.java
 │     └── Weather.java
 ├── exception/
       └── ApiException.java


🧠 Desafios 

️Cache em memória

Se o usuário consultar o mesmo CEP novamente, não chamar API de novo.

️⃣ Histórico de consultas

Salvar em arquivo:

```
historico.json
```

Com:

* CEP
* Cidade
* Data da consulta
* Temperatura

---

## 3️⃣ Tratamento inteligente de erro

* CEP inválido
* Cidade não encontrada na API de clima
* API key inválida
* Timeout

---