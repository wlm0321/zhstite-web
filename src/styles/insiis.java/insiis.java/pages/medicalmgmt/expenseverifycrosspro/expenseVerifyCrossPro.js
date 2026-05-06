var fileNameSim = "结算记录导出";
var sheetNameSim ="结算记录导出";
var querySQLSim = "";
var DCML="";


function aae002Change(){
	var aae002 = document.all.aae002.value;
    if(aae002.length != 6){
    	odin.alert("请输入正确格式的时间！例如：201711"); 
    	document.all.aae002.value = "";
    	return;
    }
}

////////////////////页面分页显示///////////////////////
function onQuery(){
	var aaz107 = document.all.aaz107.value;
	var ekf004 = document.all.ekf004.value;
	if(document.all.all.checked==false){
		if(aaz107.replace(/(-)/g,"").length==0&&ekf004.replace(/(-)/g,"").length==0){
			alert("请先选择医院、管理员或全选");
			return;
		}
	}
	var ekz025=document.all.ekz025.value;
	document.all.ekz025_1.value=ekz025;
	var eae020=document.all.eae020.value;
	var param1 = MDParam.param1;
	
	var aaaa=" case when (a.ekz025 is null or a.ekz025 = '0') then '0' "
			+" when (a.ekz025 = '1' and a.eke111 is not null and not exists(select 1 from kf20 where aaz272=a.aaz272)) then '1' "
			+" when (a.ekz025 = '2' and a.aaz272 is not null and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='1' and eaz002='0' and aae016='0')) then '2' "
			+" when (a.ekz025 = '2' and a.aaz272 is not null and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='0' and aae016='0')) then '3' "
			+" when (a.ekz025 = '2' and a.aaz272 is not null and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='1' and aae016='0')) then '4' "
			+" when (a.ekz025 = '3' and a.aaz272 is not null and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='3' and eaz002='1' and aae016='1')) then '5' end "
	
	if(param1=='2'){
		var querySQL="select "+aaaa+" ekz025,b.aae044,a.aka030,a.aka130,a.aaz216,a.aae013,a.eke111,(select ake056 from kf20 where aaz272=a.aaz272) ake056," +
				" a.ake010,a.aae030,a.aae031,b.ekc005,a.akc264,a.elc007, " +
				" a.ekb065,a.ekb066,a.akb067,a.ake038,a.ake039,decode(a.eae020,'25',0,a.ake029) ake029,ake035,a.ake026,a.eke024,a.ake043,a.ake032,a.aae283,a.aka077, " +
				" a.eae020,a.eke060,a.akc253,a.ake034,a.ake036,a.ake046,c.eac001,c.aac003,(a.elc007-nvl(a.ake029,0)-nvl(a.eke133,0)) sbzf, " +
				" a.eke048,a.eke046,a.eke045,decode(a.eae020,'25',nvl(a.ake029,0)+nvl(a.eke133,0),nvl(a.eke133,0)) eke133,(nvl(ake029,0)+nvl(a.eke133,0)) bcdbzf," +
				" nvl(a.eke050,0) eke050,nvl(a.ake069,0) ake069,a.akc021 "+
				" from Kc25 a,kc29 b,ac01 c,ks16 d " +
				" where a.aaz217=b.aaz217 and a.aac001=c.aac001  and a.aka030='2' and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' ";
		DCML="select sbp_public.f_Get_Codeview('EKZ025S',"+aaaa+") 结算状态," +
				" sbp_public.f_Get_Codeview('AKA077',a.aka077) 退费标志,c.aac003 姓名,c.eac001 社保编号,b.aae044 医院名称," +
				" sbp_public.f_Get_Codeview('AKA030',a.aka030) 结算类型,a.aae013 经办人,a.eke111 登帐时间," +
				" (select ake056 from kf20 where aaz272=a.aaz272) 月结算经办时间,a.ake010 结算时间,a.aae030 开始时间,a.aae031 结束时间," +
				" sbp_public.f_Get_Codeview('AKA130',a.aka130) 报销类型,a.akc264 总费用,a.eke060 乙类自负,a.akc253 自费费用," +
				" a.ake034 当年账户,a.ake036 历年账户,a.ake046 共济账户,a.ake039 统筹基金,a.ake035 公务员补助,a.ake026 单位补助,a.ake032 二乙基金," +
				" a.eke024 劳模补助,a.ake043 离休基金,a.elc007 合计报销金额,a.ekb066 自费现金,a.ekb065 自负现金,a.akb067 现金支付," +
				" (a.elc007-nvl(ake029,0)-nvl(a.eke133,0)) 社保支付,decode(a.eae020,'25',0,a.ake029) 补充保险,a.aaz216 结算流水号,a.aae283 结算次序号, " +
				" a.eke048 残保基金,a.eke046 优抚基金,a.eke045 民政救助,decode(a.eae020,'25',nvl(a.ake029,0)+nvl(a.eke133,0),nvl(a.eke133,0)) 大病保险," +
				" (nvl(a.ake029,0)+nvl(a.eke133,0)) 补充大病,nvl(a.eke050,0) 工会互助,nvl(a.ake069,0) 大病无忧,a.akc021 待遇类别 "+
				" from Kc25 a,kc29 b,ac01 c,ks16 d " +
				" where a.aaz217=b.aaz217 and a.aac001=c.aac001 and a.aka030='2' and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' ";
	} else {
		var querySQL="select "+aaaa+" ekz025,b.aae044,a.aka030,a.aka130,a.aaz216,a.aae013,a.eke111,(select ake056 from kf20 where aaz272=a.aaz272) ake056," +
				" a.ake010,a.aae030,a.aae031,b.ekc005,a.akc264,a.elc007, " +
				" a.ekb065,a.ekb066,a.akb067,a.ake038,a.ake039,decode(a.eae020,'25',0,a.ake029) ake029,ake035,a.ake026,a.eke024,a.ake043,a.ake032,a.aae283,a.aka077, " +
				" a.eae020,a.eke060,a.akc253,a.ake034,a.ake036,a.ake046,c.eac001,c.aac003,(a.elc007-nvl(a.ake029,0)-nvl(a.eke133,0)) sbzf, " +
				" a.eke048,a.eke046,a.eke045,decode(a.eae020,'25',nvl(a.ake029,0)+nvl(a.eke133,0),nvl(a.eke133,0)) eke133,(nvl(ake029,0)+nvl(a.eke133,0)) bcdbzf," +
				" nvl(a.eke050,0) eke050,nvl(a.ake069,0) ake069,a.akc021 "+
				" from Kc25 a,kc29 b,ac01 c,ks18 d " +
				" where a.aaz217=b.aaz217 and a.aac001=c.aac001  and a.aka030='2' and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' ";
		DCML="select sbp_public.f_Get_Codeview('EKZ025S',"+aaaa+") 结算状态," +
				" sbp_public.f_Get_Codeview('AKA077',a.aka077) 退费标志,c.aac003 姓名,c.eac001 社保编号,b.aae044 医院名称," +
				" sbp_public.f_Get_Codeview('AKA030',a.aka030) 结算类型,a.aae013 经办人,a.eke111 登帐时间," +
				" (select ake056 from kf20 where aaz272=a.aaz272) 月结算经办时间,a.ake010 结算时间,a.aae030 开始时间,a.aae031 结束时间," +
				" sbp_public.f_Get_Codeview('AKA130',a.aka130) 报销类型,a.akc264 总费用,a.eke060 乙类自负,a.akc253 自费费用," +
				" a.ake034 当年账户,a.ake036 历年账户,a.ake046 共济账户,a.ake039 统筹基金,a.ake035 公务员补助,a.ake026 单位补助,a.ake032 二乙基金," +
				" a.eke024 劳模补助,a.ake043 离休基金,a.elc007 合计报销金额,a.ekb066 自费现金,a.ekb065 自负现金,a.akb067 现金支付," +
				" (a.elc007-nvl(ake029,0)-nvl(a.eke133,0)) 社保支付,decode(a.eae020,'25',0,a.ake029) 补充保险,a.aaz216 结算流水号,a.aae283 结算次序号, " +
				" a.eke048 残保基金,a.eke046 优抚基金,a.eke045 民政救助,decode(a.eae020,'25',nvl(a.ake029,0)+nvl(a.eke133,0),nvl(a.eke133,0)) 大病保险," +
				" (nvl(a.ake029,0)+nvl(a.eke133,0)) 补充大病,nvl(a.eke050,0) 工会互助,nvl(a.ake069,0) 大病无忧,a.akc021 待遇类别 "+
				" from Kc25 a,kc29 b,ac01 c,ks18 d " +
				" where a.aaz217=b.aaz217 and a.aac001=c.aac001 and a.aka030='2' and a.aaz107=d.akb020 and a.aaz216=d.aaz216 and d.aae139='1' ";
	}
	var querytj='';
	if(eae020=='20'){
		querytj += " and a.aae140='20'  and a.eae020 in ('20','24','29')";
	}else if(eae020=='100'){
		querytj += " and a.aae140 in ('20','25') and a.eae020 in ('20','24','29','27','25')";
	}else if(eae020=='25'){
		querytj += " and a.aae140='25' and a.eae020 = '"+eae020+"' ";
	}
	else{
		querytj += " and a.aae140='20' and a.eae020 = '"+eae020+"' ";
	}
	//未登帐：kc25.ekz025='0'或空
	if(ekz025 == '0'){
		querytj += " and (a.ekz025 is null or a.ekz025 = '0')"; 
	}
	//未结算：kc25.ekz025='1'且登帐时间kc25.eke111不为空
	else if(ekz025=='1'){
		querytj += " and a.ekz025 = '1' and a.eke111 is not null and not exists(select 1 from kf20 where aaz272=a.aaz272 and eaz002<>'2' and aae016<>'2') "; 
	}
	//已结算：kc25.ekz025='2'且kf20有数据（即kc25.aaz272不为空）且kf20.aka018='1'且kf20.eaz002='0'且kf20.aae016='0'
	else if(ekz025=='2'){
		querytj += " and a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='1' and eaz002='0' and aae016='0') "; 
	}
	//待初审：kc25.ekz025='2'且kf20有数据（即kc25.aaz272不为空）且kf20.aka018='2'且kf20.eaz002='0'且kf20.aae016='0'
	else if(ekz025=='3'){
		querytj += " and a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='0' and aae016='0') "; 
	}
	//待复审：kc25.ekz025='2'且kf20有数据（即kc25.aaz272不为空）且kf20.aka018='2'且kf20.eaz002='1'且kf20.aae016='0'
	else if(ekz025=='4'){
		querytj += " and a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='1' and aae016='0') "; 
	}
	//审核通过：kc25.ekz025='3'且kf20有数据（即kc25.aaz272不为空）且kf20.aka018='3'kf20.eaz002='1'且且kf20.aae016='1'
	else if(ekz025=='5'){
		querytj += " and a.ekz025 = '3' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='3' and eaz002='1' and aae016='1') "; 
	}else if(ekz025=='6'){
		querytj += " and ((a.ekz025 is null or a.ekz025 = '0')"; 
		querytj += " or (a.ekz025 = '1' and a.eke111 is not null and not exists(select 1 from kf20 where aaz272=a.aaz272 and eaz002<>'2' and aae016<>'2')) "; 
		querytj += " or (a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='1' and eaz002='0' and aae016='0')) "; 
		querytj += " or (a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='0' and aae016='0')) "; 		
		querytj += " or (a.ekz025 = '2' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='2' and eaz002='1' and aae016='0')) "; 		
		querytj += " or (a.ekz025 = '3' and a.aaz272 is not null " +
				" and exists(select 1 from kf20 where aaz272=a.aaz272 and aka018='3' and eaz002='1' and aae016='1'))) "; 		
	}
	
    if(aaz107 !="" && aaz107 !=null){
		querytj += " and a.aaz107="+aaz107;
    }
    var akb022=document.all.akb022.value;
//    if(akb022=='4' && MDParam.param1=='4'){
//    	querytj += " and a.aaz107 in (select aaz107 from kb01 where akb022='"+akb022+"' and aaz107 in (31010020014,31010020007,31010020002) " ;
//    } else if(akb022=='4' && MDParam.param1=='56') {
    	querytj += " and a.aaz107 in (select aaz107 from kb01 where akb022='"+akb022+"' and aaz107 not in (31010020014,31010020007,31010020002) " ;
//    } else {
//	    querytj += " and a.aaz107 in (select aaz107 from kb01 where akb022='"+akb022+"' " ;
//    }
    if(ekf004 !="" && ekf004 !=null){
		querytj += " and ekf004='"+ekf004+"'";
    }
    querytj += ")";
	var aae002=document.all.aae002.value;
	if (aae002 > 0){
		querytj += " and d.aae041 = '" + aae002 + "' ";
	} else {
		alert("数据量太大,请输入结算年月！");
		return null;
	}
    var aka078=document.all.aka078.value;
	if(aka078.replace(/(-)/g,"").length>0&&aka078!=0){
		querytj += " and b.aka078 = '"+aka078+"'";
	}
	var aac001=document.all.aac001.value;
	if(aac001.replace(/(-)/g,"").length>0){
		querytj += " and a.aac001 = '"+aac001+"'";
	}
//	var ake010bg=document.all.ake010bg.value.toString().replace(/(-)/g,"");
//	if(ake010bg>0){
//		querytj += " and a.ake010 >= " + ake010bg;	
//	}else{
//		alert("数据量太大,请输入结算开始日期！");
//		return null;
//	}
//	var ake010ed=document.all.ake010ed.value.toString().replace(/(-)/g,"");
//	if(ake010ed>0){
//		querytj += " and a.ake010 <= " + ake010ed;
//	}else{
//		alert("数据量太大,请输入结算结束日期！");
//		return null;
//	}
	//登帐时间
	var eke111bg=document.all.eke111bg.value.toString().replace(/(-)/g,"");
	if(eke111bg>0){
		querytj += " and a.eke111 >= " + eke111bg;	
	}
	var eke111ed=document.all.eke111ed.value.toString().replace(/(-)/g,"");
	if(eke111ed>0){
		querytj += " and a.eke111 <= " + eke111ed;
	}
	//月结算时间
	var ake056bg=document.all.ake056bg.value.toString().replace(/(-)/g,"");
	var ake056ed=document.all.ake056ed.value.toString().replace(/(-)/g,"");
	if(ake056bg>0){
		querytj += " and exists(select 1 from kf20 where aaz272=a.aaz272 and ake056 >= " + ake056bg;
		if(ake056ed>0){
			querytj += " and ake056 <= " + ake056ed;
		}
		querytj += " ) ";
	}
	var sql = querytj;
	
	var eac001=document.all.eac001.value;
	if(eac001>0){
		sql += " and c.eac001='"+eac001+"'";
	}
	sql += " order by a.ake010 desc";
	
	querySQL += sql;
//	odin.alert(querySQL);
	DCML += sql;
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

	var qsiDTO={};
	    qsiDTO.querysql = querytj;
	    qsiDTO.param1 = param1;
	querySum(qsiDTO,querySumInfoSuccess,null);
	
}

function querySumInfoSuccess(response){
      document.all.akc264.value=response.data[0][0]   ;  
      document.all.elc007.value=response.data[0][1]   ;  
      document.all.ekb065.value=response.data[0][2]   ;  
      document.all.ekb066.value=response.data[0][3]   ;  
      document.all.akb067.value=response.data[0][4]   ;  
      document.all.ake039.value=response.data[0][6]   ;  
      document.all.ake029.value=response.data[0][7]   ;  
      document.all.ake035.value=response.data[0][8]   ;  
      document.all.ake026.value=response.data[0][9]   ;  
      document.all.eke024.value=response.data[0][10]  ;  
      document.all.ake043.value=response.data[0][11]  ;  
      document.all.ake032.value=response.data[0][12]  ;  
      document.all.ake034.value=response.data[0][13]  ;  
      document.all.ake036.value=response.data[0][14]  ;  
      document.all.ake046.value=response.data[0][14]  ;  
      
      document.all.eke048.value=response.data[0][15]  ; 
      document.all.eke046.value=response.data[0][16]  ; 
      document.all.eke045.value=response.data[0][17]  ; 
      document.all.eke133.value=response.data[0][18]  ; 
      document.all.bcdbzf.value=response.data[0][7]+response.data[0][18];
      
      document.all.sbje.value=odin.round((response.data[0][1]-response.data[0][7]-response.data[0][18]),4);
      document.all.ake046.value=response.data[0][19]  ;  
}

//选定数据审核通过
function doVerify(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='0'){
		alert("只能对未登帐数据进行登帐操作");
		return false;
	}
	document.all.flag.value = "1";
	document.all.operatedes.value= "部分登帐";
	selectsave();
}
//选定数据审核不通过
function unSave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='1'){
		alert("只能对未结算数据进行取消登帐");
		return false;
	}
	document.all.flag.value = "-1";
	document.all.operatedes.value= "部分取消登帐";
	selectsave();
}
//只对选定的数据进行审核
function selectsave(){
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{
  		odin.getGridJsonData("grid1");
		odin.submit(document.ExpenseVerifyCrossProForm,auditSuccess,null); 
	}
}
function auditSuccess(){
	alert("操作成功！");
	onQuery();
}
//////////////批量审核通过////////
function doSave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='0'){
		alert("只能对未登帐数据进行登帐操作");
		return false;
	}
	document.all.flag.value='2';
	document.all.operatedes.value= "批量登帐";
	allsave();
}
///////////////批量审核不通过////////////
function doUnsave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='1'){
		alert("只能对未结算数据进行取消登帐");
		return false;
	}
	document.all.flag.value='-2';
	document.all.operatedes.value= "批量取消登帐";
	allsave();
}
//批量操作
function allsave(){
	var ekz025_1=document.all.ekz025_1.value;
	document.all.param1.value = MDParam.param1;
	if(ekz025_1!=document.all.ekz025.value){
	 	alert("请先查询");
	 	return;
	}
	var aaz107=document.all.aaz107.value;
	var ekf004=document.all.ekf004.value;
	if(document.all.all.checked==false){
		if( aaz107.replace(/(-)/g,"").length==0&&ekf004.replace(/(-)/g,"").length==0){
			alert("请先选择医院,管理员或全选");
			return;
		}
	}
	var operatedes=document.all.operatedes.value;
	if(confirm(" 确认 "+operatedes+"？'  ")){
		odin.submit(document.ExpenseVerifyCrossProForm,batchVerifySuccess,null); 
	}
}
function batchVerifySuccess(){
	alert("批量操作成功！");
	onQuery();
}

function doDbClick1(grid,rowIndex,event){
 	var ds=grid.store.data;
   	var aaz216=ds.itemAt(rowIndex).get("aaz216");
   	var aae283=ds.itemAt(rowIndex).get("aae283");
   	var aka063='0';
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}

/////////////////双击弹出框架/////////////////////////
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	queryItem(aaz216,itemQuerySuccess,null);      
}
function itemQuerySuccess(response){
    var grid1Data = new Array(response.data.queryList_yp.length);
		for(var i=0;i<response.data.queryList_yp.length;i++){	
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
			grid1Data[i].data.ake007=(response.data.queryList_yp[i])[18];
			grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
			grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
			grid1Data[i].data.ake005=(response.data.queryList_yp[i])[16];
			grid1Data[i].data.ake006=(response.data.queryList_yp[i])[17];
			grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
			grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
			grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
			grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
			grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
			grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
			grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
			grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
			grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
			grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
			grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
			grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
			grid1Data[i].data.kbje=odin.round((response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8],2);
			grid1Data[i].data.aka061=(response.data.queryList_yp[i])[15];
		}
		var grid2Data = new Array(response.data.queryList_zl.length);
		for(var i=0;i<response.data.queryList_zl.length;i++){	
			grid2Data[i]=new Ext.data.Record({});
			grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
			grid2Data[i].data.ake007=(response.data.queryList_zl[i])[18];
			grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
			grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
			grid2Data[i].data.ake005=(response.data.queryList_zl[i])[16];
			grid2Data[i].data.ake006=(response.data.queryList_zl[i])[17];
			grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
			grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
			grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
			grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
			grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
			grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
			grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
			grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
			grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
			grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
			grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
			grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
			grid2Data[i].data.kbje=odin.round((response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8],2);
			grid2Data[i].data.aka061=(response.data.queryList_zl[i])[15];
		}
		var obj ={};
		obj.grid1Data=grid1Data;
		obj.grid2Data=grid2Data;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
}
///////////////////定点医疗机构查询///////////
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
			document.all.aae044.value=rs.aae044;   
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("akb020",rs.aae044);
	}
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.aae044.value=record.get('value'); 
	odin.setSelectValue("akb020",record.get('value'));	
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

function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	var ekz025=record.data.ekz025;
	var aaz216=record.data.aaz216;
	var aae283=record.data.aae283;
	var ekz025=record.data.ekz025;
	var eke111=record.data.eke111;
	if(eke111== null){
		eke111="";
	}
	return	"<a href='javascript:showDetail1("+aaz216+"," +aae283+"," +ekz025+ ")'>  "+eke111+"  </a>";		
}

function showDetail1(aaz216,aae283,ekz025){
	if(ekz025=='2'||ekz025=='3'||ekz025=='4'||ekz025=='5'){
		alert("该费用已经月结算过");
		return false;
	}
	var obj={};
		obj.aaz216=aaz216;
		obj.aae283=aae283;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/expenseverify/expenseVerify_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
	if(rs){
		var dto={};
			dto.aaz216=aaz216;
			dto.aae283=aae283;
			dto.eke111=rs.eke111;
		saveEke111Time(dto,success1,fail);
	}	
}
function success1(response){
	alert("操作成功");
	onQuery();
}
function fail(response){
	alert("操作不成功");
}
function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}



