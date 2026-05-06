function query(){
//	alert("aaaa");
	var data=SysParam.sysdate.format('Y');
	var aac001 = document.all.aac001.value;
	
	if((aac001 == null || aac001 == "")){
		alert("请选择人员");
		return false;
	}
		
	//grid1
	 var sql=" select * from acd8 where aac001="+aac001+" and substr(aae002,0,4)="+data+" order by aae002" ;
//	 odin.alert(sql);
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid1', params);
	
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
	query();
}

