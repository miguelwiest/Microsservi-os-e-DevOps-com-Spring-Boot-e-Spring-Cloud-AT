# Guia de Implementação - Assessment (DR3)

Este projeto contém uma arquitetura de microsserviços simples para um sistema de E-commerce.

## Estrutura do Projeto

```
/
├── product-service/  (código java)
├── order-service/    (código java)
├── k8s/              (arquivos yaml)
└── README.md         (instruções)
```

## Como Rodar

### Pré-requisitos

*   Java 17+
*   Maven
*   Docker
*   Minikube

### Passos

1.  **Construir os projetos:**

    Execute os seguintes comandos para construir os arquivos JAR para cada serviço:

    ```bash
    cd product-service
    mvn clean install
    cd ../order-service
    mvn clean install
    cd ..
    ```

2.  **Construir as Imagens Docker:**

    Substitua `seu-user` pelo seu nome de usuário do Docker Hub.

    ```bash
    docker build -t seu-user/product-service:latest product-service
    docker build -t seu-user/order-service:latest order-service
    ```

3.  **Enviar as Imagens para o Docker Hub:**

    ```bash
    docker push seu-user/product-service:latest
    docker push seu-user/order-service:latest
    ```

4.  **Iniciar o Minikube:**

    ```bash
    minikube start
    ```

5.  **Aplicar os Manifestos do Kubernetes:**

    ```bash
    kubectl apply -f k8s/
    ```

6.  **Acessar o Serviço:**

    Para acessar o `order-service`, encontre a URL do serviço:

    ```bash
    minikube service order-service --url
    ```

    Você pode então fazer um POST para a URL retornada com o seguinte corpo:

    ```json
    {
        "productId": 1
    }
    ```
