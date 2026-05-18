## 📱 Funcionalidades e Telas

* **Tela de Login (`MainActivity`):** Realiza a autenticação do usuário na plataforma através do *Firebase Auth* (Provedor Anônimo), garantindo uma sessão segura antes do acesso aos dados.
* **Tela de Perfil (`ProfileActivity`):** Exibe as informações do usuário conectado (identificação por e-mail) e atua como o painel central de navegação do aplicativo.
* **Tela de Registros (`RegisterActivity` & `ViewsRecordsActivity`):** Permite ao usuário criar novos registros (tarefas com título, descrição e data/hora automáticas) e lista em tempo real todos os registros salvos na nuvem vinculados exclusivamente ao seu usuário.

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java (Android Nativo)
* **IDE:** Android Studio
* **Banco de Dados:** Cloud Firestore (Firebase NoSQL)
* **Autenticação:** Firebase Authentication (Anonymous Sign-In)
* **Comunicação entre Telas:** Componentes nativos de `Intent` e passagem de parâmetros via `Bundle`

## 🚀 Como Executar o Projeto

1. Clone este repositório em sua máquina local.
2. Abra o projeto no **Android Studio**.
3. Certifique-se de manter o arquivo `google-services.json` configurado na pasta `app/` para a comunicação com o Firebase.
4. Compile e execute o projeto em um emulador ou dispositivo físico via USB.
