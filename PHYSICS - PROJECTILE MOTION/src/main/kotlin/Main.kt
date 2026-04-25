import kotlin.math.*
// OLÁ PROF, CRISTINA. ESTA VERSÃO DO CENÁRIO 9 TEM MAIS COMENTÁRIO PARA FACILITAR A INTERPRETAÇÃO DO PROGRAMA E JÁ DESENHA O ALVO, COMO SUGERIU

//RELEMBRO QUE PARA O PROGRAMA CORRER DEVIDAMENTE, DEVERÁ UTILIZAR O JDK 23.

// A PROF. PODE ALTERAR A POSIÇÃO DO ALVO QUE O PROGRAMA IRÁ CORRER DE ACORDO COM A ALTERAÇÃO, CÁLCULOS INCLUSIVE
var Xalvo = 32.0
var Yalvo = 40.0

//Função que determina Vo Necessária para atingir o alvo e retorna NULL em casos de indeterminação (divisão por zero)
fun determinaVo(Xo: Double,Yo: Double,angulo:Double,g:Double=10.0,alvoX:Double=Xalvo,alvoY:Double=Yalvo):Double?{
    val teta = angulo
    val cosT = cos(teta)
    val tanT = tan(teta)
    val dx = alvoX-Xo
    if (abs(cosT)<1e-9){
        return null
    }
    if (abs(dx)<1e-9){
        return null
    }
    val interior = Yo+dx*tanT-alvoY
    if (interior<=0.0){
        return null
    }
    val denominador = 2*cosT*cosT*interior
    val numerador = g*dx*dx
    val raizDeVo = numerador/denominador
    if (raizDeVo<=0.0){
        return null
    }
    //calcula Vo
    return sqrt(raizDeVo)
}



fun main() {

    //A PROF. PODE ALTERAR AQUI O TAMANHO DO GRÁFICO, PODE SER NECESSÁRIO DEVIDO AO TAMANHO DO MONITOR DOS LAPTOPS
    var larguraGrafico = 200
    var alturaGrafico = 25
    val grafico = Chart(larguraGrafico, alturaGrafico)



    var escolhaDeMenu: Int? = 0
do {
    do {
        println("Este programa simula o Movimento Bidimensional\n")
        println("""
            Temos um cenário onde um canhão é utilizado para criar uma avalanche,se acertar num alvo que está posicionado a:
            ${Xalvo} m do canhão horizontalmente e;
            ${Yalvo} m do canhão verticalmente.
            
            Pressione:
            1- Simular condições standard do cenário;
            2- Simular outras condições para o cenário;
            3- Sair.
        """.trimIndent()
        )
        escolhaDeMenu = readLine()?.toIntOrNull()?:-1
        if (escolhaDeMenu ==3) {
            return
        }else if(escolhaDeMenu !in 1..2){println("Escolha inválida!\n")}
    } while (escolhaDeMenu !in 1..3)


    when {
        escolhaDeMenu == 1 -> {


            do {
                // variáveis do movimento bidimensional
                var t = 0.0
                val g = 10.0
                val Yo = 0.0
                val Xo = 0.0
                var Vo = 0.0
                var angulo = 0.0
                val θMin = atan((Yalvo-Yo)/(Xalvo-Xo))*(180/PI)
                val FθMin = "%.3f".format(θMin)
                //variavel posiçao alvo no gráfico
                var YalvoPonto = Yalvo
                var XalvoPonto = Xalvo

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                do {
                    println("""
                    Para as condições de teste, temos que o canhão se encontra na posição:
                    Xo = 0 m
                    Yo = 0 m
                    
                    O alvo encontra-se na posição:
                    X = ${Xalvo} m
                    Y = ${Yalvo} m
                    
                    Então, para acertar no alvo temos um θ mínimo de Arctan($Xalvo/$Yalvo) = ${FθMin}°. Como Vo Não é infinita
                    vamos assumir um θ mínimo de ${θMin.toInt()+1}°.
                    
                    Pressione enter para continuar
                    """.trimIndent())
                    var avancar = readLine()

                } while (avancar!="")

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                var leAngulo = 0.0
                do {
                    println("Introduza o ânglulo do canhão:   (0°<θ<90°)")
                    leAngulo = readLine()?.toDoubleOrNull() ?: -1.0
                    angulo = (leAngulo * PI / 180.0)
                    if (leAngulo !in 0.0..90.0) {
                        println("Ângulo inválido!\n"); println()
                    }
                } while (leAngulo !in 0.0..90.0)

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                do {
                    println("Introduza a velocidade inicial da bala:   (Vo>0 em m/s)")
                    Vo = readLine()?.toDoubleOrNull() ?: -1.0
                    if (Vo < 0.0) {
                        println("Velocidade inválida!\n"); println()
                    }
                } while (Vo < 0.0)



                //Vx constante
                val Vx = cos(angulo) * Vo
                //Voy Inicial
                val Voy = sin(angulo) * Vo
                // x = xo+Vx*t
                var x = 0.0
                // y = yo+Voy*t-(g*t^2)/2
                var y = 0.0

                var acertaAlvo = "NÃO ACERTOU NO ALVO"

                //determina pontos da trajetória no gráfico de acordo com as equaçoes Físicas
                do {
                    //equaçoes Físicas
                    x = Xo + (Vx * t)
                    y = Yo + Voy * t - ((g * (t.pow(2))) / 2.0)

                    //Função que determina Vo e se acerta ou não no alvo tendo em conta a posição ângulo e Vo(introduzia pelo user)
                    if (determinaVo(Xo,Yo,angulo)!=null) {
                        var comparador = determinaVo(Xo,Yo,angulo)
                        if (Vo in comparador!!-0.5..comparador!! + 0.5) {
                            acertaAlvo = "ACERTOU NO ALVO"
                        }
                    }
                    grafico.ponto(x, y)
                    t += 0.01
                } while (y >= 0)

                //determina pontos do alvo no gráfico
                do {
                    grafico.ponto(XalvoPonto, YalvoPonto)
                    YalvoPonto--
                }while (YalvoPonto>0)

                do {
                    grafico.ponto(XalvoPonto, YalvoPonto)
                    YalvoPonto++
                }while (YalvoPonto<100)

                // desenha o gráfico
                grafico.draw()

                println("""
                                            ======================================== $acertaAlvo ========================================
                """)

                //cálculos para determinar Vo para acertar no alvo
                var determinaVo = determinaVo(Xo,Yo,angulo)
                val FdeterminaVo = "%.3f".format(determinaVo)
                if (determinaVo==null){
                    println("""
                                                                Não é possível acertar no alvo desta posição,com este ângulo.
                    """)
                }else{
                    println("""
                                        Da posição:
                                        Yo= ${Yo} m
                                        Xo= ${Xo} m        A velocidade Vo necessária para atingir o alvo é $FdeterminaVo m/s
                                        θ= ${leAngulo}°
                    """+"\n".trimIndent())
                }

                var opcao: String?
                do {
                    println("Pretende outro gráfico? (S/N)")
                    opcao = readLine()
                    if (opcao != "s" && opcao != "S" && opcao != "n" && opcao != "N" ){
                        println("Opção inválida!")
                    }
                }while(opcao != "s" && opcao != "S" && opcao != "n" && opcao != "N")

            } while (opcao == "s" || opcao == "S")
        }
        escolhaDeMenu == 2 -> {

            do {
                // variáveis do movimento bidimensional
                var t = 0.0
                val g = 10.0
                var Yo = 0.0
                var Xo = 0.0
                var Vo = 0.0
                var angulo = 0.0
                //variavel posiçao alvo no gráfico
                var YalvoPonto = Yalvo
                var XalvoPonto = Xalvo

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                do {
                    println("Introduza a altura do canhão:   (y>0 em m)")
                    Yo = readLine()?.toDoubleOrNull() ?: -1.0
                    if (Yo < 0.0) {
                        println("Altura inválida!\n"); println()
                    }
                } while (Yo < 0.0)

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                do {
                    println("Introduza o avanço do canhão:   (0<x<$Xalvo em m)")
                    val leAvanco = readLine()?.toDoubleOrNull() ?: -1.0
                    Xo = leAvanco
                    if (leAvanco !in 0.0..31.0) {
                        println("Avanço inválido!\n"); println()
                    }
                } while (leAvanco !in 0.0..31.0)

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                var leAngulo = 0.0
                do {
                    println("Introduza o ânglulo do canhão:   (0°<θ<90°)")
                    leAngulo = readLine()?.toDoubleOrNull() ?: -1.0
                    angulo = (leAngulo * PI / 180.0)
                    if (leAngulo !in 0.0..90.0) {
                        println("Ângulo inválido!\n"); println()
                    }
                } while (leAngulo !in 0.0..90.0)

                //Aqui estão os Menus e as Validações de inputs não apropriados ao cenário
                do {
                    println("Introduza a velocidade inicial da bala:   (Vo>0 em m/s)")
                    Vo = readLine()?.toDoubleOrNull() ?: -1.0
                    if (Vo < 0.0) {
                        println("Velocidade inválida!\n"); println()
                    }
                } while (Vo < 0.0)



                //Vx constante
                val Vx = cos(angulo) * Vo
                //Voy Inicial
                val Voy = sin(angulo) * Vo
                // x = xo+Vx*t
                var x = 0.0
                // y = yo+Voy*t-(g*t^2)/2
                var y = 0.0
                var Vy = 0.0
                var tVoo = 0.0
                var alcance = 0.0

                var tempSubida = 0.0
                var Ymax = 0.0
                var acertaAlvo = "NÃO ACERTOU NO ALVO"

                //determina pontos da trajetória no gráfico de acordo com as equaçoes Físicas
                do {
                    if (Vy in 0.0..0.5) {
                        tempSubida = t
                        Ymax = Yo + Voy * t + ((-g * (t.pow(2))) / 2.0)
                    }

                    if (determinaVo(Xo,Yo,angulo)!=null) {
                        var comparador = determinaVo(Xo,Yo,angulo)
                        if (Vo in comparador!!-0.5..comparador!! + 0.5) {
                            acertaAlvo = "ACERTOU NO ALVO"
                        }
                    }
                    if (y in 0.0..1.0){
                        tVoo=t
                        alcance=x
                    }
                    x = Xo + (Vx * t)
                    y = Yo + Voy * t + ((-g * (t.pow(2))) / 2.0)
                    Vy = Voy + (-g * t)
                    grafico.ponto(x, y)
                    t += 0.01
                } while (y >= 0.0)

                //determina pontos do alvo no gráfico
                do {
                    grafico.ponto(XalvoPonto, YalvoPonto)
                    YalvoPonto--
                }while (YalvoPonto>0)

                do {
                    grafico.ponto(XalvoPonto, YalvoPonto)
                    YalvoPonto++
                }while (YalvoPonto<100)

                //Calcula o módulo de V quando toca no solo
                val modVsolo = sqrt(Vy.pow(2)+Vx.pow(2))

                //formatação de variaveis
                val FYo = "%.3f".format(Yo)
                val FXo = "%.3f".format(Xo)
                val FtempSubida = "%.3f".format(tempSubida)
                val FYmax = "%.3f".format(Ymax)
                val Ft = "%.3f".format(t)
                val Fx = "%.3f".format(x)
                val FVy = "%.3f".format(Vy)
                val FVx = "%.3f".format(Vx)
                val FmodVsolo = "%.3f".format(modVsolo)
                val FtVoo = "%.3f".format(tVoo)
                val Falcance = "%.3f".format(alcance)


                // desenha o gráfico
                grafico.draw()
                println("""
                Yo = ${FYo} m                Tempo de Subida = ${FtempSubida} s                      Vy quanto toca no solo = ${FVy} m/s
                Xo = ${FXo} m                Altura máxima = ${FYmax} m                        Vx quando toca no solo = ${FVx} m/s
                θ = ${leAngulo}°                   Tempo de Voo = ${FtVoo} s                         |V| quando toca no solo = ${FmodVsolo} m/s
                Vo = ${Vo} m/s               Alcance = ${Falcance}
                """)
                println()

                println("""
                            ======================================== $acertaAlvo ========================================
                """)

                //cálculos para determinar Vo necessária para acertar no alvo
                var determinaVo = determinaVo(Xo,Yo,angulo)
                val FdeterminaVo = "%.3f".format(determinaVo)
                //cálculos para determinar θ min
                val θMin = atan((Yalvo-Yo)/(Xalvo-Xo))*(180/PI)
                val FθMin = "%.3f".format(θMin)

                if (determinaVo==null){
                    println("""
                                                 Não é possível acertar no alvo desta posição, deste ângulo.
                                                 
                                                                    θ min = $FθMin
                    """)
                }else{
                    println("""
                        Da posição:
                        Yo= ${Yo} m
                        Xo= ${Xo} m        A velocidade Vo necessária para atingir o alvo é $FdeterminaVo m/s
                        θ= ${leAngulo}°
                    """+"\n".trimIndent())
                }

                println("Pretende outro gráfico? (S/N)")
                val opcao = readLine()
            } while (opcao == "s" || opcao == "S")
        }
    }
}while (escolhaDeMenu!=3)


}


