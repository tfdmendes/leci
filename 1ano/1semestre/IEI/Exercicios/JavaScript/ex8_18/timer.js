var timer = null;

function decreaseImage(element){
    if(timer == null) timer = setInterval("decreaseImage("+element.id+")",10); 
    
    var height = parseInt(element.style.height) - 10;
    element.style.height = height+"px";
    if(height <= 0){ 
        window.clearInterval(timer); 
        timer = null;
    } 
}

function resetImage(element){
    element.style.display = "block";
    element.style.height = "450px";
    element.style.width = "550px";
}