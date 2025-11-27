# 🛍️ Sistema de Catálogo de Produtos

Este projeto é um **sistema de listagem e consulta de produtos**, desenvolvido em Java seguindo o padrão **MVC** e utilizando um **arquivo JSON como mock de dados**.  
A aplicação permite visualizar categorias, subcategorias, fornecedores e fazer busca detalhada de produtos.

---

### 🔍 **Descrição das camadas**

- **model/** → Classes que representam as entidades do sistema (Produto, Categoria, Subcategoria, Fornecedor).  
- **repository/** → Responsável por ler o arquivo `mock.json` e carregar os dados.  
- **controller/** → Processa ações do usuário e acessa o repositório.  
- **view/** → Interface de texto com o usuário (menu no console). 

---

## 📦 **Funcionalidades**

✔ Exibir vitrine de produtos  
✔ Listar todos os produtos  
✔ Listar categorias  
✔ Listar subcategorias  
✔ Listar fornecedores  
✔ Busca por produto  
✔ Arquitetura organizada com MVC  
✔ Não usa banco de dados, apenas um mock  

