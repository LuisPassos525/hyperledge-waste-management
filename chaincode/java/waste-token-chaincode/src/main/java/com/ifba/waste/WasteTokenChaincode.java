package com.ifba.waste;

import org.hyperledger.fabric.shim.ChaincodeBase;
import org.hyperledger.fabric.shim.ChaincodeStub;
import org.hyperledger.fabric.shim.Chaincode.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * WasteTokenChaincode
 * 
 * Smart contract para gerenciamento de tokens de reciclagem
 * Sistema de créditos para incentivo de reciclagem de latinhas
 * 
 * ETAPA 1: Estrutura básica e configuração
 * Será expandido nas próximas etapas com funcionalidades completas
 */
public class WasteTokenChaincode extends ChaincodeBase {

    // Logger para debug e auditoria
    private static final Logger logger = LoggerFactory.getLogger(WasteTokenChaincode.class);

    /**
     * Inicialização do chaincode
     * Chamado quando o chaincode é instalado/atualizado
     * 
     * @param stub Interface do Fabric para interagir com ledger
     * @return Response de sucesso ou erro
     */
    @Override
    public Response init(ChaincodeStub stub) {
        logger.info("========== INIT - Inicializando Waste Token Chaincode ==========");
        
        try {
            String function = stub.getFunction();
            List<String> args = stub.getParameters();
            
            logger.info("Função de inicialização: {}", function);
            logger.info("Número de parâmetros: {}", args.size());
            
            // Para MVP, inicialização simples
            logger.info("Chaincode inicializado com sucesso");
            return newSuccessResponse("Waste Token Chaincode inicializado com sucesso");
            
        } catch (Exception e) {
            logger.error("Erro durante inicialização: ", e);
            return newErrorResponse("Erro na inicialização: " + e.getMessage());
        }
    }

    /**
     * Invocação de funções do chaincode
     * Chamado para cada transação
     * 
     * @param stub Interface do Fabric para interagir com ledger
     * @return Response com resultado da operação
     */
    @Override
    public Response invoke(ChaincodeStub stub) {
        logger.info("========== INVOKE - Iniciando transação ==========");
        
        try {
            String function = stub.getFunction();
            List<String> params = stub.getParameters();
            
            logger.info("Função solicitada: {}", function);
            logger.info("Número de parâmetros: {}", params.size());
            
            // Roteamento de funções
            switch (function) {
                case "initLedger":
                    logger.info("Executando: initLedger");
                    return initLedger(stub, params);
                    
                case "createUser":
                    logger.info("Executando: createUser");
                    return createUser(stub, params);
                    
                case "getUser":
                    logger.info("Executando: getUser");
                    return getUser(stub, params);
                    
                case "recordRecycling":
                    logger.info("Executando: recordRecycling");
                    return recordRecycling(stub, params);
                    
                case "queryAllUsers":
                    logger.info("Executando: queryAllUsers");
                    return queryAllUsers(stub);
                    
                case "getTokenBalance":
                    logger.info("Executando: getTokenBalance");
                    return getTokenBalance(stub, params);
                    
                default:
                    logger.warn("Função desconhecida: {}", function);
                    return newErrorResponse("Função desconhecida: " + function);
            }
            
        } catch (Exception e) {
            logger.error("Erro durante invoke: ", e);
            return newErrorResponse("Erro na execução: " + e.getMessage());
        }
    }

    /**
     * Inicializa o ledger com dados de exemplo
     * ETAPA 2: Será implementado
     */
    private Response initLedger(ChaincodeStub stub, List<String> params) {
        logger.info("=== initLedger ===");
        // Será implementado na ETAPA 2
        return newSuccessResponse("{\"status\": \"Ledger pronto para receber dados\"}");
    }

    /**
     * Cria um novo usuário no sistema
     * ETAPA 2: Será implementado
     * 
     * @param params [userId, userName, userType, initialTokens]
     */
    private Response createUser(ChaincodeStub stub, List<String> params) {
        logger.info("=== createUser ===");
        
        if (params.size() < 3) {
            String erro = "Parâmetros insuficientes. Esperado: [userId, userName, userType]";
            logger.error(erro);
            return newErrorResponse(erro);
        }
        
        // Será implementado na ETAPA 2
        return newSuccessResponse("{\"status\": \"Usuário será criado\"}");
    }

    /**
     * Obtém informações de um usuário
     * ETAPA 2: Será implementado
     * 
     * @param params [userId]
     */
    private Response getUser(ChaincodeStub stub, List<String> params) {
        logger.info("=== getUser ===");
        
        if (params.isEmpty()) {
            String erro = "userId é obrigatório";
            logger.error(erro);
            return newErrorResponse(erro);
        }
        
        // Será implementado na ETAPA 2
        return newSuccessResponse("{}");
    }

    /**
     * Registra uma ação de reciclagem e atribui tokens
     * ETAPA 2: Será implementado
     * 
     * @param params [userId, itemType, quantity]
     */
    private Response recordRecycling(ChaincodeStub stub, List<String> params) {
        logger.info("=== recordRecycling ===");
        
        if (params.size() < 3) {
            String erro = "Parâmetros insuficientes. Esperado: [userId, itemType, quantity]";
            logger.error(erro);
            return newErrorResponse(erro);
        }
        
        // Será implementado na ETAPA 2
        return newSuccessResponse("{\"status\": \"Reciclagem registrada com sucesso\"}");
    }

    /**
     * Consulta todos os usuários
     * ETAPA 2: Será implementado
     */
    private Response queryAllUsers(ChaincodeStub stub) {
        logger.info("=== queryAllUsers ===");
        // Será implementado na ETAPA 2
        return newSuccessResponse("[]");
    }

    /**
     * Consulta saldo de tokens de um usuário
     * ETAPA 2: Será implementado
     * 
     * @param params [userId]
     */
    private Response getTokenBalance(ChaincodeStub stub, List<String> params) {
        logger.info("=== getTokenBalance ===");
        
        if (params.isEmpty()) {
            String erro = "userId é obrigatório";
            logger.error(erro);
            return newErrorResponse(erro);
        }
        
        // Será implementado na ETAPA 2
        return newSuccessResponse("{\"balance\": 0}");
    }

    /**
     * Ponto de entrada do chaincode
     * Inicia o servidor gRPC que aceita requisições do Fabric
     */
    public static void main(String[] args) {
        logger.info("████████████████████████████████████████████████████");
        logger.info("█  Waste Token Chaincode - Sistema de Reciclagem   █");
        logger.info("█  Iniciando servidor gRPC para Hyperledger Fabric █");
        logger.info("████████████████████████████████████████████████████");
        
        new WasteTokenChaincode().start(args);
        
        logger.info("Servidor gRPC iniciado com sucesso");
    }
}
