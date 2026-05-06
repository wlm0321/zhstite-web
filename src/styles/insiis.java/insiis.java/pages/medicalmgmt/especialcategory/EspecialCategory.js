function getInfo1(){
	odin.ext.getCmp('grid5').store.removeAll();
	var eDTO={};
	getInfo(eDTO,reserveQuerySuccess,null);  
	}
function reserveQuerySuccess(response){
	var gridStore=Ext.getCmp("grid5").store;
	var gridData=new Array(response.data.ka09List.length);
    for(var i=0;i<response.data.ka09List.length;i++){
		gridData[i] = new Ext.data.Record({});
		gridData[i].data.ekz037 = response.data.ka09List[i].ekz037;
		gridData[i].data.ekz038 = response.data.ka09List[i].ekz038;
		gridData[i].data.ekz039 = response.data.ka09List[i].ekz039;
		gridData[i].data.aka020 = response.data.ka09List[i].aka020;
		gridData[i].data.aka021 = response.data.ka09List[i].aka021;
		gridData[i].data.aae100 = response.data.ka09List[i].aae100;
		gridData[i].data.aae013 = response.data.ka09List[i].aae013;
		}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function checkItem(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.ekz037.value=ds.itemAt(rowIndex).get("ekz037");
	document.all.ekz038.value=ds.itemAt(rowIndex).get("ekz038");
	odin.setSelectValue("ekz039",ds.itemAt(rowIndex).get("ekz039"));
	document.all.aka020.value=ds.itemAt(rowIndex).get("aka020");
	document.all.aka021.value=ds.itemAt(rowIndex).get("aka021");
	odin.setSelectValue("aae100",ds.itemAt(rowIndex).get("aae100"));
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
}
function save(){
	if(document.all.aka020.value==""){
		alert("拼音码不能为空");
		return false;
	}
	if(document.all.aka021.value==""){
		alert("五笔码不能为空");
		return false;
	}
	if(document.all.aae100.value==""){
		alert("有效标志不能为空");
		return false;
	}
    odin.submit(document.all.ecForm,doSuccess,null);
	}
function add(){
	document.all.flag.value="1";
	document.all.ekz037.value="";
	document.all.ekz038.value="";
	odin.setSelectValue("ekz039","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	odin.setSelectValue("aae100","");
	document.all.aae013.value=""; 
	}
function doSuccess(){
	alert("保存成功!");
	document.all.ekz037.value="";
	document.all.ekz038.value="";
	odin.setSelectValue("ekz039","");
	document.all.aka020.value="";
	document.all.aka021.value="";
	odin.setSelectValue("aae100","");
	document.all.aae013.value=""; 
	getInfo1();
	}
function query(){}
function clear(){}
function getIme1(){
   	var ekz021;
   	ekz021=document.all.ekz038.value;
   	if(ekz021!=""){ 
		getIme(ekz021,getImeSuccess,null,false,false);
	}
}
function getImeSuccess(response){
    document.all.aka020.value=response.data.aka020;
    document.all.aka021.value=response.data.aka021;		
}

