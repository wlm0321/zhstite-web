
var isAddOrEdit = 0; //0为新增，1为修改
var fileNameSim = "导出全部记录";
var sheetNameSim = "导出全部记录";
var querySQLSim = "";

var DCML="";// 导出报销记录
var DCMX="";// 导出明细

function checkRetrieAdminAudit(response){
	odin.ext.getCmp('kc25').store.removeAll();
	document.all.aac001.value = response.aac001; 
	document.all.eac001.value = response.eac001; 
    document.all.aac003.value = response.aac003; 
}

function onQuery(){
	getPageInfo();
}

function openToStop(grid,rowIndex,event){
	var ds=grid.store.data;
	var row= rowIndex;
	var aaz216=ds.itemAt(rowIndex).get("aaz216"); 
	var aae283=ds.itemAt(rowIndex).get("aae283");
	var aka063='0';
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063 ,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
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
function showDetail1(aaz216 ,aka130,eae020,aae283){
	if(aaz216==null){
		alert("该列为统计列");
		return;
	}
 	if(aka130=='12'||aka130=='13'||aka130=='14'||aka130=='17'||aka130=='11'||aka130=='18'){
		if(eae020=='27'){
			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else if(eae020=='25'){
			odin.billPrint("JX03010052","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else{
			odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
	}
	else if(aka130=='21'||aka130=='15'||aka130=='23'||aka130=='26'||aka130=='27'||aka130=='28'){
		if(eae020=='27'){
			odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else if(eae020=='25'){
			odin.billPrint("JX03010051","","JSID "+aaz216+" JSCXH " +aae283,true);
		}
		else {
			odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
		} 
	}
	else{
//		odin.billPrint("JX03010001","","JSID "+response.data.aaz216,true);
	}
}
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
	if(obj.value<document.all.ake010beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doAae031(obj){
	doTime(obj);  
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.aae031beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function getPageInfo(){
	var ake010end = document.all.ake010end.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var ake010beg = document.all.ake010beg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aae031end = document.all.aae031end.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aae031beg = document.all.aae031beg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
    var aac001 = document.all.aac001.value;
    var aaz107 = document.all.aaz107.value;
    var eke054 = document.all.eke054.value;
	var aae140 = document.all.aae140.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
   	if(aac001==null||aac001==""){
		alert("请先选择人员");
		return;
	}
 	var sql="";
 	var sql1="";
 	var sql3;
  	var sql2 = "select a.aae044,a.akb020,aka030,aka130,b.aaz216,b.aae030,b.aae031,ekc005," +
  			" akc264,elc007,ekb065,ekb066,akb067,ake038,ake039,ake029,ake035,ake026,eke024,ake043,ake032,aae283,aka077,eae020," +
  			" eke060,akc253,ake034,ake036,nvl(ake046,0) ake046,aaz285," +
  			" (nvl(elc007,0)-nvl(b.ake029,0)-nvl(b.eke133,0)-nvl(b.eke134,0)-nvl(b.eke135,0)-nvl(b.ake069,0) )sbzf,h.akb022,to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') akc194," +
  			" nvl(b.eke048,0) eke048,nvl(b.eke046,0) eke046,nvl(b.eke045,0) eke045,nvl(b.eke133,0) eke133,nvl(b.eke134,0) eke134," +
  			" nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0) dbbx,nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(ake029,0)+nvl(b.eke135,0) bcdb,a.ake013 ake013,nvl(b.eke050,0) eke050,nvl(b.ake069,0) ake069 " +
			" from Kc25 b,kc29 a,kb01 h where b.aaz107=h.aaz107 and b.aaz217=a.aaz217 ";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and b.aac001 ="+aac001;
 	} 
   	if(aaz107!=null&&aaz107!=""){
		sql =sql+ " and b.aaz107 ="+aaz107;
 	} 
 	if(eke054!=null&&eke054!=""){
		sql =sql+ " and b.eke054 ="+eke054;
 	} 
	if(ake010end.length>1){
		sql =sql+ " and b.ake010 <= "+ake010end;
	}
	if(aae031beg.length>1){
		sql =sql+ " and b.aae031 >= "+aae031beg;
	}
	if(aae031end.length>1){
		sql =sql+ " and b.aae031 <= "+aae031end;
	}
 	if(ake010beg.length>1){
 		sql =sql+ " and b.ake010>="+ake010beg;
 	} 
 	if(document.all.aka077.value){
 		sql= sql +" and b.aka077 ='"+document.all.aka077.value+"'";
 	}
 	var aka030=document.all.aka030.value;
 	if (aka030 !=null && aka030!='') {
   		if(aka030=='1'){
 			sql=sql+" and b.aka030 ='"+aka030+"'";
   		}
   		else{
     		sql=sql+" and b.aka030 = '2' ";
 			if(aka030=='2'){
   				sql=sql+" and h.akb022 = '1' "; 
 			}
 			else if(aka030=='3'){
   				sql=sql+" and h.akb022 = '5' "; 
 			}
 			else{
   				sql=sql+" and h.akb022 = '6' "; 
	 		}
  		}
	}
	if(document.all.eae0201.value){
		sql =sql +" and b.eae020 ='"+document.all.eae0201.value+"'";
	}
	if(document.all.aka078.value){
		sql= sql + " and a.aka078 ='"+document.all.aka078.value+"'";
	}
 	if(aae140.length>1&&aae140!='99'){
 		if(aae140='20'){
			sql =sql+ " and b.aae140 in('20','25') ";
 		}
 		else{
			sql =sql+ " and b.aae140='"+aae140+"'";
 		}
	}
	sql1="select '合计：' aae044,null akb020,null aka030,null aka130,null aaz216,null aae030,null aae031, null ekc005," +
		" sum(akc264) akc264,sum(elc007) elc007,sum(ekb065) ekb065,sum(ekb066) ekb066 ,sum(akb067) akb067,sum(ake038) ake038," +
		" sum(ake039) ake039,sum(ake029) ake029 ,sum(ake035) ake035,sum(ake026) ake026, sum(eke024) eke024,sum(ake043) ake043," +
		" sum(ake032) ake032,null aae283,null aka077,null eae020,sum(eke060) eke060,sum(akc253) akc253,sum(ake034) ake034," +
		" sum(ake036) ake036,sum(ake046) ake046,null aaz285,sum(sbzf) sbzf,null akb022,null akc194, " +
		" sum(eke048) eke048,sum(eke046) eke046,sum(eke045) eke045,sum(eke133) eke133,sum(eke134) eke134,sum(dbbx) dbbx," +
		" sum(bcdb) bcdb,null ake013,sum(nvl(eke050,0)) eke050,sum(nvl(ake069,0)) ake069 " +
		" from ("+sql2+sql+") " +
		" union all " + sql2+sql+
		" order by akc194 desc,aae030 desc,aae031 desc";
	DCML=
		"select sbp_public.f_Get_Codeview('AKA077',b.aka077)		退费标志," + 
		" decode(e.eaz025,'5','黑','6','灰','7','白','8','重')	限制类型," +
		" c.aac003		姓名 ," + 
		" c.eac001   	社保编号," + 
		" sbp_public.f_Get_Codeview('AAC004',  c.aac004)		性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005		临床诊断  ," + 
		" to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss') 结算时间," + 
		" to_char(a.eke130,'YYYY-MM-DD') 开始时间," + 
		" to_char(a.eke131,'YYYY-MM-DD') 结束时间," + 
		" b.akc264		总费用," + 
		" b.akb067		现金支付," + 
		" (b.elc007-nvl(b.ake029,0)-nvl(b.eke133,0)-nvl(b.eke134,0)-nvl(b.eke135,0)-nvl(b.ake069,0)) 社保支付 ," + 
		" b.ake029		补充支付," + 
		" nvl(b.eke133,0)+nvl(b.eke134,0)+nvl(b.eke135,0) 大病支付,"+
		" nvl(b.ake069,0) 大病无忧支付,"+
		" sbp_public.f_Get_Codeview('EAE020',  b.eae020)		险种类型," + 
		" sbp_public.f_Get_Codeview('AKC021',  b.akc021)		待遇类别," + 
		" d.aab004		工作单位 ," + 
		" sbp_public.f_Get_Codeview('AKA130',  b.aka130)		报销类型," + 
		" a.aae044		就诊医院 ," + 
		" a.ake023		就诊科室," + 
		" a.ekz024	 	病案号 ," + 
		" a.ake020   	床位号 ," + 
		" a.akc190   	住院号 " + 
		" from kc29 a,kc25 b,ac01 c,ae10 d,kc53 e,kb01 h " +
		" where b.aaz001=d.aaz001 and b.aae140 in('20','25') and a.aaz218=b.aaz218 and a.aac001=c.aac001 and a.aaz217=b.aaz217 and h.aaz107=a.aaz107"+
		" and e.aac001(+)=a.aac001 and e.eaa033(+)<=a.eke130 and e.eaa034(+)>=a.eke130 and e.aae016(+)='1' and e.eaz026(+)='1'" +sql +" order by a.akc194 desc ";
	DCMX=
		"select f.aab001 	单位编码," +
		" g.aab004   		工作单位 ," + 
		" decode(k.eaz025,'5','黑','6','灰','7','白','8','重','无') 限制类型," +
		" c.eac001 			社保编码 ," +
		" c.aac003 			姓名 ," +
		" sbp_public.f_Get_Codeview('AAC004',c.aac004)         性别 ," + 
		" (select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) 年龄," + 
		" a.ekc005   		诊断疾病  ," + 
		" sbp_public.f_Get_Codeview('EAE020',b.eae020)         险种," + 
		" sbp_public.f_Get_Codeview('AKC021',b.akc021)         待遇类别," + 
		" sbp_public.f_Get_Codeview('AKA130',b.aka130)         报销类型," + 
		" e.eke093          处方号        ," +
		" sbp_public.f_Get_Codeview('AKA063',e.aka063)         收费类别," + 
		" sbp_public.f_Get_Codeview('AKA065',e.aka065)         自负分类," + 
		" e.ake001			中心编码      ," + 
		" e.ake005			医院编码      ," + 
		" v.ake002			中心名称      ," + 
		" e.ake006			医院名称      ," + 
		" e.aka070			剂型          ," + 
		" e.aka074			规格          ," + 
		" e.aka067			单位          ," + 
		" to_char(e.eke112,'YYYY-MM-dd hh24:mi:ss')           费用发生时间   ," +
		" to_char(e.aae036,'YYYY-MM-dd hh24:mi:ss')           费用上传时间   ," +
		" e.eke056			贴数          ," + 
		" e.aka068			单价          ," + 
		" e.akc226			数量          ," + 
		" e.aae019			金额          ," + 
		" e.eke062			超限自费       ," + 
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
		" from kc22 e,kc25 b,kc29 a,ac01 c,ab01 f,ae10 g,kc53 k,v_ka02ka03 v,kb01 h " +
		" where b.aaz216=e.aaz216 and b.aae283=e.aae283 and a.aaz217=b.aaz217 and b.aae140 in('20','25') and b.aka077='0' " +
		" and c.aac001=b.aac001 and c.aac001=a.aac001 and f.aaz001=b.aaz001 and g.aaz001=f.aaz001 and h.aaz107=a.aaz107"+
		" and k.aac001(+)=a.aac001 and k.eaa033(+)<=a.eke130 and k.eaa034(+)>=a.eke130 " +
		" and v.ake001=e.ake001 and v.ake003=e.ake003  and k.aae016(+)='1' and k.eaz026(+)='1' " +sql +" order by a.akc194 desc ";
 	//odin.alert(sql1);
 	var params = {};
 		params.querySQL = sql1;
 		params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc25', params);
 	document.all.aaa123.value = sql1;
// 	odin.alert(sql1);
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:55;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	}	
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim=  DCMX;
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部明细信息";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部明细";
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}
function expMyExcelML(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部报销记录";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部记录";
	querySQLSim=  DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

	function copyAaz216(value, cellmeta, record, rowIndex, columnIndex, store){
		var row= rowIndex;
		var aaz216=record.data.aaz216;
//		var aae283=record.data.aae283;
//		var eae020=record.data.eae020;
		var jslsh =aaz216;
		if(aaz216==null){
			jslsh="";
		}
        return	"<a href='javascript:showAaz216("+aaz216+")'>"+jslsh+"</a>";
		
	}
	function showAaz216(aaz216){
		odin.alert(aaz216);
//		window.clipboardData.setData("Text",aaz216); 
//		alert("已复制<"+aaz216+">到粘贴板!");
	}
	
	function copyAaz285(value, cellmeta, record, rowIndex, columnIndex, store){
		var row= rowIndex;
		var aaz285=record.data.aaz285;
		var yjslsh =aaz285;
		if(aaz285==null){
			yjslsh="";
		}
        return	"<a href='javascript:showAaz285("+aaz285+")'>"+yjslsh+"</a>";
		
	}
	function showAaz285(aaz285){
		odin.alert(aaz285);
	}

	

