function query(){
//	alert("aaaa");
	var aac001 = document.all.aac001.value;
	var aae002 = document.all.aae002.value;
	var aae011 = document.all.aae011.value;
	
	if((aac001 == null || aac001 == "") && (aae002 == null || aae002 == "") && (aae011 == null || aae011 == "")){
		alert("请输入至少一个查询条件");
		return false;
	}
		
	//grid1
	 var sql=" Select aac001," +
	 		"aae002," +
	 		"aae121," +
	 		"case aae122 when 'EAB009' then (select aaa103 from aa10 where aaa100='EAB009' and aaa102=aae123) when 'EAB030' then (select aaa103 from aa10 where aaa100='EAB030' and aaa102=aae123)  else a.aae123 end aae123," +
	 		"case aae122 when 'EAB009' then (select aaa103 from aa10 where aaa100='EAB009' and aaa102=aae124) when 'EAB030' then (select aaa103 from aa10 where aaa100='EAB030' and aaa102=aae124)  else a.aae124 end aae124," +
	 		"ifa014," +
	 		"aae011," +
	 		"aae036 " +
	 		"from if04 a " +
	 		"where" ;
	 if(aac001 != null && aac001 != ""){
	 	sql = sql + " a.aac001="+aac001;
	 }  
	 if(aae002 != null && aae002 != ""){
	 	if(aac001 != null && aac001 != ""){
	 		sql = sql + " And a.aae002="+aae002;
	 	}else{
	    	sql = sql + " a.aae002="+aae002;	
	 	}
	 } 
	 if(aae011 != null && aae011 != ""){
	 	if((aac001 != null && aac001 != "") || (aae002 != null && aae002 != "")){
	 		sql = sql + " And a.aae011='"+aae002+"'";
	 	}else{
	 		sql = sql + " a.aae011='"+aae002+"'";
	 	}
	 } 
//	 odin.alert(sql);
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid1', params);
	
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
}

