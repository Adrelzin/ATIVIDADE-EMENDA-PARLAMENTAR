import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        List<Emenda> emendas = new ArrayList<>();
        
        List<Documento> docsFD1 = new ArrayList<>();
		docsFD1.add(new Documento(LocalDate.of(2024, 4, 30), "empenho", 928932.00, "Transferência"));		
		docsFD1.add(new Documento(LocalDate.of(2024, 4, 30), "empenho", 71068.00, "Transferência"));
		docsFD1.add(new Documento(LocalDate.of(2024, 9, 5), "liquidação", 0.00, "Transferência"));
		docsFD1.add(new Documento(LocalDate.of(2024, 5, 10), "pagamento", 2574300.00, "Transferência"));

		HashMap<String, String> conveniosFD1 = new HashMap<>();
		conveniosFD1.put("SAUDE-5118", "ATENÇÃO ESPECIALIZADA À SAÚDE"); 
		conveniosFD1.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial"); 

		HashMap<String, String> acordosFD1 = new HashMap<>();
		acordosFD1.put("PO-0000", "INCREMENTO TEMPORÁRIO AO CUSTEIO DOS SERVIÇOS DE ASSISTÊNCIA HOSPITALAR E AMBULATORIAL");
		acordosFD1.put("ACAO-2E90", "INCREMENTO TEMPORÁRIO - DESPESAS DIVERSAS");

		EmendaIndividual emendaFD1 = new EmendaIndividual(
			"202441750004", "TÚLIO GADELHA", 2574300.00, 2024, "Individual", 
			docsFD1, conveniosFD1, acordosFD1, 
			"TÚLIO GADELHA", "Transferências com Finalidade Definida"
		);
		emendas.add(emendaFD1);
        
		List<Documento> docsFD2 = new ArrayList<>();
		docsFD2.add(new Documento(LocalDate.of(2022, 6, 2), "empenho", 429205.00, "Transferência"));
		docsFD2.add(new Documento(LocalDate.of(2022, 6, 22), "liquidação", 0.00, "Transferência"));
		docsFD2.add(new Documento(LocalDate.of(2022, 6, 23), "pagamento", 429205.00, "Transferência"));

		HashMap<String, String> conveniosFD2 = new HashMap<>();
		conveniosFD2.put("SAUDE-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE"); 
		conveniosFD2.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial"); 

		HashMap<String, String> acordosFD2 = new HashMap<>();
		acordosFD2.put("PO-0000", "ESTRUTURACAO DE UNIDADES DE ATENCAO ESPECIALIZADA EM SAUDE - DESPESAS DIVERSAS");
		acordosFD2.put("ACAO-8535 ", "ESTRUTURACAO DE UNIDADES DE ATENCAO ESPECIALIZADA EM SAUDE");

		EmendaIndividual emendaFD2 = new EmendaIndividual(
			"202241750023", "TÚLIO GADELHA", 429205.00, 2022, "Individual", 
			docsFD2, conveniosFD2, acordosFD2, 
			"TÚLIO GADELHA", "Transferências com Finalidade Definida"
		);
		emendas.add(emendaFD2);
		
		List<Documento> docsFD3 = new ArrayList<>();
		docsFD3.add(new Documento(LocalDate.of(2024, 6, 11), "empenho", 150000.00, "Transferência"));
		docsFD3.add(new Documento(LocalDate.of(2024, 6, 11), "empenho", 50000.00, "Transferência"));
		docsFD3.add(new Documento(LocalDate.of(2024, 8, 19), "liquidação", 0.00, "Transferência"));
		docsFD3.add(new Documento(LocalDate.of(2024, 8, 19), "pagamento", 200000.00, "Transferência"));

		HashMap<String, String> conveniosFD3 = new HashMap<>();
		conveniosFD3.put("FUNCAO-14 ", "Direitos da cidadania");
		conveniosFD3.put("SUBFUNCAO-422", "Direitos individuais, coletivos e difusos"); 
		conveniosFD3.put("PROGRAMA-5663 ", "AUTONOMIA ECONOMICA DAS MULHERES"); 

		HashMap<String, String> acordosFD3 = new HashMap<>();
		acordosFD3.put("PO-0000", "IGUALDADE DE DIREITOS E AUTONOMIA ECONOMICA DAS MULHERES - DESPESAS DIVERSAS");
		acordosFD3.put("ACAO-21GG", "APOIO AS INICIATIVAS DE PROMOCAO DA IGUALDADE DE DIREITOS E AUTONOMIA ECONOMICA DAS MULHERES");

		EmendaIndividual emendaFD3 = new EmendaIndividual(
			"202441750006", "TÚLIO GADELHA", 200000.00, 2024, "Individual", 
			docsFD3, conveniosFD3, acordosFD3, 
			"TÚLIO GADELHA", "Transferências com Finalidade Definida"
		);
		emendas.add(emendaFD3);
		
		//
		
		List<Documento> docsE1 = new ArrayList<>();
		docsE1.add(new Documento(LocalDate.of(2024, 6, 26), "empenho", 28000000.00, "Transferência Especial"));
		docsE1.add(new Documento(LocalDate.of(2024, 6, 28), "liquidação", 0.00, "Transferência Especial"));
		docsE1.add(new Documento(LocalDate.of(2024, 7, 3), "pagamento", 714815.44, "Transferência Especial"));
		docsE1.add(new Documento(LocalDate.of(2024, 12, 11), "liquidação", 0.00, "Transferência Especial"));
		docsE1.add(new Documento(LocalDate.of(2024, 12, 13), "pagamento", 2085184.56, "Transferência Especial"));

		HashMap<String, String> conveniosE1 = new HashMap<>();
		conveniosE1.put("FUNCAO-28", "Encargos especiais");
		conveniosE1.put("SUBFUNCAO-845", "Outras transferências");
		conveniosE1.put("PROGRAMA-0903", "OPERAÇÕES ESPECIAIS: TRANSFERÊNCIAS CONSTITUCIONAIS E AS DECORRENTES DE LEGISLAÇÃO ESPECÍFICA");

		HashMap<String, String> acordosE1 = new HashMap<>();
		acordosE1.put("ACAO-0EC2", "TRANSFERÊNCIAS ESPECIAIS");
		acordosE1.put("PO-0000", "TRANSFERÊNCIAS ESPECIAIS");

		EmendaIndividual emendaE1 = new EmendaIndividual(
			"202439850006", "FERNANDO RODOLFO", 28000000.00, 2024,                             
			"Individual", docsE1, conveniosE1, acordosE1,
			"FERNANDO RODOLFO", "Transferências Especiais (PIX)" 
		);
		emendas.add(emendaE1);
		
		List<Documento> docsE2 = new ArrayList<>();
		docsE2.add(new Documento(LocalDate.of(2024, 6, 26), "empenho", 5000000.00, "Transferência Especial"));
		docsE2.add(new Documento(LocalDate.of(2024, 12, 11), "liquidação", 0.00, "Transferência Especial"));
		docsE2.add(new Documento(LocalDate.of(2024, 12, 13), "pagamento", 5000000.00, "Transferência Especial"));

		HashMap<String, String> conveniosE2 = new HashMap<>();
		conveniosE2.put("FUNCAO-28", "Encargos especiais");
		conveniosE2.put("SUBFUNCAO-845", "Outras transferências");
		conveniosE2.put("PROGRAMA-0903", "OPERAÇÕES ESPECIAIS: TRANSFERÊNCIAS CONSTITUCIONAIS E AS DECORRENTES DE LEGISLAÇÃO ESPECÍFICA");

		HashMap<String, String> acordosE2 = new HashMap<>();
		acordosE2.put("ACAO-0EC2", "TRANSFERÊNCIAS ESPECIAIS");
		acordosE2.put("PO-0000", "TRANSFERÊNCIAS ESPECIAIS");

		EmendaIndividual emendaE2 = new EmendaIndividual(
			"202439850012", "FERNANDO RODOLFO", 5000000.00, 2024,                             
			"Individual", docsE2, conveniosE2, acordosE2,
			"FERNANDO RODOLFO", "Transferências Especiais (PIX)" 
		);
		emendas.add(emendaE2);
		
		
		List<Documento> docsE3 = new ArrayList<>();
		docsE3.add(new Documento(LocalDate.of(2021, 8, 9), "empenho", 5000000.00, "Transferência Especial"));
		docsE3.add(new Documento(LocalDate.of(2021, 9, 23), "liquidação", 0.00, "Transferência Especial"));
		docsE3.add(new Documento(LocalDate.of(2021, 9, 24), "pagamento", 5000000.00, "Transferência Especial"));

		HashMap<String, String> conveniosE3 = new HashMap<>();
		conveniosE3.put("FUNCAO-28", "Encargos especiais");
		conveniosE3.put("SUBFUNCAO-845", "Outras transferências");
		conveniosE3.put("PROGRAMA-0903", "OPERACOES ESPECIAIS: TRANSFERENCIAS CONSTITUCIONAIS E AS DECORRENTES DE LEGISLACAO ESPECIFICA");

		HashMap<String, String> acordosE3 = new HashMap<>();
		acordosE3.put("ACAO-0E62", "TRANSFERÊNCIAS ESPECIAIS");
		acordosE3.put("PO-0000", "TRANSFERÊNCIAS ESPECIAIS");

		EmendaIndividual emendaE3 = new EmendaIndividual(
			"202135390005", "LUCIANO BIVAR", 5000000.00, 2021,                             
			"Individual", docsE3, conveniosE3, acordosE3,
			"LUCIANO BIVAR", "Transferências Especiais (PIX)" 
		);
		emendas.add(emendaE3);
		
		//
		
        List<Documento> docsBD1 = new ArrayList<>();
        docsBD1.add(new Documento(LocalDate.of(2020, 5, 4), "empenho", 10495866.00, "Saúde"));
        docsBD1.add(new Documento(LocalDate.of(2020, 5, 12), "liquidação", 0.00, "Saúde"));
        docsBD1.add(new Documento(LocalDate.of(2020, 5, 13), "pagamento", 14730882.00, "Saúde"));
        
        HashMap<String, String> conveniosBD1 = new HashMap<>();
		conveniosBD1.put("FUNCAO-10", "Saúde");
		conveniosBD1.put("SUBFUNCAO-122", "Administração geral");
		conveniosBD1.put("PROGRAMA-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE");
        
        HashMap<String, String> acordosBD1 = new HashMap<>();
		acordosBD1.put("ACAO-21C0", "ENFRENTAMENTO DA EMERGENCIA DE SAUDE PUBLICA DE IMPORTANCIA INTERNACIONAL DECORRENTE DO CORONAVIRUS");
		acordosBD1.put("PO-CV50", "COVID-19 - MEDIDA PROVISORIA N. 941, DE 2 DE ABRIL DE 2020");
        
        List<String> parlamentaresBD1 = Arrays.asList(
			"FERNANDO BEZERRA COELHO", "HUMBERTO COSTA", "JARBAS VASCONCELOS",
			"ANDRÉ DE PAULA", "ANDRÉ FERREIRA", "AUGUSTO COUTINHO", 
			"CARLOS VERAS", "DANIEL COELHO", "DANILO CABRAL",
			"EDUARDO DA FONTE", "FELIPE CARRERAS", "FERNANDO COELHO FILHO",
			"FERNANDO MONTEIRO", "FERNANDO RODOLFO", "GONZAGA PATRIOTA",
			"JOÃO H. CAMPOS", "LUCIANO BIVAR", "MARÍLIA ARRAES",
			"OSSESIO SILVA", "RAUL HENRY", "RENILDO CALHEIROS",
			"RICARDO TEOBALDO", "SEBASTIÃO OLIVEIRA", "TADEU ALENCAR",
			"WOLNEY QUEIROZ"
		);
        
        EmendaDeBancada emendaBD1 = new EmendaDeBancada(
            "202071180003", "EMENDA DE BANCADA", 14730882.00, 2020, "Bancada",
            docsBD1, conveniosBD1, acordosBD1,
            parlamentaresBD1, "https://www.congressonacional.leg.br/documents/137784508/146970366/Pernambuco.pdf/98575aae-ac1e-4628-b9bc-ea5b754b8bb8",
            "AUGUSTO COUTINHO", "PE"
        );
        emendas.add(emendaBD1);
        
        List<Documento> docsBD2 = new ArrayList<>();
        docsBD2.add(new Documento(LocalDate.of(2023, 10, 20), "empenho", 3324142.00, "Saúde"));
        docsBD2.add(new Documento(LocalDate.of(2025, 5, 9), "liquidação", 0.00, "Saúde"));
        docsBD2.add(new Documento(LocalDate.of(2025, 5, 12), "pagamento", 1642005.99, "Saúde"));
        
        HashMap<String, String> conveniosBD2 = new HashMap<>();
		conveniosBD2.put("FUNCAO-10", "Saúde");
		conveniosBD2.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial");
		conveniosBD2.put("PROGRAMA-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE");
        
        HashMap<String, String> acordosBD2 = new HashMap<>();
		acordosBD2.put("ACAO-8535", "ESTRUTURACAO DE UNIDADES DE ATENCAO ESPECIALIZADA EM SAUDE");
		acordosBD2.put("PO-0000", "ESTRUTURACAO DE UNIDADES DE ATENCAO ESPECIALIZADA EM SAUDE - DESPESAS DIVERSAS");
        
        List<String> parlamentaresBD2 = Arrays.asList(
			"FERNANDO BEZERRA COELHO", "HUMBERTO COSTA", "JARBAS VASCONCELOS",
			"ANDRE DE PAULA", "ANDRÉ FERREIRA", "AUGUSTO COUTINHO", 
			"CARLOS VERAS", "DANIEL COELHO", "DANILO CABRAL",
			"EDUARDO DA FONTE", "FELIPE CARRERAS", "FERNANDO COELHO FILHO",
			"FERNANDO MONTEIRO", "FERNANDO RODOLFO", "GONZAGA PATRIOTA",
			"LUCIANO BIVAR", "MARÍLIA ARRAES", "MILTON COELHO",
			"OSSESIO SILVA", "PASTOR EURICO", "RAUL HENRY", 
			"RENILDO CALHEIROS", "RICARDO TEOBALDO", "SEBASTIÃO OLIVEIRA",
			"SILVIO COSTA FILHO", "TADEU ALENCAR", "TÚLIO GADÊLHA", "WOLNEY QUEIROZ"
		);
        
        EmendaDeBancada emendaBD2 = new EmendaDeBancada(
            "202371180010", "EMENDA DE BANCADA", 1642005.99, 2023, "Bancada",
            docsBD2, conveniosBD2, acordosBD2,
            parlamentaresBD2, "https://www.congressonacional.leg.br/documents/137784508/146970326/Pernambuco.pdf/ca5324e5-9a79-43c6-bd92-4a5d81501f42",
            "AUGUSTO COUTINHO", "PE"
        );
        emendas.add(emendaBD2);
        
		
        List<Documento> docsBD3 = new ArrayList<>();
        docsBD3.add(new Documento(LocalDate.of(2022, 4, 13), "empenho", 18822199.00, "Saúde"));
        docsBD3.add(new Documento(LocalDate.of(2022, 6, 10), "liquidação", 0.00, "Saúde"));
        docsBD3.add(new Documento(LocalDate.of(2022, 6, 10), "pagamento", 22532604.00, "Saúde"));
        
        HashMap<String, String> conveniosBD3 = new HashMap<>();
		conveniosBD3.put("FUNCAO-10", "Saúde");
		conveniosBD3.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial");
		conveniosBD3.put("PROGRAMA-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE");
        
        HashMap<String, String> acordosBD3 = new HashMap<>();
		acordosBD3.put("ACAO-2E90", " INCREMENTO TEMPORARIO AO CUSTEIO DOS SERVICOS DE ASSISTENCIA HOSPITALAR E AMBULATORIAL PARA CUMPRIMENTO DE METAS");
		acordosBD3.put("PO-0000", "INCREMENTO TEMPORARIO AO CUSTEIO DOS SERVICOS DE ASSISTENCIA HOSPITALAR E AMBULATORIAL PARA CUMPRIMENTO DE METAS - DESPESAS DIVERSAS");
        
        List<String> parlamentaresBD3 = Arrays.asList(
			 "FERNANDO BEZERRA COELHO", "HUMBERTO COSTA", "JARBAS VASCONCELOS",
			 "ANDRE DE PAULA","ANDRÉ FERREIRA","AUGUSTO COUTINHO","CARLOS VERAS",
			 "DANIEL COELHO","DANILO CABRAL","EDUARDO DA FONTE","FELIPE CARRERAS",
			 "FERNANDO COELHO FILHO","FERNANDO MONTEIRO","FERNANDO RODOLFO","GONZAGA PATRIOTA",
			 "LUCIANO BIVAR","MARÍLIA ARRAES","MILTON COELHO","OSSESIO SILVA","PASTOR EURICO",
			 "RAUL HENRY","RENILDO CALHEIROS","RICARDO TEOBALDO","SEBASTIÃO OLIVEIRA","SILVIO COSTA FILHO",
			 "TADEU ALENCAR","TÚLIO GADÊLHA","WOLNEY QUEIROZ"
		);
        
        EmendaDeBancada emendaBD3 = new EmendaDeBancada(
            "202271180011", "EMENDA DE BANCADA", 22532604.00, 2022, "Bancada",
            docsBD3, conveniosBD3, acordosBD3,
            parlamentaresBD3, "https://www.congressonacional.leg.br/documents/137784508/146970346/Pernambuco.pdf/9bb85336-d607-4440-a355-201b2eb76ad3",
            "AUGUSTO COUTINHO", "PE"
        );
        emendas.add(emendaBD3);
		
		//
        
        List<Documento> docsCM1 = new ArrayList<>();
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 18), "empenho", 4200000.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 30), "liquidação", 0.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 30), "liquidação", 0.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 30), "liquidação", 0.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 30), "liquidação", 0.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 30), "liquidação", 0.00, "Saúde"));
        docsCM1.add(new Documento(LocalDate.of(2024, 12, 31), "pagamento", 4200000.00, "Saúde"));
        
        HashMap<String, String> conveniosCM1 = new HashMap<>();
		conveniosCM1.put("FUNCAO-10", "Saúde");
		conveniosCM1.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial");
		conveniosCM1.put("PROGRAMA-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE");
        
        HashMap<String, String> acordosCM1 = new HashMap<>();
		acordosCM1.put("ACAO-6148", "ASSISTENCIA MEDICA QUALIFICADA E GRATUITA A TODOS OS NIVEIS DA POPULACAO E DESENVOLVIMENTO DE ATIVIDADES EDUCACIONAIS E DE PESQUISA NO CAMPO DA SAUDE - REDE SARAH DE HOSPITAIS DE REABILITACAO");
		acordosCM1.put("PO-0000", "ASSISTENCIA MEDICA QUALIFICADA E GRATUITA A TODOS OS NIVEIS DA POPULACAO E DESENVOLVIMENTO DE ATIVIDADES EDUCACIONAIS E DE PESQUISA NO CAMPO DA SAUDE - REDE SARAH DE HOSPITAIS DE REABILITACAO - DESPESAS");
        
        List<String> parlamentaresCM1 = Arrays.asList("NÃO CONSTA");
        
        EmendaDeComissao emendaCM1 = new EmendaDeComissao(
            "202060060004", "COMISSAO DE ASSUNTOS SOCIAIS - CAS", 4200000.00, 2024, "Comissão",
            docsCM1, conveniosCM1, acordosCM1,
            "https://www.camara.leg.br/comissoes/comissoes-permanentes#:~:text=S%C3%A3o%20%C3%B3rg%C3%A3os%20tem%C3%A1ticos%20formados%20pelos,%C3%A9%20renovada%20a%20cada%20ano.", parlamentaresCM1,
            "NÃO CONSTA", "COMISSAO DE ASSUNTOS SOCIAIS - CAS"
        );
        emendas.add(emendaCM1);
        
        List<Documento> docsCM2 = new ArrayList<>();
        docsCM2.add(new Documento(LocalDate.of(2020, 12, 30), "empenho", 3000000.00, "Saúde"));
        docsCM2.add(new Documento(LocalDate.of(2020, 12, 31), "liquidação", 0.00, "Saúde"));
        docsCM2.add(new Documento(LocalDate.of(2021,8, 19), "liquidação", 0.00, "Saúde"));
        docsCM2.add(new Documento(LocalDate.of(2021, 8, 20), "pagamento", 6000000.00, "Saúde"));
        
        HashMap<String, String> conveniosCM2 = new HashMap<>();
        conveniosCM2.put("FUNCAO-10", "Saúde");
        conveniosCM2.put("SUBFUNCAO-302", "Assistência hospitalar e ambulatorial");
        conveniosCM2.put("PROGRAMA-5018", "ATENÇÃO ESPECIALIZADA À SAÚDE");
        
        HashMap<String, String> acordosCM2 = new HashMap<>();
        acordosCM2.put("ACAO-2E90", "INCREMENTO TEMPORARIO AO CUSTEIO DOS SERVICOS DE ASSISTENCIA HOSPITALAR E AMBULATORIAL PARA CUMPRIMENTO DE METAS");
        acordosCM2.put("PO-0000", "INCREMENTO TEMPORARIO AO CUSTEIO DOS SERVICOS DE ASSISTENCIA HOSPITALAR E AMBULATORIAL PARA CUMPRIMENTO DE METAS - DESPESAS DIVERSAS");
        
        List<String> parlamentaresCM2 = Arrays.asList("NÃO CONSTA");
        
        EmendaDeComissao emendaCM2 = new EmendaDeComissao(
            "202060060005", "COMISSAO DE ASSUNTOS SOCIAIS - CAS", 6000000.00, 2020, "Comissão",
            docsCM2, conveniosCM2, acordosCM2,
            "https://www.camara.leg.br/comissoes/comissoes-permanentes#:~:text=S%C3%A3o%20%C3%B3rg%C3%A3os%20tem%C3%A1ticos%20formados%20pelos,%C3%A9%20renovada%20a%20cada%20ano.", parlamentaresCM2,
            "NÃO CONSTA", "COMISSAO DE ASSUNTOS SOCIAIS - CAS"
        );
        emendas.add(emendaCM2);
        
        List<Documento> docsCM3 = new ArrayList<>();
        docsCM3.add(new Documento(LocalDate.of(2020, 12, 29), "empenho", 50343.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2020, 12, 29), "empenho", 99657.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2020, 12, 31), "liquidação", 0.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2020, 12, 31), "liquidação", 0.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2021, 4, 13), "pagamento", 99657.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2021, 4, 13), "pagamento", 50343.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2021, 4, 13), "liquidação", 0.00, "Saúde"));
        docsCM3.add(new Documento(LocalDate.of(2021, 4, 13), "liquidação", 0.00, "Saúde"));
        
        HashMap<String, String> conveniosCM3 = new HashMap<>();
        conveniosCM3.put("FUNCAO-08", "Assitência Social");
        conveniosCM3.put("SUBFUNCAO-244", "Assistência comunitária");
        conveniosCM3.put("PROGRAMA-5031", "PROTECAO SOCIAL NO AMBITO DO SISTEMA UNICO DE ASSISTENCIA SOCIAL (SUAS)");
        
        HashMap<String, String> acordosCM3 = new HashMap<>();
		acordosCM3.put("ACAO-219G", "ESTRUTURACAO DA REDE DE SERVICOS E FORTALECIMENTO DA GESTAO DO SISTEMA UNICO DE ASSISTENCIA SOCIAL (SUAS)");
		acordosCM3.put("PO-0000", "ESTRUTURACAO DA REDE DE SERVICOS DO SISTEMA UNICO DE ASSISTENCIA SOCIAL (SUAS) - DESPESAS DIVERSAS");
        
        List<String> parlamentaresCM3 = Arrays.asList("NÃO CONSTA");
        
        EmendaDeComissao emendaCM3 = new EmendaDeComissao(
            "202060060002", "COMISSAO DE ASSUNTOS SOCIAIS - CAS ", 150000.00, 2020, "Comissão",
            docsCM3, conveniosCM3, acordosCM3,
            "https://www.camara.leg.br/comissoes/comissoes-permanentes#:~:text=S%C3%A3o%20%C3%B3rg%C3%A3os%20tem%C3%A1ticos%20formados%20pelos,%C3%A9%20renovada%20a%20cada%20ano.", parlamentaresCM3,
            "NÃO CONSTA", "COMISSAO DE ASSUNTOS SOCIAIS - CAS "
        );
        emendas.add(emendaCM3);
        
		//
		
        List<Documento> docsRT1 = new ArrayList<>();
        docsRT1.add(new Documento(LocalDate.of(2020, 11, 13), "empenho", 2040037.00, "Ciência e Tecnologia"));
        docsRT1.add(new Documento(LocalDate.of(2020, 12, 31), "liquidação", 0.00, "Ciência e Tecnologia"));
        docsRT1.add(new Documento(LocalDate.of(2021, 2, 1), "liquidação", 0.00, "Ciência e Tecnologia"));
        docsRT1.add(new Documento(LocalDate.of(2021, 2, 2), "pagamento", 620160.92, "Ciência e Tecnologia"));
        docsRT1.add(new Documento(LocalDate.of(2024, 3, 25), "liquidação", 0.00, "Ciência e Tecnologia"));
        
        HashMap<String, String> conveniosRT1 = new HashMap<>();
        conveniosRT1.put("FUNCAO-19", "Ciência e Tecnologia");
        conveniosRT1.put("SUBFUNCAO-571", "Desenvolvimento científico");
		conveniosRT1.put("PROGRAMA-2208", "TECNOLOGIAS APLICADAS, INOVACAO E DESENVOLVIMENTO SUSTENTAVEL");
        
		HashMap<String, String> acordosRT1 = new HashMap<>();
        acordosRT1.put("ACAO-20UT", "PROMOCAO DA PESQUISA, DESENVOLVIMENTO INOVACAO (PD&I) EM TECNOLOGIAS DIGITAIS");
        acordosRT1.put("PO-0000", "PROMOCAO DA PESQUISA, DO DESENVOLVIMENTO E DA INOVACAO EM TECNOLOGIAS DIGITAIS - DESPESAS DIVERSAS");
        
        EmendaDeRelator emendaRT1 = new EmendaDeRelator(
            "202081001458", "RELATOR GERAL", 620160.92, 2020, "Relator",
            docsRT1, conveniosRT1, acordosRT1,
            "RELATOR GERAL", "RELATOR GERAL"
        );
        emendas.add(emendaRT1);
        
        List<Documento> docsRT2 = new ArrayList<>();
        docsRT2.add(new Documento(LocalDate.of(2020, 2, 21), "empenho", 19600000.00, "Habitação"));
        docsRT2.add(new Documento(LocalDate.of(2020, 2, 21), "liquidação", 0.00, "Habitação"));
        docsRT2.add(new Documento(LocalDate.of(2020, 2, 26), "pagamento", 196000000.00, "Habitação"));
        docsRT2.add(new Documento(LocalDate.of(2020, 9, 2), "empenho", 800371.00, "Habitação"));
        docsRT2.add(new Documento(LocalDate.of(2020, 9, 16), "liquidação", 0.00, "Habitação"));
        docsRT2.add(new Documento(LocalDate.of(2020, 9, 19), "pagamento", 6617119.51, "Habitação"));
        
        HashMap<String, String> conveniosRT2 = new HashMap<>();
        conveniosRT2.put("FUNCAO-28", "Encargos especiais");
        conveniosRT2.put("SUBFUNCAO-845", "Outras transferências");
		conveniosRT2.put("PROGRAMA-2220", "MORADIA DIGNA");
        
        HashMap<String, String> acordosRT2 = new HashMap<>();
        acordosRT2.put("ACAO-00CY", "TRANSFERENCIAS AO FUNDO DE DESENVOLVIMENTO SOCIAL - FDS");
        acordosRT2.put("PO-0000", "TRANSFERENCIAS AO FUNDO DE DESENVOLVIMENTO SOCIAL - FDS (LEI N. 14.118, DE 2021) - DESPESAS DIVERSAS");
        
        EmendaDeRelator emendaRT2 = new EmendaDeRelator(
            "202081001485", "RELATOR GERAL", 196000000.00, 2020, "Relator",
            docsRT2, conveniosRT2, acordosRT2,
            "RELATOR GERAL", "RELATOR GERAL"
        );
        emendas.add(emendaRT2);
        
        List<Documento> docsRT3 = new ArrayList<>();
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "empenho", 1587635.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "empenho", 193019.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "empenho", 23014.12, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "empenho", 170004.88, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "liquidação", 0.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 26), "pagamento", 170004.88, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "liquidação", 0.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 21), "liquidação", 0.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 26), "pagamento", 1394616.00, "Saneamento"));
        docsRT3.add(new Documento(LocalDate.of(2020, 2, 26), "pagamento", 23014.12, "Saneamento"));
        
        HashMap<String, String> conveniosRT3 = new HashMap<>();
        conveniosRT3.put("FUNCAO-17", "Saneamento");
        conveniosRT3.put("SUBFUNCAO-845", "Saneamento básico urbano");
		conveniosRT3.put("PROGRAMA-2222", "SANEAMENTO BASICO");
        
        HashMap<String, String> acordosRT3 = new HashMap<>();
        acordosRT3.put("ACAO-MU", "Múltiplo");
        acordosRT3.put("PO-0000", "APOIO A IMPLANTACAO, AMPLIACAO OU MELHORIAS EM SISTEMAS DE ABASTECIMENTO DE AGUA EM MUNICIPIOS COM POPULACAO SUPERIOR A 50 MIL HABITANTES OU MUNICIPIOS INTEGRANTES DE REGIOES METROPOLITANAS OU DE REGI");
        
        EmendaDeRelator emendaRT3 = new EmendaDeRelator(
            "202081000270", "RELATOR GERAL", 1587635.00, 2020, "Relator",
            docsRT3, conveniosRT3, acordosRT3,
            "RELATOR GERAL", "RELATOR GERAL"
        );
        emendas.add(emendaRT3);
        
		//
		
        System.out.println("Total de emendas criadas: " + emendas.size());
        
        for (Emenda emenda : emendas) {
            System.out.println(emenda + "\n");
        }
        
        System.out.println("\nCalculando valores por fase:");
        for (Emenda emenda : emendas) {
            double totalEmpenho = 0, totalLiquidacao = 0, totalPagamento = 0;
            
            for (Documento doc : emenda.getDocumentos()) {
                switch (doc.getFase().toLowerCase()) {
                    case "empenho":
                        totalEmpenho += doc.getValor();
                        break;
                    case "liquidação":
                        totalLiquidacao += doc.getValor();
                        break;
                    case "pagamento":
                        totalPagamento += doc.getValor();
                        break;
                }
            }
            
            System.out.printf("Emenda ID %s - Empenho: R$ %.2f, Liquidação: R$ %.2f, Pagamento: R$ %.2f%n", 
                emenda.getId(), totalEmpenho, totalLiquidacao, totalPagamento);
        }
    }
}