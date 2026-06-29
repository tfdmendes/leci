function soma(){
    var x = document.getElementById("op1");
    var y = document.getElementById("op2");
    var z = document.getElementById("res");

    var soma = parseFloat(x.value) + parseFloat(y.value);
    z.value = soma;
    console.log( parseFloat(z.value))
}

function subtract() {
    var x = document.getElementById("op1");
    var y = document.getElementById("op2");
    var z = document.getElementById("res");

    var subtract = parseFloat(x.value) - parseFloat(y.value);
    z.value = subtract;
    console.log( parseFloat(z.value))

}

function mult() {
    var x = document.getElementById("op1");
    var y = document.getElementById("op2");
    var z = document.getElementById("res");

    var mult = parseFloat(x.value) * parseFloat(y.value);
    z.value = mult;
    console.log( parseFloat(z.value))

}

function div() {
    var x = document.getElementById("op1");
    var y = document.getElementById("op2");
    var z = document.getElementById("res");

    var div = parseFloat(x.value) / parseFloat(y.value);
    z.value = div;
    console.log( parseFloat(z.value))

}

function calculate() {
    var e = document.getElementById("operation");
    op = e.options[e.selectedIndex].value;
    var opt = document.getElementById( "op-view" );
    opt.innerHTML = op; // atualiza a operação na página


    console.log(op);
    switch(op) {
        case "+":
            soma();
            break;
        case "-":
            subtract();
            break;
        case "*":
            mult();
            break;
        case "/":
            div();
            break;
    }
}   

function move(){
    var e = document.getElementById( "btn" );
      e.style.position = "absolute";
      e.style.top = (Math.random() * window.innerHeight)+"px";
      e.style.left = (Math.random() * window.innerWidth)+"px";
    }