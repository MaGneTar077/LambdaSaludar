variable "lambda_name" {
    description = "Nombre de la funcion Lambda"
    type        = string
    default     = "LambdaSaludar"
}

variable "file_name" {
  type = string
  default = "LambdaSaludar-1.0-SNAPSHOT.jar"
  description = "Nombre del archivo JAR que contiene el código de la función Lambda"
}