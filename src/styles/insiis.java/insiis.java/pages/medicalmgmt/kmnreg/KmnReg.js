
function checkRetrieAdminAudit(response){
	odin.ext.getCmp('kc44').store.removeAll();
	document.all.aac001.value = response.aac001;
	document.all.eac001.value = response.eac001;
    document.all.aac003.value = response.aac003;
    onQuery();
}
function qingKong(){
	odin.reset();
}
function openToStop(grid,rowIndex,event){
	var ds=grid.store.data;
	var row= rowIndex;
	document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
	document.all.aac003.value=ds.itemAt(rowIndex).get("aac003");
	document.all.eac001.value=ds.itemAt(rowIndex).get("eac001");
	document.all.aaz237.value=ds.itemAt(rowIndex).get("aaz237");
	document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
	var aae030=ds.itemAt(rowIndex).get("aae030");
	document.all.aae030.value=aae030.substr(0,4)+"-"+aae030.substr(4,2)+"-"+aae030.substr(6,2);
	var aae031=ds.itemAt(rowIndex).get("aae031");
	document.all.aae031.value=aae031.substr(0,4)+"-"+aae031.substr(4,2)+"-"+aae031.substr(6,2);
	document.all.eke007.value=ds.itemAt(rowIndex).get("eke007");
	document.all.eke008.value=ds.itemAt(rowIndex).get("eke008");
}

function doTime(obj){
	var thisTime = c
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);  
	if(obj.value==""){
		return false;
	}
	var aae031=obj.value.replace(/-/g,"");
	if(aae031<document.all.aae030.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function onQuery(){
    var aac001 = document.all.aac001.value;
    if (aac001==null || aac001==""){
    	alert("请选择人员");
    	return false;
    }
    var sql="";
    if(MDParam.param1=='1'){
    	document.all.mode.value = '1';
    }
    if(document.all.mode.value=='1'){
  	sql = "select aaz237,a.aac001,eac001,aac003,aae135,aae030,aae031,eke007,eke008,b.aae013" +
			" from kc44 b,ac01 a where b.aac001=a.aac001 and aae100='1' and aae016='1'";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and b.aac001 ="+aac001;
 	}}
 	if(document.all.mode.value=='2'){
  	sql = "select decode(b.aae100,'0','新增','3','修改','4','删除')aaz237,a.aac001,eac001,aac003,aae135,aae030,aae031,eke007,eke008,b.aae013" +
			" from kc44 b,ac01 a where b.aac001=a.aac001 and b.aae100 in('0','3','4') and b.aae016='0'";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and b.aac001 ="+aac001;
 	}}
 	var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc44', params);
}
function selekc44f(){
	var aac001 = document.all.aac001.value;
	var sql = "select decode(b.aae100,'0','新增','3','修改','4','删除')zhuangtai,aaz237 aaz237f,a.aac001 aac001f,eac001 eac001f,aac003 aac003f,aae135 aae135f,aae030 aae030f,aae031 aae031f,eke007 eke007f,eke008 eke008f,b.aae013 aae013f" +
			" from kc44 b,ac01 a where b.aac001=a.aac001 and aae100='0' ";
	var flag =document.all.aae016ff.value;
	if(flag!=null||flag!=''){
   sql=sql+" and aae016='" +flag+"'";
   }	 
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and b.aac001 ="+aac001;
 	}
	 var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc44f', params);
}
function setaaz237ff(){
	var gridItemStore=Ext.getCmp("kc44f").store;
	var str="";
	var str2="";
	for(var i=0;i<gridItemStore.data.length;i++){
	if(gridItemStore.data.itemAt(i).get('check')==true){
		if(str=="")
		 str=gridItemStore.data.itemAt(i).get('aaz237f');
		 else str=str+","+gridItemStore.data.itemAt(i).get('aaz237f');
		 str2=str2+"姓名："+gridItemStore.data.itemAt(i).get('aac003f')+"社保编号："+gridItemStore.data.itemAt(i).get('eac001f')+"支付总额限定额度："+gridItemStore.data.itemAt(i).get('eke008f');
		 }
	}
	document.all.aaz237ff.value=str;
	document.all.rizhi.value=str2;
}
function setkc44(){
	sql = "select aaz237,a.aac001,eac001,aac003,aae135,aae030,aae031,eke007,eke008,b.aae013,decode(aae100,'0','审核不通过','1','审核通过') aae100f" +
			" from kc44 b,ac01 a where b.aac001=a.aac001 and aae016='1'";
	setaaz237ff();
	sql=sql+" and aaz237 in("+document.all.aaz237ff.value+")";
	 var params = {};
 		params.querySQL = sql;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc44', params);
}
//修改
function doChange(){
	if(document.all.mode.value=="2")
	document.all.flag.value='3';
	document.all.flag.value='1';
	document.all.flagname.value='修改';
	if(confirm("是否确认修改？")){
		odin.submit(document.all.kmnRegForm,doSaveSuccess,null);
	}
}
//新增
function doSave(){
	document.all.flag.value='1';
    if(document.all.mode.value=="2")
	document.all.flag.value='0';
	document.all.flagname.value='新增';
	document.all.aaz237.value=0;
	odin.submit(document.all.kmnRegForm,doSaveSuccess,null);
}
//删除
function doDelete(){

	document.all.flag.value='2';
	if(document.all.mode.value=="2")
 	document.all.flag.value='4';
	document.all.flagname.value='删除';
	odin.submit(document.all.kmnRegForm,doSaveSuccess,null);
}
function doSaveSuccess(){
	alert("保存成功！");
	if(document.all.mode.value=='3'){
		setkc44();
		selekc44f();
	}else{
	onQuery();
	document.all.aae030.value='';
	document.all.aae031.value='';
	document.all.aaz237.value=0;}
	
}
function tongguo(){
setaaz237ff();
	document.all.aae100.value='1';
	doSave();
}
function butongguo(){
setaaz237ff();
	document.all.aae100.value='0';
	doSave();
}

function printInfo(){
	var aae013=document.all.aae013.value;
	var aaz237=document.all.aaz237.value;
	if(aaz237==""||aaz237==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010101","","aaz237 "+aaz237,true);
}

	

