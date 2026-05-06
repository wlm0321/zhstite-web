function query(){
//	alert("aaaa");
	var aac001 = document.all.aac001.value;
	var aae002 = document.all.aae002.value;
	var eab009 = document.all.eab009.value;
//	alert(eab009);
	
	if((aac001 == null || aac001 == "") && (aae002 == null || aae002 == "") && (eab009 == null || eab009 == "")){
		alert("请输入至少一个查询条件");
		return false;
	}
		
	//grid1
	 var sql=" select aa.*,bb.ifa020 from (select a.aac001,c.eab009,e.aab001,b.aab004,a.eac001,a.aac003,a.aae135,c.aae002,b.aae004 from ac01 a,ae10 b,if01 c,ac60 d,ab01 e where c.ifa009='1' and a.aac001=d.aac001 and d.aaz001=b.aaz001 and a.aac001=c.aac001 and b.aaz001=e.aaz001 And c.aae002=201405) aa left join if03 bb on aa.aac001=bb.aac001 where" ;
	 if(aac001 != null && aac001 != ""){
	 	sql = sql + " aa.aac001="+aac001;
	 }  
	 if(aae002 != null && aae002 != ""){
	 	if(aac001 != null && aac001 != ""){
		 	sql = sql + " And aa.aae002="+aae002;	
	 	}else{
	 		sql = sql + " aa.aae002="+aae002;	
	 	}
	 } 
	 if(eab009 != null && eab009 != ""){
	 	if((aac001 != null && aac001 != "") || (aae002 != null && aae002 != "")){
		 	sql = sql + " And aa.eab009="+eab009;	
	 	}else{
	 		sql = sql + " aa.eab009="+eab009;	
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

function expPersonInfo(){
	expExcel("grid1");
}

