var arrayStore = new Array(); 
var fileNameSim = "待遇调整信息导出";
var sheetNameSim ="待遇调整信息导出";
var querySQLSim = "";

/**
 * 查询
 */
function query(){
	var eae031=document.all.eae031.value;
	var filter=document.all.filter.value;
	if(eae031!=null&&eae031!=""){
		filter=filter+" and "+eae031;
	}
	queryList(filter);	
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



/**
 * 打开条件设定，设定好条件直接查询
 */
function openSetFilter(){
	var filter=document.all.filter.value;
	var eae003=document.all.eae003.value;
	if(eae003==null||eae003==""){
		alert("请先选择【救助类别】！");
		return false;
	}
	var rs=window.showModalDialog(contextPath+"/pages/civilmgmt/batchadjust/SetFilter.jsp?eae003="+eae003,arrayStore,"help:no;status:no;dialogWidth:48;dialogHeight:33");
	
		//alert(rs);
	if(rs!=null){
		
		//if(rs.eae031!=null&&rs.eae031!=""){
		//	filter=filter+" and "+rs.eae031;
		//}
		//alert(document.all.eae031.value);
		document.all.eae031.value=rs.eae031;
		//alert(document.all.eae031.value);
		//queryList(filter);
		arrayStore = rs.listData;
		
		var oweStore=Ext.getCmp("list1").store;
  		var listData=new Array(arrayStore.length);	
  		for(i=0;i<arrayStore.length;i++){
            listData[i] = new Ext.data.Record({});
            listData[i].data.lbrackrt=arrayStore[i].data.lbrackrt;
	  		listData[i].data.field=arrayStore[i].data.field;
	  		listData[i].data.operator=arrayStore[i].data.operator;
	  		listData[i].data.value=arrayStore[i].data.value;
	  		listData[i].data.values=arrayStore[i].data.values;
	  		listData[i].data.rbracket=arrayStore[i].data.rbracket;
	  		listData[i].data.logic=arrayStore[i].data.logic;	
	  		listData[i].data.aaa100=arrayStore[i].data.aaa100;	
        }
      
		oweStore.removeAll();
  		oweStore.add(listData);	
	}
	
}

/**
 * 查询计算人员
 */
function queryList(filter){
	var eae030=document.all.eae030.value;
	var eae003=document.all.eae003.value;
	if(eae030==null||eae030==""){
		alert("请先输入调整值！");
		return;
	}
	if(eae003==null||eae003==""){
		alert("请先选择救助类别！");
		return;
	}
	var aae041=document.all.aae041.value;
	var aae042=document.all.aae042.value;
	var sql="select hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.eab009,hkc1.eab030,hkc1.hkc009,hkc1.hkc014,hkc1.hkc176,"+
	        aae041+" aae041 ,"+aae042+" aae042, Sbp_MZ.f_calc("+aae041+","+aae042+",ac60.eae007) eac062,"+
	        " Sbp_MZ.f_calc("+aae041+","+aae042+",ac60.eae007)*hkc1.hkc176*"+eae030+" hkc077 "+
			" from Hkc1 ,Ac01,Ac60  " +
			" where hkc1.aac001=ac01.aac001 and hkc1.aac001=ac60.aac001 and ac60.eae003="+eae003+" and ac60.aae116='0'  and hkc1.aae100='1' ";
		
	sql=sql+filter;
	//alert(sql);
	
	querySQLSim="select ac01.aac003  姓名,ac01.aae135 身份证,Sbp_Public.f_Get_Codeview('EAB009',hkc1.eab009) 镇街道," +
			    " Sbp_Public.f_Get_Codeview('EAB030',hkc1.eab030) 村社区,Sbp_Public.f_Get_Codeview('HKC009',hkc1.hkc009) 申请类别," +
			    " hkc1.hkc014 家庭总人口,hkc1.hkc176 享受待遇人数,"+aae041+" 开始年月,"+aae042+" 终止年月 ," +
			    " Sbp_MZ.f_calc("+aae041+","+aae042+",ac60.eae007) 补发年月," +
				" Sbp_MZ.f_calc("+aae041+","+aae042+",ac60.eae007)*hkc1.hkc176*"+eae030+" 发放金额 " +
				" from Hkc1 ,Ac01,Ac60" +
				" where hkc1.aac001=ac01.aac001 and hkc1.aac001=ac60.aac001 and ac60.eae003="+eae003+" and ac60.aae116='0'  and hkc1.aae100='1' "+ filter;
	//alert(sql);
	//document.all.ssd.innerHTML=querySQLSim;
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
	
	var hzssl="select " +
				" nvl(sum(nvl(hkc1.hkc176,0)),0)," +
				" nvl(sum(nvl((Sbp_MZ.f_calc("+aae041+","+aae042+",ac60.eae007)*hkc1.hkc176*"+eae030+"),0)),0),count(*)  " +
				" from Hkc1,ac60,ac01  " +
				" where  1=1 and hkc1.aac001=ac01.aac001 and hkc1.aac001=ac60.aac001 and ac60.eae003="+eae003+" and ac60.aae116='0' and hkc1.aae100='1' ";
		hzssl=hzssl+filter;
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
	var eae031=document.all.eae031.value;
	var filter=document.all.filter.value;
	if(eae031!=null&&eae031!=""){
		filter=filter+" and "+eae031;
	}
	document.all.filter.value=filter;
	odin.submit(BatchAdjustForm,saveSucc,saveFail);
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
   


