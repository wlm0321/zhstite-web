
function doQuery(){
	Ext.getCmp("grid1").store.removeAll();
	var querySQL="";
	var querySQL2="select   0 eke035,null aaz217,null aaz216,null aae283,null aka018,null aka077," +
			" 0 aac001,null aac003,null eac001,null aaz107,null aae044,null aka130,null ake010,null eke130,null eke131,null aae036, " +
			" sum(b.akc264) akc264,sum(b.akb067) akb067,sum(b.ekb066) ekb066,sum(b.ekb065) ekb065,sum(b.ake029) ake029," +
			" null eke027,sum(d.eke036) eke036,sum(d.eke037) eke037,sum(b.ake034) ake034,sum(b.ake036) ake036," +
			" sum(b.ake039) ake039,sum(b.ake035) ake035,sum(b.ake026) ake026,sum(b.ake032) ake032,sum(b.eke024) eke024,sum(b.ake043) ake043" +
			" from kc29 a,kc25 b,ac01 c,kc26_bcyl d" +
			" where c.aac001=a.aac001 and a.aaz217=b.aaz217 ";
	var querySQL1="select   nvl(d.eke035,0) eke035,a.aaz217,b.aaz216,b.aae283,nvl(d.aka018,'0') aka018,b.aka077," +
			" c.aac001,c.aac003,c.eac001,b.aaz107,a.aae044,b.aka130,b.ake010," +
			" to_char(a.eke130,'YYYY-MM-DD') eke130,to_char(a.eke131,'YYYY-MM-DD') eke131,to_char(d.aae036,'YYYY-MM-DD') aae036, " +
			" b.akc264,b.akb067,b.ekb066,b.ekb065,b.ake029,d.eke027,d.eke036,d.eke037,b.ake034,b.ake036," +
			" b.ake039,b.ake035,b.ake026,b.ake032,b.eke024,b.ake043" +
			" from kc29 a,kc25 b,ac01 c,kc26_bcyl d" +
			" where c.aac001=a.aac001 and a.aaz217=b.aaz217 ";
	DCML=
		"select  /*+index(b IDX_KC25_AKE010)*/ " +
		" sbp_public.f_Get_Codeview('AKA018',nvl(b.aka018,'0'))	结算状态," + 
		" sbp_public.f_Get_Codeview('AKA077',b.aka077)	退费标志," + 
		" c.aac003		姓名 ," + 
		" c.eac001   	社保编号," + 
		" c.aae135   	身份证," + 
		" b.aaz107   	医院编码," + 
		" a.aae044   	医院名称," + 
		" sbp_public.f_Get_Codeview('AKA030',b.aka030)	结算类型," +
		" sbp_public.f_Get_Codeview('AKA130',b.aka130)	报销类型," +
		" b.ake010 		结算时间," + 
		" to_char(a.eke130,'YYYY-MM-DD') 开始时间," + 
		" to_char(a.eke131,'YYYY-MM-DD') 结束时间," + 
		" to_char(d.aae036,'YYYY-MM-DD') 经办时间," + 
		" b.akc264		总费用," + 
		" b.akb067		现金支付," + 
		" b.ekb066		自费现金," + 
		" b.ekb065		自负现金," + 
		" b.ake029		补充支付," +
		" d.eke027		补充医疗限额,"+
		" d.eke036		补充支付1," +
		" d.eke037		补充支付2" + 
		" from kc29 a,kc25 b,ac01 c,kc26_bcyl d" +
		" where c.aac001=a.aac001 and a.aaz217=b.aaz217 ";
	var aka018=document.all.aka018.value;
	if(aka018=='0' || aka018=='' || aka018==null){
		querySQL += " and d.aaz216(+)=b.aaz216 and d.aae283(+)=b.aae283 ";
		if(aka018=='0'){
			querySQL += " and not exists(select 1 from kc26_bcyl where aaz216=b.aaz216 and aae283=b.aae283 and aka018<>'0')";
		}
	}
	else{
		querySQL += " and d.aaz216=b.aaz216 and d.aae283=b.aae283 and d.aka018='"+aka018+"' ";
	}
	querySQL += " and b.aae140='20' and b.ake029<>0 ";
	var aaz107=document.all.aaz107.value;
	if(aaz107!=''){
		querySQL += " and a.aaz107 = "+aaz107;
	}
	//计算查询根据结算时间
	var ake010bg=document.all.ake010bg.value.toString().replace(/(-)/g,"");
	if(ake010bg>0){
		querySQL += " and b.ake010 >= " + ake010bg;
	}
	var ake010ed=document.all.ake010ed.value.toString().replace(/(-)/g,"");
	if(ake010ed>0){
		querySQL += " and b.ake010 <= " + ake010ed;
	}
	//审核查询根据经办时间
	var aae036bg=document.all.aae036bg.value.toString().replace(/(-)/g,"");
	if(aae036bg>0){
		querySQL += " and to_char(d.aae036,'yyyymmdd') >= " + aae036bg;
	}
	var aae036ed=document.all.aae036ed.value.toString().replace(/(-)/g,"");
	if(aae036ed>0){
		querySQL += " and to_char(d.aae036,'yyyymmdd') <= " + aae036ed;
	}
	var aka030=document.all.aka030.value;
	if(aka030!=''&&aka030!='0'){
		if (aka030=='1' ){
			querySQL += " and b.aka030 = '"+aka030+"' ";
		}else{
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
	var aac001=document.all.aac001.value;
	if(aac001!=''){
		querySQL += " and c.aac001 = "+aac001;
	}
	var eae020=document.all.eae020.value;
	if(eae020!=''&&eae020!=null&&eae020!='0'){
		if(eae020=='22'){
			querySQL += " and b.eae020 in('20','24') and b.akc021<>'31' ";
		}
		else if(eae020=='33'){
	 		querySQL += " and b.eae020 in('20','24') ";
		}	
		else if(eae020=='42'){
			 querySQL += " and b.eae020 in('20','24','29') and b.akc021<>'31' ";
		}
		else if(eae020=='43'){
	 		querySQL += " and b.eae020 in('20','24','29') ";
		}
		else if(eae020!='31'){
 			querySQL += " and b.eae020='"+eae020+"'";
		}
		else{
 			querySQL += " and b.akc021 = '31'";
		}	
	}
    var sql9="";
    var ywlx=document.all.ywlx.value;
    if(ywlx!=null&&ywlx!=""&&ywlx!='0'){
	 	if(ywlx=='1'){
	 		sql9=" '11','12','13','14' ,'16','17','18','19'  ";
	 	}
	    if(ywlx=='2'){
	    	sql9=" '21','22','23','24','25','27','28','29'  ";
	    }
	    if(ywlx=='3'){
	    	sql9=" 15  ";//门诊规定病
	    }
	    if(ywlx=='4'){
	    	sql9=" 26 "; //家庭病床
	    }   
	    querySQL += " and b.aka130 in("+sql9+") ";  
    }
 	DCML += querySQL+" order by a.aac001,b.akc194 ";
 	
 	querySQL=querySQL2+querySQL+" union all "+querySQL1+querySQL+" order by aac001,ake010 ";
	//odin.alert(querySQL);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}


function doCompute(){
	var aka018=document.all.aka018.value;
	if(aka018=='3'){
		alert("审核通过的数据不能进行计算");
		return false;
	}
	var aaz107 = document.all.aaz107.value;
	if(aaz107 == '' || aaz107 == null){
		aaz107 = 0;
	}
	var ake010bg=document.all.ake010bg.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(ake010bg=='' || ake010bg == null){
		alert("请输入结算开始时间");
		return false;
	}
	var ake010ed=document.all.ake010ed.value.replace(/\s|\-/g, "");//去掉所有空格及"-"
	if(ake010ed=='' || ake010ed == null){
		alert("请输入结算结束时间");
		return false;
	}
	var aac001 = document.all.aac001.value;
	if(aac001 == '' || aac001 == null){
		aac001 = 0;
	}
	var aka018 = document.all.aka018.value;
	var ywlx = document.all.ywlx.value;
	var eae020 = document.all.eae020.value;
	var aka030 = document.all.aka030.value;
	if(aka030 == '' || aka030 == null){
		aka030 = '0';
	}
	var dto={};
		dto.aaz107 = aaz107;
		dto.ake010bg = ake010bg;
		dto.ake010ed = ake010ed;
		dto.aac001 = aac001;
		dto.aka018 = aka018;
		dto.ywlx = ywlx;
		dto.eae020 = eae020;
		dto.aka030 = aka030;
	compute(dto,computeSucc,null);
}
function computeSucc(){
	alert("计算成功");
	Ext.getCmp("grid1").store.removeAll();
}
function auditPass(){
	if(confirm("是否确认审核通过？")){
		document.all.flag.value='3';//表示aka018要更新为3审核通过
	    odin.getGridJsonData("grid1");
		odin.submit(document.all.supplementaryMedComputeForm,doSaveSuccess,null);
	}
}

function auditNoPass(){
	if(confirm("是否确认审核不通过？")){
		document.all.flag.value='0';//表示aka018要更新为0未结算
	    odin.getGridJsonData("grid1");
		odin.submit(document.all.supplementaryMedComputeForm,doSaveSuccess,null);
	}
}
function doSaveSuccess(){
	var flag=document.all.flag.value;
	if(flag=='3'){
		alert("审核通过");
	}
	if(flag=='2'){
		alert("审核不通过");
	}
	document.all.flag.value='';
	Ext.getCmp("grid1").store.removeAll();
}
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
	if(obj.value<document.all.aae030bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function expPersonInfo(){
	fileNameSim = "补充结算记录导出";
	sheetNameSim = "补充结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}



