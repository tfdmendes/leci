var x = document.getElementById( "op1" );
var y = document.getElementById ( "op2" );
var resultadoInput = document.getElementById("res");
console.log( parseFloat(x.value) );
console.log( parseFloat(y.value) );

var resultado = parseFloat(x.value) + parseFloat(y.value);

resultadoInput.value = resultado;

console.log(resultado);