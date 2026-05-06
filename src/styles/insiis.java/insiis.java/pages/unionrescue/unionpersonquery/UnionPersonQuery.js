
var fileNameSim = "工会互助人员信息列";
var sheetNameSim ="工会互助人员信息列";
var querySQLSim = "";
    
function aae001Change(){
	var aae001 = document.all.aae001.value;
	if(aae001.length != 4){
		odin.alert("请输入正确格式的年度！例如：2021"); 
		document.all.aae001.value = "";
		return;
    }
}

function query(){
	var sql="";
	var eac001 = document.all.eac001.value;
 	if (eac001!=null&&eac001!="") {
		sql += " and b.eac001='" + eac001 + "'";
	}
	var aac003 = document.all.aac003.value;
	if (aac003!=null&&aac003!="") {
		sql += " and a.aac003='" + aac003 + "'";
	}
	var aae135 = document.all.aae135.value;
	if (aae135!=null&&aae135!="") {
		sql += " and a.aae135='" + aae135 + "'";
	}
	var aab301 = document.all.aab301.value;
	if (aab301!=null&&aab301!="") {
		sql += " and a.aab301='" + aab301 + "'";
	}
	var aab004 = document.all.aab004.value;
	if (aab004!=null&&aab004!="") {
		sql += " and a.aab004='" + aab004 + "'";
	}
	var eac184 = document.all.eac184.value;
	if (eac184!=null&&eac184!="") {
		sql += " and a.eac184='" + eac184 + "'";
	}
	var aae001 = document.all.aae001.value;
	if (aae001!=null&&aae001!="") {
		sql += " and a.aae001=" + aae001;
	}
   
	var querySQL=" select a.aaz308,a.aac001,a.aab301,a.aac003,a.aae135,a.aab004,a.aae001,a.eac184,a.aae013 " +
				" from Kc84 a,Ac01 b where a.aac001=b.aac001 and aae100='1' "+sql+" order by a.aae001,a.aab301,a.aab004 ";
	
	querySQLSim = " Select sbp_public.f_Get_Codeview('AAB301', a.aab301) 所属区,a.Aac003 姓名,a.Aae135 身份证号, " +
			 " a.aab004 工作单位,a.aae001 年度,sbp_public.f_Get_Codeview('EAC184', a.EAC184) 特殊人员标识,a.aae013 备注 " +
        	 " From Kc84 a,Ac01 b " +
       		 " Where a.aac001=b.aac001 and a.Aae100 = '1' "+sql+" order by a.aae001,a.aab301,a.aab004 ";
	
		odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 function expExcelData(){
 	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
 }
 


