import { SenraisePrinter } from '@posterita/capacitor-senraise-printer';

window.testEcho = () => {
    const inputValue = document.getElementById("echoInput").value;
    SenraisePrinter.echo({ value: inputValue })
}
