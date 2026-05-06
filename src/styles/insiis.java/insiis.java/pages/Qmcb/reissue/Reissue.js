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
	var eaj=document.all.eaj001.value;
	if(eaj=='6031'){
		odin.setComboReadOnly("kind",false);
		odin.reSetSelectData('kind',[
		{key:'yl',value:'企事业养老'},
		{key:'jb',value:'居民养老'},
		{key:'gs',value:'工伤'},
		{key:'yb',value:'医保'},
		{key:'sy',value:'失业'}
		]);}
	else if(eaj=='6131'){
	odin.setComboReadOnly("kind",false);
	odin.reSetSelectData('kind',[
		{key:'01',value:'养老'},
		{key:'02',value:'机关'},
		{key:'04',value:'工伤'},
		{key:'05',value:'生育'},
		{key:'07',value:'医疗'},
		{key:'08',value:'大病'},
		{key:'09',value:'公务员补助'},
		{key:'99',value:'没选险种 '},
		{key:'06',value:'失业'}
		]);
	}
	else{
		odin.setSelectValue("kind",'无');
		odin.reSetSelectData('kind',[
		{key:'0',value:'无'}
		]);
	}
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
/*
var eaj=document.all.eaj001a.value;
alert(eaj)
if(eaj=='6031'){
odin.setComboReadOnly("kind",false);
odin.reSetSelectData('kind',[
{key:'yl',value:'企事业养老'},
{key:'jb',value:'居民养老'},
{key:'gs',value:'工伤'},
{key:'yb',value:'医保'},
{key:'sy',value:'失业'}
]);}
else {
odin.setSelectValue("kind",'无');
odin.reSetSelectData('kind',[
{key:'0',value:'无'}
]);
}*/
}
function tj(){
	var aac001=document.all.aac001.value;
	if(aac001==null||aac001==''){
		alert("没选中人员");
		return;
		}
	var eaj001=document.all.eaj001.value;
	var kind=document.all.kind.value;
	reissue(eaj001,aac001,kind,reissueSucc,null);
}
function tj2(){

	var aab001=document.all.aab001.value;
	if(aab001==null||aab001==''){
		alert("没选中单位");
		return;
	}
	var aaz001=document.all.aaz001a.value;
	var eaj001=document.all.eaj001a.value;
	var kind=document.all.kinda.value;
	
	reissue(eaj001,aaz001,kind,reissueSucc,null);
}
function reissueSucc(response){
	if(response.data.ret=='0')
		alert("交易成功");
	else if(response.data.ret=='-1')
		alert("交易失败"+response.data.msg);
	else alert(response.data.msg);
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

