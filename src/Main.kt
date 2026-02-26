class  Lampara{
    var encendida : Boolean = false

    fun encender(){
        encendida = true
    }

    fun apagar(){
        encendida = false
    }

    fun estado() : String {
        if (encendida){
            return  "Encendida"
        }else{
            return  "Apagada"
        }
    }
}

class Semaforo{
    var color : String = ""

    fun cambiarRojo(){
        color = "rojo"
    }
    fun cambiarAmarillo(){
        color = "amarillo"
    }
    fun cambiarVerde(){
        color = "verde"
    }
    fun mostrarColor() : String{
        return color
    }
}

class Reproductor{
    var cancion : String = ""
    var reproduciendo : Boolean = false

    fun reproducir(cancion : String){
        this.cancion = cancion
        reproduciendo = true
    }

    fun pausar(){
        if (reproduciendo){
            reproduciendo = false
        }
    }

    fun esatdo() : String{
        if (reproduciendo){
            return "Reproduciendo $cancion"
        }else{
            return "Pausado"
        }
    }
}

class Termometro{
    var temperatura : Double = 0.0

    fun subir(grados : Double){
        temperatura += grados
    }
    fun bajar(grados : Double){
        temperatura -= grados
    }
    fun mostrarTemperatura() : Double{
        return temperatura
    }

}

class Puerta{
    var abierta : Boolean = false
    fun abrir(){
        if(!abierta){
            abierta = true
        }
    }
    fun cerrar(){
        if(abierta){
            abierta = false
        }
    }
    fun estado() : String{
        if (abierta){
            return "Abierta"
        }else
            return "Cerrada"
    }
}

fun main() {
    val puerta = Puerta()
    puerta.abrir()
    println(puerta.estado())
}