# Sistema de Gestão de Créditos/Tokens para Reciclagem
## MVP com Hyperledger Fabric

Projeto de TCC - IFBA Santo Antônio de Jesus

### Estrutura do Projeto

hyperledge-waste-management/
├── network/ # Configuração da rede Fabric
│ ├── crypto-config/ # Certificados e chaves geradas
│ ├── channel-artifacts/ # Artefatos de canais
│ └── docker-compose/ # Arquivos de composição
├── chaincode/ # Smart contracts
│ └── java/
│ └── waste-token-chaincode/ # Chaincode em Java
├── application/ # Aplicação frontend/backend
│ ├── api/ # API REST (backend)
│ └── frontend/ # Interface web
├── docs/ # Documentação
└── scripts/ # Scripts auxiliares

### 3.2 Explicação de Cada Diretório

| Diretório | Propósito | O que Contém |
|-----------|-----------|-------------|
| `network/` | Configuração da rede Blockchain | Certificados, configurações, docker-compose |
| `crypto-config/` | Gerado automaticamente | Arquivos PKI (certificados, chaves privadas) |
| `channel-artifacts/` | Gerado automaticamente | Blocos gênesis, definição de canais |
| `docker-compose/` | Orquestração de containers | Arquivos YAML para subir peers, orderers, CAs |
| `chaincode/java/` | Smart contracts | Código Java que executa no blockchain |
| `application/api/` | Backend da aplicação | API REST que interage com o blockchain |
| `application/frontend/` | Interface web | Aplicação web para usuários finais |
| `docs/` | Documentação | Arquivos de documentação do projeto |
| `scripts/` | Automação | Scripts bash para setup, deploy, etc. |

## PARTE 4: ARQUIVOS DE CONFIGURAÇÃO INICIAL

### 4.1 Entender os Arquivos de Configuração

Para o MVP, você precisa de 2 arquivos principais:

1. **crypto-config.yaml** - Define as organizações e identidades
2. **configtx.yaml** - Define canais, políticas de consenso, ordenadores

### 4.2 Criar crypto-config.yaml

Este arquivo define a estrutura organizacional da rede.

O que cada seção significa:
```text
OrdererOrgs:              # Organizações que controlam o serviço de ordenação
  - Name: Orderer        # Nome da organização
    Domain: orderer.example.com  # Domínio (usado em certificados)
    Specs:
      - Hostname: orderer  # Nome do nó ordenador

PeerOrgs:               # Organizações que executam peers
  - Name: IFBA          # Nome da primeira organização (IFBA)
    Domain: ifba.example.com  # Domínio
    Specs:
      - Hostname: peer0  # Primeiro peer
      - Hostname: peer1  # Segundo peer (redundância)
    Users:
      - Name: Admin     # Usuário administrador
      - Name: User1     # Usuário padrão

PORQUÊ ESSA CONFIGURAÇÃO:

- 2 Organizações (IFBA + RecyclingCenter): Simula dois stakeholders independentes

- 2 Peers por organização: Um para validação, outro para redundância

- Múltiplos usuários: Admin para operações privilegiadas, User1 para testes
```

4.3 Criar configtx.yaml
Define a topologia da rede, canais e políticas de consenso.

Explicação técnica do configtx.yaml:

```text
Organizations:        # Define as entidades participantes
  - Name: IFBA       # Nome da organização
    ID: IFBAMSP      # ID único (Membership Service Provider)
    MSPDir: ...      # Diretório onde estão os certificados
    AnchorPeers:     # Peer "âncora" (usado para gossip)
      - Host: peer0.ifba.example.com
        Port: 7051

Orderer:             # Configuração do serviço de ordenação
  OrdererType: etcdraft  # Tipo de consenso (etcdraft = Raft)
  BatchSize:
    MaxMessageCount: 500  # Máximo de transações por bloco
```