function doQuery(){
	var aae001;
	var aaz001;
	
	if(document.all.aae001.value==null || document.all.aae001.value==""){
		odin.alert("请输入年度！");
	}

	aae001=document.all.aae001.value;

	var querySQL = "Select a.Aaz001, b.Aab001, c.Aab004, a.aae001, a.Eib001, " +
			" a.Eic009, a.Eac046, a.Eib002, a.Aae133, a.Aae136,a.aae013, " +
			" e.operatorname aae011, d.Aae036 From Lca6 a, Ab01 b, Ae10 c, Aa50 d, Sysuser e " +
			" Where a.Aaz001 = b.Aaz001  And a.Aaz001 = c.Aaz001 And d.Aae011 = e.Username " +
			" And a.Aaz308 = d.Aaz308 " + " and a.aae001="+aae001;
			
	aaz001=document.all.aaz001.value;
	if(document.all.aaz001.value!=null && document.all.aaz001.value!=""){
		querySQL = querySQL + " and a.aaz001="+aaz001;
	}
	var params = {};
    	//odin.alert(querySQL);
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('list', params);
}

	
function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}

