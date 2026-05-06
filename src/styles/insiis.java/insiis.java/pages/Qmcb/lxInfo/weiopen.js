function tijiao(){
var aac001=document.all.aac001.value;
var hskwlsh=document.all.hskwlsh.value;
var aac001jzbu=document.all.aac001jzbu.value;
var fkjg=document.all.fkjg.value;
var fksm=document.all.fksm.value;
if(aac001==0&&aac001=='')
aac001=null;
//if(aac001jzbu=='')
//aac001jzbu=null;
if(fksm=='')
fksm=null;
if(hskwlsh==null||hskwlsh==''){
alert("会商勘误流水号有误");
return;
}
hsjo(hskwlsh,aac001,aac001jzbu,fkjg,fksm,hsjoSuss);
}
function hsjoSuss(repsonse){
if(repsonse.data.ret=='0'){
alert("交易成功")
}
if(repsonse.data.ret=='-1'){
alert("交易失败  "+repsonse.data.msg)
}
}
function quxiao(){
window.close();
}
function save(){
}
function clear(){}
function compute(){
}
function query(){
}

