	var flag1 = true;
	var flag2 = true;
	
	var fileNameSim = "";
	var sheetNameSim = "";
	var querySQLSim = "";

function queryOrg(){
	var eab009 = document.all.eab009.value;
	getOrg(eab009, getSucc, null);
}

//获取单位ID和单位名称
function getSucc(response){
	if(response.data != null && response.data != ""){
		odin.reSetSelectData('aaz001',response.data);
	}	
}

function queryBasic(){
	var aaz001 = document.all.aaz001.value;
	document.all.aaz001_all.value = aaz001;
	flag1 = true;
	flag2 = true;
	getOrgBasic(aaz001, getOrgSucc, null);
}

function getOrgSucc(response){
	document.all.eab001.value = response.data.eab001;
	document.all.aae044.value = response.data.aae044;
	document.all.aae045.value = response.data.aae045;
	document.all.aae004.value = response.data.aae004;
	document.all.aae005.value = response.data.aae005;
	document.all.aae041.value = response.data.aae041;
	getNum(document.all.aaz001.value, MDParam.param1, getNumSucc, null);
}

function getNumSucc(response){
	document.all.num1.value = response.data.num1;
	document.all.num2.value = response.data.num2;
	document.all.num3.value = response.data.num3;
	document.all.num4.value = response.data.num4;
	document.all.num5.value = response.data.num5;
	document.all.num6.value = response.data.num6;
}

	function beforeTabChange(tabPanel,newTab,currentTab){    	
        if(newTab.getId()=="tab2"){//在保人员信息
        	if(flag1){
        		var aaz001 = document.all.aaz001_all.value;
	           	if(aaz001 == null || aaz001 == ""){
    				return;
    			}
    			var aae140 = MDParam.param1;
    			//alert(aae140);
            	odin.loadPageGridWithQueryParams("grid1",{aaz001:aaz001,aae140:aae140});	
    		}	
        }
        if(newTab.getId()=="tab3"){//支付人员信息
        	if(flag2){
	        	var aaz001 = document.all.aaz001_all.value;
	           	if(aaz001 == null || aaz001 == ""){
    				return;
    			}
	           	var aae140 = MDParam.param1;
            	odin.loadPageGridWithQueryParams("grid2",{aaz001:aaz001,aae140:aae140});	
	    	}	
        }
	}
	
	function expPersonInsuInfo(){
		fileNameSim = "在职人员";
		sheetNameSim = "在职人员";
		querySQLSim = "select ac01.eac001 社保编码,ac01.aae135 身份证,ac01.aac003 姓名," +
				"sbp_public.f_Get_Codeview('AAC004',ac01.aac004) 性别,ac01.aac006 出生日期,ac02.aae041 参保时间," +
				"(select aa05.aaa041 from Aa05 aa05 where aa05.aaz289=ac20.aaz289 and aa05.aae100='1') 缴费档次 " +
				"from Ac01 ac01, Ac02 ac02, Ac20 ac20 " +
				"where ac01.aac001=ac02.aac001 and ac02.aaz159=ac20.aaz159 " +
				"and ac02.aae140=ac20.aae140 and ac02.aac008='1' and ac02.eac070='0' " +
				"and ac02.aae140='" + MDParam.param1 + "' and ac20.aaz001=" + document.all.aaz001_all.value + " order by ac02.aaz308";			
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function expPersonRetireInfo(){
		fileNameSim = "退休人员";
		sheetNameSim = "退休人员";
		querySQLSim = "select ac01.eac001 社保编码,ac01.aae135 身份证,ac01.aac003 姓名,sbp_public.f_Get_Codeview('AAC004',ac01.aac004) 性别," +
				"ac01.aac006 出生日期,ac02.aae041 参保时间,(select aa05.aaa041 from Aa05 aa05 where aa05.aaz289=ac20.aaz289 and aa05.aae100='1') 缴费档次 " +
				"from Ac01 ac01, Ac02 ac02, Ac20 ac20, Ac60 ac60 " +
				"where ac01.aac001=ac02.aac001 and ac02.aaz159=ac20.aaz159 " +
				"and ac02.aae140=ac20.aae140 and ac02.aac008='1' and ac02.eac070='2' " +
				"and ac02.aae140=ac60.eae003 and ac20.aaz001=ac60.aaz001 " +
				"and ac02.aac001=ac60.aac001 and ac60.aae116='0' and ac60.eae003='"
				+ MDParam.param1 + "' and ac60.aaz001=" + document.all.aaz001_all.value + " order by ac02.aaz308";
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}

