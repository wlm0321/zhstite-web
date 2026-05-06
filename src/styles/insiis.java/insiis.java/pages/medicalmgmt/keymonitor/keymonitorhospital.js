
var fileNameSim = "筛查结果导出";
var sheetNameSim ="筛查结果导出";
var querySQLSim = "";
var DCML="";
var DCMX="";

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
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}
//获取单位信息///////////////
var aaz001=0;
function getOrgInf(response){
	aaz001=response.data.aaz001;
}
var temp="";
function beforequery(){
	var threemonth=document.all.threemonth.value;
	if(hosinterval!=null&&hosinterval!=''&&hosinterval>0){
		var aaz107=document.all.aaz107.value;
		if(aaz107==null||aaz107==""){
			aaz107=0;
		}
		var exctimes=document.all.exctimes.value;
		if(exctimes==null||exctimes==""||exctimes<=0){
			exctimes='1';
		}
		var medtimes=document.all.medtimes.value;
		if(medtimes==null||medtimes==""||medtimes<=0){
			medtimes='1';
		}
		var kmDTO = {};
			kmDTO.type="2";
			kmDTO.aaz001=aaz001;
			kmDTO.aaz107=document.all.aaz107.value;
			kmDTO.eae020=document.all.eae020.value;
			kmDTO.aae030=document.all.aae030.value;
			kmDTO.aae031=document.all.aae031.value;
			kmDTO.aka130=document.all.aka130.value;
			kmDTO.aka078=document.all.aka078.value;
			kmDTO.hosinterval=document.all.hosinterval.value;
			kmDTO.exctimes=exctimes;
			kmDTO.medtimes=medtimes;
		//生成选定时间段内住院间隔异常次数的数据
		createData(kmDTO,successful,null);
	}
	else{
		query();
	}
}
//满足三个月内就诊次数的条件的数据生成成功
function successful(response){
	temp = "select aac001 from Keyperson";
	query();
}
function query(){
	Ext.getCmp("grid2").store.removeAll();
	var t=" kc29 a,kc25 b ";
	var t1=" kc22 e,kc29 a,kc25 b";
	var ekz017=document.all.ekz017.value;
	if(ekz017='1'){
		t=" kci2 a,kci5 b ";
		t1=" kci4 e,kci2 a,kci5 b ";
	}
	var querySQL1="select decode(e.eaz025,'5','黑','6','灰','7','白','8','重') eaz025s,b.eae020,b.aka130,b.elc007,b.akb067,b.akc264,b.aka077,b.aae283,b.ake010,a.aaz218,b.aaz216,b.aaz217," +
			" c.eac001,c.aac003,c.aac004,(select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) nianling ," +
			" b.akc021,a.akb020,a.akc190,a.ake023,a.ekz024,a.ekc005, to_char(a.eke130,'YYYY-MM-DD') eke130, to_char(a.eke131,'YYYY-MM-DD') eke131," +
			" a.ake020,aae044 ,d.aab004 ,b.ake029,(b.elc007-b.ake029) sbzf,to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') akc194 " +
			" from "+t+",ac01 c,ae10 d,kc53 e " +
			" where b.aaz001=d.aaz001 and b.aae140='20' and a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 " +
			" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 and e.eaa034(+)>=a.eke130"+document.all.bcyl.value;
	DCML= 
		"select sbp_public.f_Get_Codeview('AKA077',b.aka077) 退费标志," + 
		" decode(e.eaz025,'5','黑','6','灰','7','白','8','重') 限制类型," +
		" c.aac003		姓名 ," + 
		" c.eac001   	社保编号," + 
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004) 性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005		临床诊断  ," +
		" to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') 结算时间," + 
		" to_char(a.eke130,'YYYY-MM-DD') 开始时间," + 
		" to_char(a.eke131,'YYYY-MM-DD') 结束时间," + 
		" b.akc264		总费用," + 
		" b.akb067		现金支付," + 
		" (b.elc007-b.ake029) 社保支付 ," + 
		" b.ake029		补充支付," + 
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)		险种类型," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)		待遇类别," + 
		" d.aab004		工作单位 ," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)		报销类型," + 
		" a.aae044		就诊医院 ," + 
		" a.ake023		就诊科室," + 
		" a.ekz024	 	病案号 ," + 
		" a.ake020   	床位号 ," + 
		" a.akc190   	住院号 " + 
		" from "+t+",ac01 c,ae10 d,kc53 e " +
		" where b.aaz001=d.aaz001 and b.aae140='20' and a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217"+
		" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 and e.eaa034(+)>=a.eke130";
			
	DCMX=
		"select f.aab001 	单位编码," +
		" g.aab004   		工作单位 ," + 
		" decode(k.eaz025,'5','黑','6','灰','7','白','8','重','无') 限制类型," +
		" c.eac001 			社保编码 ," +
		" c.aac003 			姓名 ," +
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)         性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005   		诊断疾病  ," + 
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)         险种," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)         报销类型," + 
		" e.eke093           处方号        ," +
		" e.ake001           中心编码      ," + 
		" e.ake005           医院编码      ," + 
		" v.ake002           中心名称      ," + 
		" e.ake006           医院名称      ," + 
		" e.aka070           剂型          ," + 
		" e.aka074           规格          ," + 
		" e.aka067           单位          ," + 
		" e.eke112           费用发生时间  ," + 
		" e.eke056           贴数          ," + 
		" e.aka068           单价          ," + 
		" e.akc226           数量          ," + 
		" e.aae019           金额          ," + 
		" e.eke062           超限自费       ," + 
		" (case when e.aka065=2 then e.aka069 when e.aka065=12 then e.aka069 else 0 end)        自负比例      	," + 
		" (case when e.aka065=2 then e.akc228 when e.aka065=12 then e.akc228 else 0 end)        自负金额      	," + 
		" (case when e.aka065=2 then 0 when e.aka065=12 then 0 else e.aka069 end)               自费比例      	," + 
		" (case when e.aka065=2 then e.akc268+e.eke109 when e.aka065=12 then e.akc268+e.eke109 else e.eke022 end)  自费金额  		," + 
		" (e.aae019-e.eke022) 	可报金额      ," + 
		" v.aka043			招标通用名	,"+
		" v.aka061			招标商品名	,"+
		" v.aka074			招标规格	,"+
		" v.aka041			招标转换比	,"+
		" v.eke001			招标生产厂家	,"+
		" e.ake006   		医院名称      ," + 
		" e.ake006			医院商品名	,"+
		" e.aka070    		医院剂型          ," + 
		" e.aka074			医院规格	,"+
		" null				医院包装量	,"+
		" e.eke001			医院生产厂家	,"+
		" a.aae044  		就诊医院  	 ," +
		" a.ake023  		就诊科室  	 ," +
		" v.aae013			限制内容"+
		" from "+t1+",ac01 c,ab01 f,ae10 g,kc53 k,v_ka02ka03 v " +
		" where b.aaz216=e.aaz216 and b.aae283=e.aae283 and a.aaz217=b.aaz217 and b.aka077='0' " +
		" and c.aac001=b.aac001 and c.aac001=a.aac001 and f.aaz001=b.aaz001 and g.aaz001=f.aaz001"+
		" and k.aac001(+)=a.aac001 and k.eaa033(+)<=a.eke130 and k.eaa034(+)>=a.eke130 and v.ake001=e.ake001 and v.ake003=e.ake003";
	var querySQL="";
	var aaz001=document.all.aaz001.value;
	if(aaz001.replace(/(-)/g,"").length>0){
		querySQL += " and b.aaz001 = "+aaz001;
	}
	var aaz107=document.all.aaz107.value;
	if(aaz107.replace(/(-)/g,"").length>0){
		querySQL += " and a.aaz107 = "+aaz107;
	}
	var aae030=document.all.aae030.value;
	if(aae030.replace(/(-)/g,"").length>0){
		querySQL += " and b.ake010 >= " + aae030.replace(/(-)/g,"");		
	}
	var aae031=document.all.aae031.value;
	if(aae031.replace(/(-)/g,"").length>0){
		querySQL += " and b.ake010 <= " + aae031.replace(/(-)/g,"");		
	}
	var eae020=document.all.eae020.value.replace(/(-)/g,"");
	if(eae020.length>0){
		if(eae020=='22'){
			querySQL=querySQL+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(eae020=='33'){
	 		querySQL=querySQL+" and b.eae020 in('20','24') ";
		}	
		else if(eae020=='42'){
			 querySQL=querySQL+" and b.eae020 in('20','24','29') and b.akc021<>'31' ";
		}else if(eae020=='43'){
	 		querySQL=querySQL+" and b.eae020 in('20','24','29') ";
		}
		else if(eae020!='31'){
	 		querySQL=querySQL+" and b.eae020='"+eae020+"'";
		}else{
	 			querySQL=querySQL+" and b.akc021 =31";	
			}
	}
    var aka078=document.all.aka078.value;
    if(aka078!=null&&aka078!=""){
	 	querySQL += " and a.aka078='"+aka078+"'";
    }
	var aka030=document.all.aka030.value;
	if(aka030.replace(/(-)/g,"").length>0){
		if(aka030=='1'){
			querySQL += " and b.aka030 = '"+aka030+"' ";
		}
		else{
			if(aka030=='2'){
				querySQL += " and b.aka030 = '"+aka030+"' and b.aaz107 in(select aaz107 from kb01 where akb022='1') ";
			} 
			else if(aka030=='3'){
		 		querySQL += " and b.aaz107 like '3304%' and b.aka030='2' and b.aaz107 in(select aaz107 from kb01 where akb022='5') ";
		 	}else{
		 		querySQL += " and b.aaz107 not like '3304%' and b.aka030='2' and b.aaz107 in(select aaz107 from kb01 where akb022='6') ";
		 	}  	
		}
	}
	var ekf004=document.all.ekf004.value;
	if(ekf004){
		querySQL += " and b.aaz107 in (select aaz107 from kb01 where aae100='1' and ekf004='"+ekf004+"') ";
	}
	var aac004=document.all.aac004.value;
	if(aac004){
		querySQL += " and c.aac004='"+aac004+"' ";
	}
 	document.all.aaz216.value="";
 	document.all.aae283.value="";
 	DCML += querySQL+" order by b.ake010 desc ";
 	DCMX += querySQL+" order by b.aac001, b.ake010 desc ";
 	querySQL=querySQL1+querySQL+" order by  b.ake010 desc ";
	odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL,sqlType:"SQL"});
}
function doDbClick(grid,rowIndex,event){
	var t=" kc28 ";
	var ekz017=document.all.ekz017.value;
	if(ekz017='1'){
		t=" kci7 ";
	}
	var ds=grid.store.data	;
	var aaz216 =ds.itemAt(rowIndex).get("aaz216");
	document.all.aaz216.value=aaz216;
	var aae283=ds.itemAt(rowIndex).get("aae283");
	document.all.aae283.value=aae283;
	var sql=" select aaz214,aaz217,aaz216,aae283,aka063,eke050,eke051,eke052,eke022,aae013,eke053 " +
			" from "+t+" where aaz216= "+aaz216+" and aae283="+aae283;
	sql=sql+" union all " +
			" select null,null,null,null,'合计',sum(nvl(eke050,0)) eke050,sum(nvl(eke051,0))eke051," +
			" sum(nvl(eke052,0))eke052,sum(nvl(eke022,0))eke022, null,sum(nvl(eke053,0))eke053 " +
			" from "+t+" where aaz216= "+aaz216+" and aae283="+aae283;
	var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid2', params);
}
function doDbClick1(grid,rowIndex,event){
	var ekz017=document.all.ekz017.value;
	if(ekz017='1'){
		biaoji=" -1 ";
	}
	var ds=grid.store.data	;
	var dto={};
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	var aka063=ds.itemAt(rowIndex).get("aka063");
    var aae283=ds.itemAt(rowIndex).get("aae283");
    if(aae283==null){
    	return;
    }
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063+"&biaoji="+biaoji ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}
function click(){
	if(document.all.aaz216.value=="" ){
		alert("请先选择费用");
		return;
	}
	var ekz017=document.all.ekz017.value;
	if(ekz017='1'){
		biaoji=" -1 ";
	}
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+document.all.aaz216.value+"&aae283="+document.all.aae283.value+"&aka063=null"+"&biaoji="+biaoji  ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}
function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	var aae283=record.data.aae283;
	var aaz216=record.data.aaz216;
	var eae020=record.data.eae020;
	var aka130=record.data.aka130;
	var fla='结算单';
	if(aaz216==null){
		fla="";
	}
    return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+fla+"</a>";
}
//////////////对时间格式的控制///////////////////
function doChangeDate(obj){
	var date=obj.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	date = Date.parseDate(date,'Ymd');
	obj.value = date.format('Ymd');
}
function doAae031(obj){
	doChangeDate(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
		return false;
	}
}
function expPersonInfo(){
	fileNameSim = "筛查结果导出";
	sheetNameSim = "筛查结果导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim = DCMX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

