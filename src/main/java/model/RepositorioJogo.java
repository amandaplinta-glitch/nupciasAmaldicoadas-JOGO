package model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Repositorio estatico com todos os dados narrativos do jogo:
 * textos de introducao, 5 cartas com opcoes de cenario, 3 armas e 5 jornais.
 */
public class RepositorioJogo {

    private static final List<String> TEXTOS_INTRO = Arrays.asList(
            "Deixa eu te explicar o que tá acontecendo antes de você dar o primeiro passo nesse chão de pedra.\n\n"
                    + "Eu fui dispensado da polícia. Não por falta de competência, mas porque nunca engoli regra quando via algo podre sendo varrido pra debaixo do tapete. "
                    + "Insisti em mexer onde ninguém queria, quebrei protocolo atrás de protocolo, e no fim me jogaram fora como um problema incômodo. "
                    + "Só que esse caso não é só um arquivo esquecido — é pessoal. Eu tenho um avô que foi dado como louco, trancado numa clínica, "
                    + "carregando o peso de ter sobrevivido a um casamento naquela igreja enquanto a minha avó morria na noite de núpcias. "
                    + "Ouvir o que ele tinha pra dizer mudou tudo.",
            "A corporação virou as costas pro templo, a nova geração nem lembra mais da maldição que assombra quem casa ali, e as mortes continuam sem resposta. "
                    + "Se eu entrasse pela porta da frente como ex-policial farejando crime, não ia tirar nada de ninguém. "
                    + "Então eu abri a igreja por conta própria, do meu jeito, e botei um disfarce: eu tô me passando por cerimonialista pra organizar as cerimônias "
                    + "e puxar os fios de perto. E chamei meu amigo de infância pra vestir a batina e entrar como padre comigo, "
                    + "porque a gente precisava de alguém no altar pra observar tudo de dentro enquanto os casais seguem em frente.",
            "Eu não sei ainda o que realmente puxa o gatilho depois de cada casamento — se é um assassino escondido, uma falha do passado "
                    + "ou algo muito pior que ninguém tem coragem de encarar. O que eu sei é que eu já perdi o distintivo, já arrisquei o pescoço, "
                    + "e agora estou aqui pra descobrir a verdade antes que mais um casal pague o preço."
    );

    private static final List<Arma> ARMAS = Arrays.asList(
            new Arma("Veneno", "/itens/VENENO.png", 18000.0, "Frasco letal para eliminar um alvo humano."),
            new Arma("Faca", "/itens/FACA.png", 22000.0, "Lâmina afiada de combate próximo."),
            new Arma("Cruz", "/itens/CRUZ.png", 28000.0, "Símbolo sagrado antigo capaz de enfrentar forças sobrenaturais.")
    );

    private static final List<CartaCasamento> CARTAS = Arrays.asList(
            new CartaCasamento(
                    1,
                    "Carta 1 — Estilo Simples",
                    "Lontuí, TL, agosto de 2014.\n\n"
                            + "Prezado(a) Cerimonialista,\n\n"
                            + "Escrevo esta carta para formalizar o interesse em contratar seus serviços e detalhar exatamente como imagino a decoração do meu casamento.\n\n"
                            + "No corredor central, quero uma passadeira alongada em tons terrosos, mostarda e cinza, com estampas geométricas clássicas que marquem o caminho até o altar. "
                            + "Nas pontas dos bancos voltadas para o corredor, desejo arranjos florais com lavandas, flores em tons de laranja e amarelo queimado, folhagens e laços em tecido claro, "
                            + "combinados a faixas de tecido fluido em tom creme ligando as fileiras.\n\n"
                            + "Próximo ao altar, gostaria de vasos altos de cerâmica ou barro preenchidos com flores em tons suaves de rosa, branco e verde, trazendo equilíbrio e delicadeza ao espaço. "
                            + "Já na iluminação, quero fios de luz quente contornando o arco principal, acompanhando as laterais e formando guirlandas no alto, "
                            + "junto a um lustre pendente de vitral com velas para criar um clima dourado e acolhedor.\n\n"
                            + "Conto com a sua experiência para traduzir esses detalhes decorativos com fidelidade e bom gosto.\n\n"
                            + "Atenciosamente,\n"
                            + "Um noivo muito animado(a) com o grande dia.",
                    Arrays.asList(
                            new OpcaoDecoracao("Opção A", "/decoracao/SimplesCorreto.jpeg", "CORRETO", 7000.0, 15000.0),
                            new OpcaoDecoracao("Opção B", "/decoracao/SimplesIncorreto.jpeg", "INCORRETO", 3500.0, 5000.0),
                            new OpcaoDecoracao("Opção C", "/decoracao/SimplesParcial.jpeg", "PARCIAL", 6500.0, 10000.0)
                    )
            ),
            new CartaCasamento(
                    2,
                    "Carta 2 — Estilo Clássico",
                    "Lontuí, TL, mês de agosto de 2014.\n\n"
                            + "A Vossa Mercê, mestre das cerimónias e do bom ornamento,\n\n"
                            + "Escrevo esta carta, já vos tendo por contratado para o meu casamento, a fim de vos declarar em breves palavras como quero que se orne o espaço das bodas.\n\n"
                            + "Quero que se estenda pelo meio do chão uma passadeira vermelha, bem chã e comprida, com pétalas alvas espargidas ao longo do caminho. "
                            + "Ao longo da passagem, disponham-se candelabros altos de metal com velas acesas, lanternas de vidro pousadas sobre coroas de flores "
                            + "e ramalhetes de rosas brancas atados com laços de pano alvo nas extremidades dos bancos.\n\n"
                            + "Sobre os assentos e nas alturas, pendam-se panos alvos e leves, presos com ramalhetes brancos, e estendam-se grinaldas verdes entremeadas de flores claras "
                            + "sob o madeiramento, acompanhadas de cordões de luzes douradas que se curvam pelo alto e contornam o arco principal. "
                            + "Junto ao altar, ponham-se vasos cheios de flores brancas a guardar o passo, para que tudo fique composto com singeleza e lustre.\n\n"
                            + "Fico certo de que sabereis dar corpo a este desejo com esmero.\n\n"
                            + "Saudações,\n"
                            + "Vosso(a) cliente.",
                    Arrays.asList(
                            new OpcaoDecoracao("Opção A", "/decoracao/ClassicoParcial.jpeg", "PARCIAL", 9000.0, 10500.0),
                            new OpcaoDecoracao("Opção B", "/decoracao/ClassicoCorreto.jpeg", "CORRETO", 11000.0, 16500.0),
                            new OpcaoDecoracao("Opção C", "/decoracao/ClassicoIncorreto.jpeg", "INCORRETO", 7000.0, 5000.0)
                    )
            ),
            new CartaCasamento(
                    3,
                    "Carta 3 — Estilo Boho",
                    "Lontuí, TL, agosto de 2014.\n\n"
                            + "Hola, cerimonialista,\n\n"
                            + "Escribo esta carta para falar sobre la decoración de mi casamento. Estoy aprendiendo portugués, então perdão si mistura algumas coisas ou não sei dizer certas palabras.\n\n"
                            + "No corredor quero alfombras tejidas com desenhos geométricos e um tapete redondo de fibra natural, com pétalos pelo chão. "
                            + "Pelo caminho pon linternas com velas encendidas, cestos e jarrones de barro con flores secas, plumas suaves que no me acuerdo el nombre en portugués "
                            + "y hojas de palmeira, además de arreglos de flores claras com lazos nos bancos.\n\n"
                            + "Perto do altar quero um arco redondo con flores, follaje y esas plumas secas, mais jarrones altos com muitas flores. "
                            + "No alto pon telas suaves penduradas com banderines triangulares, plantas colgantes em vasinhos e coisas secas penduradas no teto, "
                            + "junto com o lustre de vitral e velas.\n\n"
                            + "Confío em você para fazer esse estilo boho bien bonito.\n\n"
                            + "Un saludo,\n"
                            + "Tu cliente.",
                    Arrays.asList(
                            new OpcaoDecoracao("Opção A", "/decoracao/BohoParcial.jpeg", "PARCIAL", 8500.0, 10500.0),
                            new OpcaoDecoracao("Opção B", "/decoracao/BohoIncorreto.jpeg", "INCORRETO", 7500.0, 5000.0),
                            new OpcaoDecoracao("Opção C", "/decoracao/BohoCorreto.jpeg", "CORRETO", 9500.0, 16000.0)
                    )
            ),
            new CartaCasamento(
                    4,
                    "Carta 4 — Estilo Romântico",
                    "Lontuí, TL, agosto de 2014.\n\n"
                            + "Oi, oi! Tudo bem por aí?\n\n"
                            + "Ai, eu tô tão animada que mal consigo parar de falar, então já fui escrevendo essa cartinha pra te mostrar exatamente o que eu imaginei pra decoração do meu casamento.\n\n"
                            + "Olha só: no meio do caminho, eu queria uma passadeira clarinha, bem fofinha, com um monte de pétalas rosinhas e clarinhas jogadas meio que sem querer nas beiradinhas, sabe? "
                            + "Acho que dá um ar tão doce! Ao longo do corredor, eu amei a ideia de colocar umas lanternas com velinhas acesas no chão, uns arranjinhos redondos de flores "
                            + "e uns buquês lindos de rosas clarinhas com fitas bem delicadas nas pontinhas dos bancos! E ligando os bancos, um ramo verdinho cheio de luzinhas piscando bem suaves, porque luzinha nunca é demais, né?\n\n"
                            + "Nas laterais, bem no alto, eu queria uns panos clarinhos bem leves, tipo cortininhas presas com uns buquezinhos de flores no meio, caindo com aquela suavidade toda! "
                            + "E lá na frente, perto do altar, tem que ter um arco bem bonito, todo cheinho de flores clarinhas e folhagens, além de vasinhos altos com flores lindas dos lados "
                            + "e umas velinhas perto do altar pra deixar tudo ainda mais encantador! Ah, e claro, o lustre de vitral com velas lá em cima continua brilhando e deixando o clima super romântico!\n\n"
                            + "Desculpa se eu falei demais em um pedacinho só de carta, é que eu fico imaginando cada detalhe e já quero ver tudo prontinho! Tenho certeza de que você vai deixar tudo um sonho!\n\n"
                            + "Mil beijos e até logo!",
                    Arrays.asList(
                            new OpcaoDecoracao("Opção A", "/decoracao/RomanticoErrado.jpeg", "INCORRETO", 7500.0, 5000.0),
                            new OpcaoDecoracao("Opção B", "/decoracao/RomanticoParcial.jpeg", "PARCIAL", 8500.0, 10500.0),
                            new OpcaoDecoracao("Opção C", "/decoracao/RomanticoCorreto.jpeg", "CORRETO", 9500.0, 16000.0)
                    )
            ),
            new CartaCasamento(
                    5,
                    "Carta 5 — Estilo Minimalista",
                    "Lontuí, TL, agosto de 2014.\n\n"
                            + "Cerimonialista,\n\n"
                            + "Quero a decoração exatamente assim: passadeira estampada no meio com pétalas espalhadas, flores brancas nos bancos e em suportes, "
                            + "cortinas claras presas com flores e folhagem no lustre de cima. Sem exagero, faça isso direito.\n\n"
                            + "Até logo.",
                    Arrays.asList(
                            new OpcaoDecoracao("Opção A", "/decoracao/MinimalistaErrado.jpeg", "INCORRETO", 7500.0, 5000.0),
                            new OpcaoDecoracao("Opção B", "/decoracao/MinimalistaParcial.jpeg", "PARCIAL", 8500.0, 10500.0),
                            new OpcaoDecoracao("Opção C", "/decoracao/MinimalistaCorreto.jpeg", "CORRETO", 9500.0, 16000.0)
                    )
            )
    );

    private static final List<Jornal> JORNAIS = Arrays.asList(
            new Jornal(
                    1,
                    "A Folha de Lontuí | 18 de outubro de 1948",
                    "MAIS UM CASAL MORRE NA LUA DE MEL APÓS SAIR DA IGREJA DE LONTUÍ",
                    "Mais um casal recém-casado foi encontrado sem vida durante a viagem de lua de mel poucos dias após celebrar a união na antiga igreja de pedra de Lontuí. "
                            + "Segundo registros paroquiais, este já é o quinto caso consecutivo na década de 1940 com o mesmo padrão: os noivos concluem a cerimônia sem incidentes, "
                            + "deixam o templo tranquilamente pelos portões principais e morrem logo após sair da cidade, consolidando o temor de que o altar carrega uma maldição fatal.",
                    true
            ),
            new Jornal(
                    2,
                    "Gazeta do Interior | 03 de maio de 1954",
                    "POLICIAL-CHEFE ENCERRA INQUÉRITO E DISPENSA ÚNICO SOBREVIVENTE DE DEPOR",
                    "Em nota oficial divulgada ontem, a chefia policial de Lontuí determinou o arquivamento definitivo das apurações sobre as mortes ligadas aos casamentos na antiga igreja "
                            + "e proibiu novas diligências locais sem ordem superior. O comunicado também dispensa o único sobrevivente das tragédias de novos depoimentos "
                            + "e afirma que as movimentações noturnas de viaturas perto do templo e da casa do viúvo foram apenas rondas preventivas já encerradas.",
                    false
            ),
            new Jornal(
                    3,
                    "Diário de Lontuí | 29 de novembro de 1959",
                    "MORADORES APONTAM VIÚVO COMO \"PORTADOR DA MALDIÇÃO\" E ACUSAM POLÍCIA DE ACOBERTAMENTO",
                    "Vizinhos do templo e parentes das vítimas passaram a apontar o único noivo que sobreviveu após perder a esposa na noite de núpcias como o elo por trás das mortes iniciadas nos anos 1940. "
                            + "Segundo moradores, ele sempre vigiava os recém-casados na saída da igreja, como se o mal tivesse ficado preso nele como uma premonição mortal. "
                            + "Familiares afirmam ainda que denunciaram o fato à delegacia, mas a policial-chefe mandou esquecer o assunto e escoltou o homem em uma viatura.",
                    false
            ),
            new Jornal(
                    4,
                    "A Voz de Lontuí | 14 de setembro de 1964",
                    "\"DEMÔNIOS DISFARÇADOS\" NO ALTAR? O PADRE QUE JAMAIS SAI DA IGREJA DE LONTUÍ!",
                    "Na coluna Arquivos do Inexplicável, relatos de antigos moradores levantam uma teoria sombria sobre o religioso ligado aos últimos dias do templo fechado: ele nunca saía da igreja. "
                            + "Ninguém jamais o viu cruzar o portão principal ou caminhar pela praça, alimentando a suspeita de que um demônio disfarçado sob a batina, "
                            + "preso ao solo corrompido do santuário, atrai noivos ao altar para selar seu destino na lua de mel.",
                    true
            ),
            new Jornal(
                    5,
                    "Folha do Interior | 22 de novembro de 1969",
                    "ARQUIVO FINAL CONFIRMA AUSÊNCIA DE CRIME HUMANO E REGISTRA ANOMALIA NA VISTORIA DO TEMPLO",
                    "No relatório de encerramento do caso, a corporação certificou a ausência de arma, veneno ou ação criminosa convencional nas mortes de recém-casados, arquivando o processo. "
                            + "A nota oficial dos investigadores menciona apenas, como observação sem conclusão, que o edifício permaneceu sem registros de entrada ou saída durante o cerco, "
                            + "embora um indivíduo ligado ao espaço religioso continuasse sendo avistado lá dentro em horários incomuns, sem qualquer prova de autoria contra ele.",
                    true
            )
    );

    public static List<String> getTextosIntro() {
        return Collections.unmodifiableList(TEXTOS_INTRO);
    }

    public static List<Arma> getArmas() {
        return Collections.unmodifiableList(ARMAS);
    }

    public static List<CartaCasamento> getCartas() {
        return Collections.unmodifiableList(CARTAS);
    }

    public static CartaCasamento getCartaDoDia(int dia) {
        int indice = (dia - 1) % CARTAS.size();
        return CARTAS.get(indice);
    }

    public static List<Jornal> getJornais() {
        return Collections.unmodifiableList(JORNAIS);
    }
}
