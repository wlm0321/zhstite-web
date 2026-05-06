var arrayStore = new Array(); 
var fileNameSim = "调整人员低保标准信息导出";
var sheetNameSim ="调整人员低保标准信息导出";
var querySQLSim = "";
var Flag="0";
//获取用户区域权限
var ua_aab301="";
var num_aab301=0;
var ua_eab009="";
var num_eab009=0;
var ua_eab030="";
var num_eab030=0;
var AreaList="";
  
function getUserArea(){
//	alert(userid);
	getUserAreaList(userid,getUASucc,null);
}
function getUASucc(response){
	for(var i=0;i<response.data.length;i++){
//		list_01=list_01+"<option value='"+response.data[i].aaa102+"'>"+response.data[i].aaa103+"</option>";
		if(response.data[i].aaa100=="AAB301"){
			ua_aab301=response.data[i].aaa102;
			num_aab301=num_aab301+1;
		}else if(response.data[i].aaa100=="EAB009"){
			ua_eab009=response.data[i].aaa102;
			num_eab009=num_eab009+1;
		}else if(response.data[i].aaa100=="EAB030"){
			ua_eab030=response.data[i].aaa102;
			num_eab030=num_eab030+1;
		}else{
			
		}
		AreaList=AreaList+i+"-"+response.data[i].aaa100+"-"+response.data[i].aaa102+"\n";
	}
	setAreaAAB301();
}
function setAreaAAB301(){
	if(ua_aab301!=""&&num_aab301==1){
		odin.loadDataForSelectStore('aab301','AAB301',null," aaa100='AAB301' and aaa102="+ua_aab301,true);
		odin.setSelectValue("aab301",ua_aab301);
		getEab009();
		setAreaEAB009();
	}
}
function setAreaEAB009(){
	if(ua_eab009!=""&&num_eab009==1){
		odin.loadDataForSelectStore('eab009','EAB009',null," aaa100='EAB009' and aaa102="+ua_eab009,true);
		odin.setSelectValue("eab009",ua_eab009);
		getEab030();
		setAreaEAB030();
	}else{
		getEab009();
	}
}
function setAreaEAB030(){
	if(ua_eab030!=""&&num_eab030==1){
		odin.loadDataForSelectStore('eab030','EAB030',null," aaa100='EAB030' and aaa102="+ua_eab030,true);
		odin.setSelectValue("eab030",ua_eab030);
	}else{
		getEab030();
	}
}

function getCivilStandard(){
	getStandard(getCivilStandardSucc,null)
}
function getCivilStandardSucc(response){
	var hkc182=response.data.hkc182;
	var hkc183=response.data.hkc183;
	document.all.hkc182_new.value=hkc182;
	document.all.hkc183_new.value=hkc183;
}

/**
 * 查询
 */
function query(){
	getStandard(getStandardSucc,getStandardFail)
}

function getStandardSucc(response){
	var hkc182=response.data.hkc182;
	var hkc183=response.data.hkc183;
	document.all.hkc182_new.value=hkc182;
	document.all.hkc183_new.value=hkc183;
	var hkc182_set=document.all.hkc182_set.value;
	var hkc183_set=document.all.hkc183_set.value;
	if(hkc182_set!=null&&hkc182_set!=""){
		hkc182=hkc182_set;
	}else{
//		alert("hkc182_set is NULL");
	}
	if(hkc183_set!=null&&hkc183_set!=""){
		hkc183=hkc183_set;
	}else{
//		alert("hkc183_set is NULL");
	}
//	odin.alert(hkc182+"-"+hkc183);
//	var eae031=document.all.eae031.value;
//	var filter=document.all.filter.value;
//	if(eae031!=null&&eae031!=""){
//		filter=filter+" and "+eae031;
//	}
//	odin.alert(1);
	queryList(hkc182,hkc183);
}

function getStandardFail(response){
	odin.showErrorMessage(response);
}

//简易查询条件
function filterChange(){
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;
	var eab030=document.all.eab030.value;
	var filter="";
	if(aab301!=null&&aab301!=""){
		filter=" and hkc1.aab301='"+aab301+"'";
	}
	if(eab009!=null&&eab009!=""){
		filter=filter+" and hkc1.eab009='"+eab009+"'";
	}
	if(eab030!=null&&eab030!=""){
		filter=filter+" and hkc1.eab030='"+eab030+"'";
	}
	document.all.filter.value=filter;
}

//复选框值处理
function checkFlag(){
	var nFlag=document.all.nFlag.checked;
	if(nFlag){
		Flag="1";
	}else{
		Flag="0";
	}
}

/**
 * 查询计算人员
 */
function queryList(hkc182,hkc183){
	var aab301=document.all.aab301.value;
	var eab009=document.all.eab009.value;
	var eab030=document.all.eab030.value;
	var hkc179flag=document.all.hkc179flag.value;
	var hkc179nc="0";
	var hkc179cz="0";
	var hkc179="0";
	var hkc179count="0";
	var hkc010flag=document.all.hkc010flag.value;
	var filter="";
	var filterSql="";
	if(hkc179flag=="0"){
		hkc179nc="(select count(1) from hkc2 where hkc029='13' and hkc073='1' and hkc001=hkc1.hkc001 and (hkc305='1' or hkc305 is null))";
		hkc179cz="(select count(1) from hkc2 where hkc029='13' and hkc073='2' and hkc001=hkc1.hkc001 and (hkc305='1' or hkc305 is null))";
		hkc179="nvl(hkc1.hkc179,0)";
		hkc179count="(sum(nvl(hkc1.hkc179,0)))";
	}
	if(aab301!=null&&aab301!=""){
		filter=filter+" and hkc1.aab301='"+aab301+"'";
	}
	if(eab009!=null&&eab009!=""){
		filter=filter+" and hkc1.eab009='"+eab009+"'";
	}
	if(eab030!=null&&eab030!=""){
		filter=filter+" and hkc1.eab030='"+eab030+"'";
	}

	var s1="decode(hkc1.aab301,'330411',case when hkc1.hkc012 = '2' then case  when ("+hkc183+"- hkc3.hkc095) < 60 then 60 * " +
			"(hkc1.hkc176 - hkc1.hkc179) + hkc1.hkc179 * 60  else ("+hkc183+" - hkc3.hkc095) * " +
			"(hkc1.hkc176 - hkc1.hkc179 ) + hkc1.hkc179 * 60 end when hkc012 = '1' then " +
			"case when ("+hkc182+" - hkc3.hkc095) < 60 then 60* (hkc1.hkc176 - hkc1.hkc179 ) + hkc1.hkc179 * 60  " +
			" else ("+hkc182+" - hkc3.hkc095) * (hkc1.hkc176 - hkc1.hkc179) + hkc1.hkc179 * 60  " +
			" end end , case when ("+hkc183+" - hkc3.hkc095) < 60 then 60 * (hkc1.hkc176 - hkc1.hkc179 ) " +
			"+ hkc1.hkc179 * 60 else ("+hkc183+" - hkc3.hkc095) * (hkc1.hkc176 - hkc1.hkc179) + " +
			"hkc1.hkc179 * 60 end)" ;//农村低保 秀洲区分低保a低保b，a全额  孤儿按 每人60算
	var s2="case when ("+hkc182+" - hkc3.hkc095) < 60 then 60 * (hkc1.hkc176 - hkc1.hkc179) + hkc1.hkc179 * 60 " +
			"else ("+hkc182+" - hkc3.hkc095) * (hkc1.hkc176 - hkc1.hkc179) + hkc1.hkc179 * 60 " +
			" end";//城镇低保
	//var s3="decode(hkc1.aab301,'330402','0','330403',decode(hkc1.hkc007,'0','0',"+hkc183+"*(hkc3.hkc097)),'330411',"+hkc183+"*(hkc3.hkc097))";//农村边缘户
	//var s4="decode(hkc1.aab301,'330402','0','330403',decode(hkc1.hkc007,'0','0',"+hkc182+"*(hkc3.hkc097)),'330411',"+hkc182+"*(hkc3.hkc097))";//城镇边缘户
	var s3 = "0";
	var s4 = "0";
	var s5 = "("+hkc183+"-hkc1.hkc183) * hkc1.hkc176 + hkc1.hkc077";//农村支出型
	var s6 = "("+hkc182+"-hkc1.hkc182) * hkc1.hkc176 + hkc1.hkc077";//城镇支出型
	var n_money=" ceil(decode(hkc1.hkc009,'1',"+s1+",'2',"+s2+",3,"+s3+",4,"+s4+",5,"+s5+",6,"+s6+")) ";
	if(Flag=="1"){
		filterSql=filter;
		filter=filter+" and "+n_money+"<>hkc1.hkc077 ";
	}else{
		filterSql=filter;
	}
	var sql="select hkc1.aab301,hkc1.eab009,hkc1.eab030,hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.hkc009,hkc1.hkc010,hkc1.hkc014,hkc1.hkc176,"+
	        " hkc1.hkc179,hkc1.hkc180,hkc1.hkc181,hkc1.hkc077 hkc077_old,"+
	        " nvl("+n_money+",hkc1.hkc077)"+
	        " hkc077,"+
	        " hkc1.hkc182,hkc1.hkc183 "+
			" from Hkc1 ,Ac01,Ac60 ,Hkc3,hk46 " +
			" where hkc1.aac001=ac01.aac001 and hkc1.hkc001=hkc3.hkc001 and hkc1.hkc001=hk46.hkc001(+) and hkc1.aac001=ac60.aac001 and ac60.eae003 in ('80','83') and ac60.aae116='0'  and hkc1.aae100='1' and hk46.hkc506(+)='1' ";
	
	document.all.execSql.value=sql+filterSql;
//	odin.alert(document.all.execSql.value);
	sql=sql+filter;
	
	//odin.alert(sql);
	querySQLSim="select Sbp_Public.f_Get_Codeview('AAB301',hkc1.aab301) 区,Sbp_Public.f_Get_Codeview('EAB009',hkc1.eab009) 镇街道,Sbp_Public.f_Get_Codeview('EAB030',hkc1.eab030) 村社区," +
			    " ac01.aac003  姓名,ac01.aae135 身份证,Sbp_Public.f_Get_Codeview('HKC009',hkc1.hkc009) 申请类别,Sbp_Public.f_Get_Codeview('HKC010',hkc1.hkc010) 家庭类别," +
			    " hkc1.hkc014 家庭总人口,hkc1.hkc176 享受待遇人数,hkc1.hkc179 孤儿人数,hkc1.hkc180 城镇人数,hkc1.hkc181 农村人数,hkc1.hkc077 调整前待遇金额,"+
			    n_money+
			    " 调整后待遇金额,"+
				" hkc1.hkc182 原城镇低保标准,hkc1.hkc183 原农村低保标准 " +
				" from Hkc1 ,Ac01,Ac60,Hkc3,hk46" +
				" where hkc1.aac001=ac01.aac001 and hkc1.hkc001=hkc3.hkc001 and hkc1.hkc001=hk46.hkc001(+) and hkc1.aac001=ac60.aac001 and ac60.eae003 in ('80','83') and ac60.aae116='0'  and hkc1.aae100='1' and hk46.hkc506(+)='1'"+ filter;
//	odin.alert(querySQLSim);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
//	var hzssl="select " +
//				" nvl((sum(nvl(hkc1.hkc176,0))-"+hkc179count+"),0)," +
//				" nvl(sum(decode(hkc1.hkc010,'"+hkc010flag+"',(("+hkc182+" - hkc1.hkc182)*(hkc1.hkc180 + hkc1.hkc181)),"+
//				" (("+hkc182+"-hkc1.hkc182)*(hkc1.hkc180-"+hkc179cz+")+("+hkc183+"-hkc1.hkc183)*(hkc1.hkc181-"+hkc179nc+")))),0),count(*)  " +
//				" from Hkc1,ac60,ac01  " +
//				" where  1=1 and hkc1.aac001=ac01.aac001 and hkc1.aac001=ac60.aac001 and ac60.eae003 in ('80','81','83') and ac60.aae116='0' and hkc1.aae100='1' ";
		var hzssl="select sum(hkc1.hkc176),sum("+n_money+")-sum(hkc1.hkc077), count(*)"+
		" from Hkc1 ,Ac01,Ac60 ,Hkc3,hk46 " +
			" where hkc1.aac001=ac01.aac001 and hkc1.hkc001=hkc3.hkc001 and hkc1.hkc001=hk46.hkc001(+) and hkc1.aac001=ac60.aac001 and ac60.eae003 in ('80','83') and ac60.aae116='0'  and hkc1.aae100='1' and hk46.hkc506(+)='1' ";
	
		hzssl=hzssl+filter;
		//odin.alert(hzssl);
	//计算查询列表的汇总信息			
	calc(hzssl,calcSucc,null);

}

function calcSucc(response){
	if(response!=null){
		document.all.hkc014.value=response.data.hkc014;
		document.all.hkc176.value=response.data.hkc176;
		document.all.hkc077.value=response.data.hkc077;
	}
}

/**
 * 调整待遇保存
 */
function save(){
	odin.getGridJsonData("grid");
	odin.submit(CivilBatchAdjustForm,saveSucc,saveFail);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

function getEab009(){
	//odin.setSelectValue("eab009",null);
	//clearEab009();
	//odin.setSelectValue("eab030",null);
 	//clearEab030();
    var aab301=document.all.aab301.value;
    filterChange();
   	odin.loadDataForSelectStore('eab009','EAB009',aab301," aaa102 not in('102','104','106','107','203') ",true);
}

function getEab030(){
	//odin.setSelectValue("eab030","");
	//clearEab030();
	//alert(eab009);
	var eab009=document.all.eab009.value;
	filterChange();
	odin.loadDataForSelectStore('eab030','EAB030',eab009,null,true);
}

/////////清空镇/街道选项///////////
   function clearEab009()
   {
   	var store = odin.ext.getCmp("eab009_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
   /////////清空村/社区选项///////////
   function clearEab030()
   {
   	var store = odin.ext.getCmp("eab030_combo").store;
   	var count = store.getCount();
		for(i=0;i<count;i++){ 
			store.remove(store.getAt(0));
		}
   }
function expPersonInfo(){
	var grid=Ext.getCmp("grid").store;
	if(grid==null||grid.length<=0){
		alert("没有可导出的数据！");
		return false;
	}		
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}	 

//打开待遇项目框
function openBenefitQuery(){
	var eae003 = document.all.eae003.value;
	if(eae003==null || eae003==""){
		alert("请先选择【救助类别】！");
		return;
	}
	
	var eae060 = document.all.eae060.value;
	if(eae060==null||eae060==""){
		alert("请先选择【调整类型】！");
		return;
	}
	
	var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+eae003+"&eae060="+eae060,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");

	if(rs){
		document.all.aaa036.value = rs.aaa036;
		document.all.aaa037.value = rs.aaa037;
	}
	
}

function aaa036Change(){
	var eae003 = document.all.eae003.value;
	if(eae003==null || eae003==""){
		odin.alert("请先选择【救助类别】");
		return;
	}
	
	var aaa036 = document.all.aaa036.value;
	if(aaa036==null || aaa036==""){
		return;
	}
	
	var dto={};
	dto.eae003 = eae003;
	dto.aaa036 = aaa036;
	
	loadAllBenefitItem(dto,loadAllBenefitItemSucc,loadAllBenefitItemFail);
}
   
function chk_hkc182_set(){
	var hkc182=document.all.hkc182_new.value;
	var hkc183=document.all.hkc183_new.value;
	var hkc182_set=document.all.hkc182_set.value;
	var hkc183_set=document.all.hkc183_set.value;
	if(hkc182_set!=null&&hkc182_set!=""&&hkc182_set<hkc182){
		if(!confirm("城镇标准高于城镇新标！是否确定?")){
			document.all.hkc182_set.value="";
		}
	}
}

function chk_hkc183_set(){
	var hkc182=document.all.hkc182_new.value;
	var hkc183=document.all.hkc183_new.value;
	var hkc182_set=document.all.hkc182_set.value;
	var hkc183_set=document.all.hkc183_set.value;
	if(hkc183_set!=null&&hkc183_set!=""&&hkc183_set<hkc183){
		if(!confirm("农村标准高于农村新标！是否确定?")){
			document.all.hkc183_set.value="";
		}
	}
}


