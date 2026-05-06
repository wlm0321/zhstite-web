
var fileNameSim = "医保待遇享受人员";
	var sheetNameSim ="医保待遇享受人员";
    var querySQLSim = "";
     
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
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

 function onQuery(){
		var sql="";
		var querySQL="";
	sql= "select b.aac003 aac003,b.eac001 eac001,b.aae135 aae135,b.aac004 aac004,a.aae140 aae140,a.eae020 eae020,a.akc021 akc021,"+
			"(select max(c.aaa154) from ac34  c where a.aac001 =c.aac001 ) aaa154,a.aae030 aae030,a.aae031 aae031 from kc51 a,ac01 b where a.aac001 =b.aac001 and a.aae100='1'"
		if(document.all.eae0201.value.replace(/(-)/g,"").length>0){
				if(document.all.eae0201.value=='42'){
				querySQL=querySQL+" and a.eae020 in('20','24','29') and a.akc021<>'31' ";
					}else if(document.all.eae0201.value=='43'){
	 						querySQL=querySQL+" and a.eae020 in('20','24','29')   ";
	 						}else if(document.all.eae0201.value=='22'){
		 							querySQL=querySQL+" and a.eae020 in('20','24') and a.akc021<>'31' ";
									}else if(document.all.eae0201.value=='33'){
	 										querySQL=querySQL+" and a.eae020 in('20','24')   ";
											}else if(document.all.eae0201.value!='31'){
	 												querySQL=querySQL+" and a.eae020='"+document.all.eae0201.value+"'";
													}else{
														querySQL=querySQL+" and a.akc021 =31";	
															}	
														} 
		if(document.all.XIN021.value){
			querySQL=querySQL+ " and a.akc021 = '"  + document.all.XIN021.value+"'";
		}
					if(document.all.aaa154.value){
				querySQL= querySQL+" and a.aac001 in(select aac001 from ac34 where aaa154 = '"+document.all.aaa154.value+"')";
			}
			if(document.all.xsdysj.value.toString().replace(/(-)/g,"")){
				querySQL= querySQL+ "and "+ document.all.xsdysj.value.toString().replace(/(-)/g,"")+" between a.aae030 and a.aae031 "
			}
			
querySQLSim="select b.aac003 姓名,b.eac001 社保编码, b.aae135 身份证号码,sbp_public.f_Get_Codeview('AAC004',b.aac004) 性别, sbp_public.f_Get_Codeview('AAE140',a.aae140) 险种,"+
       "sbp_public.f_Get_Codeview('EAE020',a.eae020) 医保小险种, sbp_public.f_Get_Codeview('AKC021',a.akc021) 待遇类别,"+
       "sbp_public.f_Get_Codeview('AAA154',(select max(c.aaa154) from ac34 c where a.aac001 = c.aac001)) 劳模类别,"+
       "a.aae030 开始时间,a.aae031 结束时间 from kc51 a, ac01 b where a.aac001 = b.aac001  and a.aae100 = '1'" +querySQL;



		 	  var params = {};
	        params.querySQL = sql + querySQL ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
		
	}


	  	function expPersonInfo(){
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	
	

