function getInfo1(){
	var aac001f=document.all.aac001fu.value.substring(9,20);
	document.all.aac001.value=aac001f;
	getInfo();
}

function getInfo(){
	document.all.aac001fu.value="330499101"+document.all.aac001.value;
	getInfo2(document.all.aac001.value,getInfoSucc,null);
	}
	
function getInfoSucc(response){
	document.all.aac003.value=response.data.aac003;
	document.all.aac001.value=response.data.aac001;
	document.all.aae135.value=response.data.aae135;
	document.all.eac001.value=response.data.eac001;
	document.all.aac001fu.value="330499101"+response.data.aac001;
}

function setInfo(response){
	document.all.aac003.value=response.aac003;
	document.all.aac001.value=response.aac001;
	document.all.aac001fu.value="330499101"+response.aac001;
	document.all.aae135.value=response.aae135;
	document.all.eac001.value=response.eac001;
}
function setkind(){
	odin.setSelectValue("aae140",'');
	
}
function setInfo2(response){
    document.all.aab004a.value=response.data.aab004;
	document.all.aab001a.value=response.data.aab001;
	document.all.aaz001a.value=response.data.aaz001;
}
function setkinda(){
	odin.setSelectValue("kinda",'无');
	odin.reSetSelectData('kinda',[
	{key:'0',value:'无'}
	]);

}
function tj(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==''){
		alert("没选中人员");
		return;
		}
	var dsf001=document.all.dsf001.value;
	var aae140=document.all.aae140.value;
	bfsj(aac001,dsf001,aae140,reissueSucc,null);
}

function reissueSucc(response){
	if(response.data.ret=='0'){
		alert("交易成功");
	}else if(response.data.ret=='-1'){
		alert("交易失败"+response.data.msg);
	}else {
		alert(response.data.msg);
	}
	odin.reset();
}
function save(){
}
function clear(){}
function compute(){
}
function query(){
}
function beforeTabChange(){
}

