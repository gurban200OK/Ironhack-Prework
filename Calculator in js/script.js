const display=document.getElementById("display");

function appendToDisplay(input){
display.value+=input;
}
function clearDisplay(){
display.value="";
}
function calculate(){
    try{
        display.value=eval(display.value);
        let result=eval(display.value);
                if(result=="Infinity"){
            display.value="Can not divide by 0";
        } else{
            display.value=result
        }
    }
    catch(error){
        display.value="Error";
    }
}