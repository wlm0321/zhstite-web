
function setInfo(response){   
	document.all.aac003.value=response.aac003;
	document.all.aac002.value=response.aae135;
	document.all.aac001.value=response.eac001;
	document.all.eac001.value=response.aac001;
	odin.setSelectValue("aac004",response.aac004);
	//odin.setSelectValue("aae140",response.aae140);
	seleInfo(response.aae135,bestinfoSucc,null);
} 
function bestinfoSucc(response){
	if(response.data.tip!=null&&response.data.tip!=""&&response.data.tip!="undefined"){
		alert(response.data.tip);
		odin.reset();
		}
	if(response.data.aac010!=null&&response.data.aac010!=""&&response.data.aac010!="undefined")
	document.all.aac010.value=response.data.aac010;
	document.all.aae270.value=response.data.aae270;
}
function changeaae036(){
	var aae=document.all.aae036f.value;
	document.all.aae036.value=aae.replace(/-/g,"");
}
function save(){
odin.submit(ProvisionalNoticeForm,saveSucc,null);
}
function saveSucc(response){
	alert(response.data);
}
function clear(){
odin.reset();
}
function query(){
} 
function compute(){
}

