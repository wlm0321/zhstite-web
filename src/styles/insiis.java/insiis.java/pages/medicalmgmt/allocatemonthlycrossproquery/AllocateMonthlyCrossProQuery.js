var  clflag="0";//处理标志
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}

function onQuery(){
	
	var aaz107 = document.all.aaz107.value;
	
	var querySQL="select a.aka077,c.aac003,c.aae135,c.eac001,b.aae044,a.ake010,to_char(eke130,'yyyymmdd') aae030," +
			" to_char(eke131,'yyyymmdd') aae031,a.akc264,a.elc007,a.ekb065,a.ekb066,a.akb067,a.aaz216,a.aae283 " +
			" from Kc25 a,kc29 b,ac01 c,kb01 d " +
			" where a.aaz217=b.aaz217 and a.aac001=c.aac001 and a.aaz107=d.aaz107 and a.aka030='2' and d.akb022='4' and d.aaz107<>31010020014 " +
			" and a.aae140 in ('20','25','28') and a.eae020 in ('20','24','29','27','25','28') " +
			" and ((a.ekz025 is null or a.ekz025 = '0') or " +
			" (a.ekz025 = '1' and a.eke111 is not null and a.aaz272 Is Null " +
			" and not exists(select 1 from kf20 where aaz272=a.aaz272 and eaz002<>'2' and aae016<>'2'))) ";
	DCML="select sbp_public.f_Get_Codeview('AKA077',a.aka077) 退费标志,c.aac003 姓名,c.aae135 身份证号,c.eac001 社保编号,b.aae044 医院名称," +
			" to_char(eke130,'yyyymmdd') 入院时间,to_char(eke131,'yyyymmdd') 出院时间," +
			" a.akc264 总费用,a.elc007 合计报销金额,a.ekb066 自费现金,a.ekb065 自负现金,a.akb067 现金支付," +
			" a.aaz216 结算流水号,a.aae283 结算次序号 " +
			" from Kc25 a,kc29 b,ac01 c,kb01 d " +
			" where a.aaz217=b.aaz217 and a.aac001=c.aac001 and a.aaz107=d.aaz107 and a.aka030='2' and d.akb022='4' and d.aaz107<>31010020014 " +
			" and a.aae140 in ('20','25','28') and a.eae020 in ('20','24','29','27','25','28') " +
			" and ((a.ekz025 is null or a.ekz025 = '0') or " +
			" (a.ekz025 = '1' and a.eke111 is not null and a.aaz272 Is Null " +
			" and not exists(select 1 from kf20 where aaz272=a.aaz272 and eaz002<>'2' and aae016<>'2'))) ";
	var querytj='';
	if(aaz107 !="" && aaz107 !=null){
		querytj += " and a.aaz107="+aaz107;
    }
	var aac001=document.all.aac001.value;
	if(aac001){
		querytj += " and a.aac001 = '"+aac001+"'";
	}
	var ake010bg=document.all.ake010bg.value.toString().replace(/(-)/g,"");
	if(ake010bg>0){
		querytj += " and a.ake010 >= " + ake010bg;	
	}else{
		alert("数据量太大,请输入结算开始日期！");
		return null;
	}
	var ake010ed=document.all.ake010ed.value.toString().replace(/(-)/g,"");
	if(ake010ed>0){
		querytj += " and a.ake010 <= " + ake010ed;
	}else{
		alert("数据量太大,请输入结算结束日期！");
		return null;
	}
	var sql = querytj;
	
	var eac001=document.all.eac001.value;
	if(eac001>0){
		sql += " and c.eac001='"+eac001+"'";
	}
	sql += " order by a.ake010 desc";
	
	querySQL += sql;
	DCML += sql;
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

}

////////////////时间格式调整///////////////
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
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
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

 

