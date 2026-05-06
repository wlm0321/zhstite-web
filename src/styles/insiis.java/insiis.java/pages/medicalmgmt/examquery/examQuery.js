

var aac001;
var fileNameSim = "导出全部体检记录";
var sheetNameSim = "导出全部体检记录";
var querySQLSim = "";
	
function getPersonnelPropertys(response){
	aac001=response.aac001;
	if(aac001_old==null||aac001_old==""){
		aac001_old=aac001;
	}
	var eac001=response.eac001; 
	if(aac001!=""&&eac001!=""){
		getPersonnelProperty(aac001,getPersonnelPropertySuccess,null);
		getRescueObject(aac001,getResccueObjectSucc);      
	}
}

function getResccueObjectSucc(response){
	if(response.data!=null){
	odin.setSelectValue("hkc326",response.data.hkc326);
	odin.setSelectValue("hkc327",response.data.hkc327);
	}
}

function getPersonnelPropertySuccess(response){ 
	odin.setSelectValue('akc021_str',response.data.akc021);
	odin.setSelectValue('aaa154',response.data.aaa154);
	odin.setSelectValue('eac145',response.data.eac145) ;
  	odin.setSelectValue('eac125',response.data.eac125) ;
  	odin.setSelectValue('eac146',response.data.eac146) ;
  	odin.setSelectValue('eac147',response.data.eac147) ;
  	odin.setSelectValue('eac148',response.data.eac148) ;
  	odin.setSelectValue('aac019',response.data.aac019) ;
  	document.all.eac065.value=response.data.eac065;
	odin.setSelectValue('aaa152',response.data.aaa152) ;
	document.all.aac022.value=response.data.aac022;
	odin.setSelectValue('eac144',response.data.eac144) ;
	odin.setSelectValue('eac075',response.data.eac075) ;
	odin.setSelectValue('eac089',response.data.eac089) ;
	odin.setSelectValue('eac077',response.data.eac077) ;
	odin.setSelectValue('eac078',response.data.eac078) ;
	odin.setSelectValue('aac085',response.data.aac085);
	
	var time11=response.data.aac054.toString();
	if(time11!=''&&time11!=null){
		document.all.aac054_str.value=time11.substring(0,4)+"-"+time11.substring(4,6);
	}else{
		document.all.aac054_str.value="";
	}
	getPersonnelBasicInfo(aac001,getPersonnelBasicInfoSuccess,null);        
}

function getPersonnelBasicInfoSuccess(response){
	document.all.aae135.value=response.data.aae135;
	document.all.aac003.value=response.data.aac003;
	odin.setSelectValue('aaa029',response.data.aaa029);
	odin.setSelectValue('aac004',response.data.aac004);
	
	//出生日期
	var date0=response.data.aac006;
	var date1=Date.parseDate(date0,'Ymd');
	var birthdata=date1.format('Y-m-d');
	if(birthdata==""){
   		document.all.aac006_str.value="";
	}else{
		document.all.aac006_str.value=birthdata;
	}
	odin.setSelectValue('aac005',response.data.aac005);
	odin.setSelectValue('aac009',response.data.aac009);
	document.all.aac010.value=response.data.aac010;
	odin.setSelectValue('aac011',response.data.aac011);
	
	//参加工作日期
	var date3=response.data.aac007;
	if(date3==""){
		document.all.aac007_str.value="";
	}else{
	    document.all.aac007_str.value=date3.substr(0,4)+"-"+date3.substr(4,2)+"-"+date3.substr(6,2);
	}
	odin.setSelectValue('aab301',response.data.aab301);
	odin.setSelectValue('aac012',response.data.aac012);
	odin.setSelectValue('eab009',response.data.eab009);
	odin.setSelectValue('eab030',response.data.eab030);
	odin.setSelectValue('aae147',response.data.aae147);
	odin.setSelectValue('aac014',response.data.aac014);
	odin.setSelectValue('aac015',response.data.aac015);
	odin.setSelectValue('aac020',response.data.aac020);
	odin.setSelectValue('aac017',response.data.aac017);
	document.all.aab401.value=response.data.aab401;
	var aae005=response.data.aae005;
	document.all.aae005_1.value=aae005.toString().substring(0,4);
	document.all.aae005_2.value=aae005.toString().substring(4,13);
	document.all.eac101.value=response.data.eac101;
	document.all.aae007.value=response.data.aae007;
	document.all.aae159.value=response.data.aae159;
	document.all.aae006.value=response.data.aae006;
	document.all.aae013.value=response.data.aae013; 
	document.all.eac149.value=response.data.eac149;
	document.all.aac001_old.value=aac001; 
	odin.setSelectValue('akc058',response.data.akc058);
}

Ext.onReady(function(){
	 var sysTime = SysParam.sysdate;
	 var year = sysTime.format('Y');
});

function getMedicalAccountInfoByCondition(){
	if(aac001!=null&&aac001!=""){
		Ext.getCmp("kc77").store.removeAll();
	  	getPageInfo();
	}
}
        
function getPageInfo(){
		
	var ake010end = document.all.ake010end.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var ake010beg = document.all.ake010beg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
    var aae001 = document.all.aae001.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aae140 = document.all.aae140.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
	var aka077 = document.all.aka0771.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "");
 	var sql="";
 	var sql1="";
 	var sql3;
  	var sql2 = " select a.aka077,a.aae140,c.aae044,c.akb020,a.akc194, " +
  			" a.ake007,a.aae052,a.aae019,a.akc190,a.aae001,a.aae013,a.aae011,a.aaz216,a.aaz285 " +
			" from kc77 a,kb01 c where a.aaz107=c.aaz107 ";
	if(aac001!=null&&aac001!=""&&aac001!='null'){
		sql =sql+ " and a.aac001 ="+aac001;
 	} 
 	if(ake010beg.length>1){
 		sql =sql+ " and a.ake010>="+ake010beg;
 	} 
	if(ake010end.length>1){
		sql =sql+ " and a.ake010 <= "+ake010end;
	}
 	if(aae140!=null&&aae140!=""){
 		sql= sql +" and a.aae140 ='"+aae140+"'";
 	}
 	if(aae001!=null&&aae001!=""){
		sql =sql+ " and a.aae001 ="+aae001;
 	} 
 	if(aka077!=null&&aka077!=""){
 		sql= sql +" and a.aka077 ='"+aka077+"'";
 	}
	sql1="select '合计：' aka077,null aae140,null aae044,null akb020,null akc194,null ake007,null aae052, " +
		" sum(aae019) aae019,null akc190,null aae001,null aae013,null aae011,null aaz216,null aaz285 " +
		" from ("+sql2+sql+") " +
		" union all " + sql2+sql+
		" order by akc194 desc,ake007 desc ";
	DCML=
		"select sbp_public.f_Get_Codeview('AKA077',a.aka077)		退费标志," +
		" b.eac001		社保编号 ," + 
		" b.aac003		姓名," + 
		" b.aae135   	身份证号," + 
		" c.aae044		体检医院," + 
		" c.akb020       医院编码," + 
		" a.akc194       结算时间," + 
		" a.ake007       体检日期," + 
		" sbp_public.f_Get_Codeview('AAE052',a.aae052)		体检标准," + 
		" a.aae019		体检费用," + 
		" a.akc190       体检号," + 
		" a.aae001		体检年度," + 
		" a.aae013       备注,"+
		" a.aae011		经办人," + 
		" a.aaz216		结算流水号," + 
		" a.aaz285		原结算流水号 " + 
		" from kc77 a,ac01 b,kb01 c where a.aac001=b.aac001 and a.aaz107=c.aaz107 " +sql +" order by a.akc194 desc,ake007 desc ";
 	var params = {};
	params.querySQL = sql1;
	params.sqlType = "SQL";
 	odin.loadPageGridWithQueryParams('kc77', params);
}

///////////////////////时间控制////////////////////////////////
function changeAae010beg(obj){
	var ake010beg=document.all.ake010beg.value;
	if(ake010beg!=""&&controlDate(obj,ake010beg.length)==false){
		document.all.ake010beg.value="";
		return false;
	}  	
}	
      ///////////////////////时间控制////////////////////////////////
function changeAae010end(obj){
	var ake010end=document.all.ake010end.value;
  	if(ake010end!=""&&controlDate(obj,ake010end.length)==false){
		document.all.ake010end.value="";
  		return false;
  	}
}

 ////////////////////tab触发事件///////////////////////////
    var tab=null;
    function change(tabPanel,newTab,currentTab){
    	if(newTab.getId()=="tab1"){
        	tab="tab1";
        }
        if(newTab.getId()=="tab2"){
        	tab="tab2";
        	if(aac001!=""&&aac001!=null){
        	   Ext.getCmp("kc74").store.removeAll();
        	   
        	   var sql="";
	  		   sql = " select a.aac001,a.aae001,a.aab301,a.eab009,a.aae140,a.aae040,a.aae050,a.aae053,a.aae054,a.aae055,a.aae013 " +
			  		" from kc74 a where a.aae100='1' and a.aac001="+aac001;
        	   var params = {};
		 	   params.querySQL = sql;
		 	   params.sqlType = "SQL";
			   odin.loadPageGridWithQueryParams('kc74', params);
        	}
        }
        if(newTab.getId()=="tab3"){//体检账户
            tab="tab3";
        	if(aac001!=""&&aac001!=null){
        		var date=SysParam.sysdate;
			    var ym=date.format('Ym');
			    var sql=" select aae001 from aa11 where Aae041<="+ym+" and Aae042>="+ym;
		        var params = {};
		        params.querySQL = sql;
		        params.sqlType = "SQL";
		        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		        var data = odin.ext.decode(req.responseText).data.data;  
		        var aae001 =data[0].aae001;
		        
		        var sql1=" select sum(ekb028-ekb030) zhye from kc75 where aac001="+aac001+" and aae100='1' and Aae001="+aae001;
		        var params1 = {};
		        params1.querySQL = sql1;
		        params1.sqlType = "SQL";
		        var req1 = odin.commonQuery(params1,odin.ajaxSuccessFunc,null,false,false);
		        var data1 = odin.ext.decode(req1.responseText).data.data;
		        if(data1!=null){
		        	document.getElementById("citymoney").innerText = odin.round((data1[0].zhye),2);
		        } else {
		        	document.getElementById("citymoney").innerText = odin.round(0.00,2);
		        }
        		iframe.location.href=contextPath+"/pages/medicalmgmt/examquery/examAccountQuery.jsp?aac001="+aac001+"";
        	}else{
        		iframe.location.href=contextPath+"/pages/medicalmgmt/examquery/examAccountQuery.jsp?";
        	}
        }
        if(newTab.getId()=="tab4"){
        	Ext.getCmp("kc77").store.removeAll();
            tab="tab4";
            if(aac001!=""&&aac001!=null){
            	getPageInfo();
            }
        }
	}
	
	function query(){}
	function clear(){
		document.all.ekc099111.value = "";
	  	document.all.eac003.value = "";
	  	document.all.ekc094.value = "";
	  	document.all.akc200111.value = "";
	  	document.all.ekc097.value = "";
	  	document.all.ekc098.value = "";
	  	document.all.ekc100.value = "";
	  	document.all.ekc101.value = "";
	  	document.all.ekc102.value = "";
	  	document.all.ekc105111.value = "";
	  	document.all.ekc103.value = "";
	  	document.all.ekc104.value = "";
	  	document.all.ekc200.value = "";
	  	document.all.ekc201.value = "";
	  	document.all.ekc202.value = "";
	  	document.all.ekc203.value = "";
	  	document.all.ekc204.value = "";
	  	document.all.ekc095.value = "";
	  	document.all.ake092.value = "";
	  	document.all.ekb001.value = "";
	  	document.all.ekb002.value = "";
	  	document.all.ekb005.value = "";
	  	document.all.ekb003.value = "";
	  	document.all.ekb004.value = "";
	  	document.all.ekc096.value = "";
	}
	function compute(){}
	function save(){}
	
function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	fileNameSim = document.all.eac001.value+document.all.aac003.value+"导出全部体检记录";
	sheetNameSim =document.all.eac001.value+document.all.aac003.value+ "导出全部体检记录";
	querySQLSim=  DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}

function copyAaz216(value, cellmeta, record, rowIndex, columnIndex, store){
	var row= rowIndex;
	var aaz216=record.data.aaz216;
	var jslsh =aaz216;
	if(aaz216==null){
		jslsh="";
	}
    return	"<a href='javascript:showAaz216("+aaz216+")'>"+jslsh+"</a>";
	
}
function showAaz216(aaz216){
	odin.alert(aaz216);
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

