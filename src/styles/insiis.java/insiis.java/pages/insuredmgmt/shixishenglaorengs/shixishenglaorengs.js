function clear(){}  
function save(){
	if(document.all.flag.value!="1"){
	 return;
	}
	var gridItemStore = Ext.getCmp('list2').store;
	var saveData=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}}
	if(j==1){
		var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		document.all.list2data.value=store;
		odin.submit(ShixiShengLaoRenForm,saveSucc,null);
	}else{
		alert("请选择一个工伤险种");
	}			
}
function saveSucc(){
alert("保存成功");
odin.reset();
}
function checkPersonInfo(response){
	document.all.aac001.value=response.aac001;
	document.all.aae135.value=response.aae135;
	document.all.eac001.value=response.eac001;
	document.all.aac006.value=response.eac006;
	document.all.flag.value="0";
	if(document.all.aaz001.value)
	getBaseInfo(document.all.aac001.value,document.all.aaz001.value,getBaseInfoSucc,null);
	else getBaseInfo(document.all.aac001.value,0,getBaseInfoSucc,null);
}
function getBaseInfoSucc(response){
	document.all.aic020.value=response.data.aic020;
	document.all.aae035.value=response.data.aae035;
}
function getUnitsInsureInfo(response){
	document.all.flag.value="0";
	getab02Info(response.data.aaz001,getab02InfoSucc,null);
	
	if(document.all.aac001.value)
	getBaseInfo(document.all.aac001.value,document.all.aaz001.value,getBaseInfoSucc,null);
	else getBaseInfo(0,document.all.aaz001.value,getBaseInfoSucc,null);
	
}
function getab02InfoSucc(response){
	var addStore = Ext.getCmp('list2').store;
	if (response.data != null && response.data !='') {
		var addData = Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) {
				addData[i] = new Ext.data.Record({});
				addData[i].data.aae140 = response.data[i].aae140;
				addData[i].data.aaa027 = response.data[i].aaa027;
				addData[i].data.aab033 = response.data[i].aab033;
				addData[i].data.aaz289 = response.data[i].aaz289;
				addData[i].data.ezd001 = response.data[i].ezd001;
				addData[i].data.eac086 = response.data[i].eac086;
				}
		addStore.removeAll();
		addStore.add(addData);
	}
}
function savebefor(){
	var aac001=document.all.aac001.value;
	var aaz001=document.all.aaz001.value;
	var eac066=document.all.eac066.value;
	check(aac001,aaz001,eac066,cansave,nocansave);
}
function cansave(response){
	document.all.flag.value="1";	
		save();
}
function nocansave(response){
	document.all.flag.value="0";
	alert(response.mainMessage);
	
}

function eac066change(){
	var aac001=document.all.aac001.value;
	var aaz001=document.all.aaz001.value;
	var eac066=document.all.eac066.value;
	check(aac001,aaz001,eac066,checkSucc,checkFail);
}
function checkSucc(response){
//	document.all.flag.value="1";	
//		save();
}
function checkFail(response){
	document.all.flag.value="0";
	alert(response.mainMessage);
	
}
function orgSearch(){}
function allcheckBoxClick(){}
function checkBoxClick(){}

