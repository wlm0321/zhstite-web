
function clear(){
	odin.reset();
}

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
    query();
}

function query(){
	var sql="select nvl(k.aae016,'0') aae016,aaz328,a.aac001,eac001,aac003,aaz107,aae044,ake008,akc265,akc266,k.aae013," +
			" s.operatorname aae011,to_char(k.aae036,'yyyy-mm-dd') aae036,y.operatorname aae014,to_char(k.aae015,'yyyy-mm-dd') aae015 " +
			" from kc50 k,ac01 a,sysuser s,sysuser y " +
			" where a.aac001(+)=k.aac001 and s.username=k.aae011 and y.username(+)=k.aae014 and k.aae100='1' ";
	var aac001=document.all.aac001.value;
	if(aac001!=''&&aac001!=null){
		sql += " and k.aac001="+aac001;
	}
	var aaz107=document.all.aaz107.value;
	if(aaz107!=''&&aaz107!=null){
		sql += " and k.aaz107="+aaz107;
	}
	var aaa121=document.all.aaa121.value;
	if(aaa121!=''&&aaa121!=null){
		sql +=  " and k.aaa121='"+aaa121+"' ";
	}
	var aae016=document.all.aae016.value;
	if(aae016!=''&&aae016!=null){
		sql += " and nvl(k.aae016,'0')='"+aae016+"'";
	}
	var aae036bg=document.all.aae036bg.value.replace(/\s|\-/g, "");
	if(aae036bg!=''&&aae036bg!=null){
		sql += " and to_char(k.aae036,'yyyymmdd')>="+aae036bg;
	}
	var aae036ed=document.all.aae036ed.value.replace(/\s|\-/g, "");
	if(aae036ed!=''&&aae036ed!=null){
		sql += " and to_char(k.aae036,'yyyymmdd')<="+aae036ed;
	}
	var akc265=document.all.akc265.value;
	if(akc265!=""&&akc265!=null){
		sql += " and k.akc265='"+akc265+"'";
	}
	var params = {};
    	params.querySQL = sql;
    	params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('kc50', params);
}

//审核通过
function auditpass(){
	document.all.flag.value="1";
	document.all.audittype.value="审核通过";
	validate();
}

//审核不通过
function auditnopass(){
	document.all.flag.value="2";
	document.all.audittype.value="审核不通过";
	validate();
}

//验证
//audittype用于日志记录中的详细信息
function validate(){
	var data=Ext.getCmp("kc50").store.data;
	var num=0;
	for(var i=0;i<data.length;i++){
		if(data.itemAt(i).get('check')){
			num += 1;
		}
	}
	if (num>0){
		var audittype=document.all.audittype.value;
		document.all.audittype.value = num+"条记录，"+audittype;
		odin.getCheckGridToJsonData('kc50');
		odin.submit(document.all.collectOrChaseVerifyForm,savesuccess,null);
	}
	else{
		alert("请勾选记录再进行审核操作！");
		return false;
	}
}

function savesuccess(response){
	var flag=document.all.flag.value;
	if(flag=="1"){
		alert("审核通过成功");
	}
	else{
		alert("审核不通过成功");
	}
    reset();
    query();
}

function reset(){
	document.all.aaz107.value = "";
	document.all.aae044.value = "";
	odin.setSelectValue('sakb020',"");
	odin.setSelectValue("aae016","0");
	var date=SysParam.sysdate;
	document.all.aae036bg.value=date.format('Y-m-d');
	document.all.aae036ed.value=date.format('Y-m-d');
	document.all.audittype.value="";
}

function getInfo1(record,index){
	document.all.aae044.value=record.get('value');
	document.all.aaz107.value=record.get('key');
 	odin.setSelectValue("sakb020",record.get('value'));	
}

function openHospitalInfoCommonQuery(){
	var aac001=document.all.aac001.value;
	var aka130=null;
	var aae030=null;
	var aae031=null;
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"&d="+aae031+"&e="+aae030+"&k=1" ,null,"help:no;status:yes;dialogWidth:55;dialogHeight:38");	
	if(rs){
		document.all.aae044.value=rs.aae044;   
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("sakb020",rs.aae044);
	}
}

//var per;
//function costList(costlist,params,record,rowIndex){
//	var row= rowIndex;
//	var aaz328=record.data.aaz328;
//	per=record.data.aac001;
//	var fla='打印';
//	if(aaz328==null){
//		fla="";
//	}
//    return "<a href='javascript:showDetail("+aaz328+")'>"+fla+"</a>";	
//}
//
//function showDetail(aaz328){
//	if(per==null||per==""){
//		odin.billPrint("JX03010040","","aaz328 "+aaz328,true);
//	}
//	else{
//		odin.billPrint("JX03010041","","aaz328 "+aaz328,true);
//	}
//}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doChangeDate(obj);
	}
}

//////////////对时间格式的控制///////////////////
function doChangeDate(obj){
	var date=obj.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	date = Date.parseDate(date,'Ymd');
	obj.value = date.format('Y-m-d');
}


