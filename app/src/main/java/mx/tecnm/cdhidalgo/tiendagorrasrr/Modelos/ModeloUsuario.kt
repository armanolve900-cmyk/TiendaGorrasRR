package mx.tecnm.cdhidalgo.tiendagorrasrr.Modelos

class ModeloUsuario {  var uid : String = ""
    var tipoUsuario : String = ""
    var email : String = ""
    var nombres : String = ""
    var dni : String = ""
    var proveedor : String = ""
    var telefono : String = ""


    constructor()

    constructor(
        uid: String,
        tipoUsuario: String,
        email: String,
        nombres: String,
        dni: String,
        proveedor: String,
        telefono: String,

    ) {
        this.uid = uid
        this.tipoUsuario = tipoUsuario
        this.email = email
        this.nombres = nombres
        this.dni = dni
        this.proveedor = proveedor
        this.telefono = telefono

    }

}