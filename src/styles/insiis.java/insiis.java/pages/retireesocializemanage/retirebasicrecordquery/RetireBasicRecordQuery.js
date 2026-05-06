function clear(){
	odin.reset();
}
function query(){
	var aac001 = document.all.aac001.value;
	var eab009 = document.all.eab009.value;
	var aae116 = document.all.aae116.value;
	if((aac001 == null || aac001 == "") && (eab009 == null || eab009 == "") && (aae116 == null || aae116 == "")){
		alert("请输入至少一个查询条件");
		return false;
	}
	
	
	//grid1
	 var sql=" Select tt.aac001 aac001,ttt.aae004 aae004,tttt.aab001 aab001,ttt.aab004 aab004,tt.eac001 eac001,tt.aac003 aac003,tt.aae135 aae135 from Ac60 t,ac01 tt,ae10 ttt,ab01 tttt Where t.aaz001=tttt.aaz001 And t.aac001=tt.aac001 And t.aaz001=ttt.aaz001 " ;
	 if(aac001 != null && aac001 != ""){
	 	sql = sql + " And t.aac001="+aac001;
	 }  
	 if(eab009 != null && eab009 != ""){
	 	sql = sql + " And t.aac001 In (Select aac001 From if01 Where eab009="+eab009+") ";
	 } 
	 if(aae116 != null && aae116 != ""){
	 	sql = sql + " And t.aae116="+aae116;
	 }   
	 sql = sql +" and t.eae003 in ('10','11','13','16') and t.eae003 not in (select b.eae003 from Acd7 b where b.aac001=t.aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
//	 odin.alert(sql);
	 var params = {};
	 params.querySQL = sql;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid1', params);
	
	
//	 <odin:gridDataCol name="aac001"/>
//		  <odin:gridDataCol name="ifa001"/>
//		  <odin:gridDataCol name="ifa002"/>
//		  <odin:gridDataCol name="ifa003"/>
//		  <odin:gridDataCol name="aae006"/>
//		  <odin:gridDataCol name="aae007"/>
//		  <odin:gridDataCol name="aae005"/>
//		  <odin:gridDataCol name="eab009"/>
//		  <odin:gridDataCol name="eab030"/>
//		  <odin:gridDataCol name="ifa005"/>
//		  <odin:gridDataCol name="ifa006"/>
//		  <odin:gridDataCol name="ifa007"/>
//		  <odin:gridDataCol name="ifa008" isLast="true"/>
	
	//grid2
	var sql1="Select tt.aac001 aac001,ttt.aac003 aac003,ttt.aae135 aae135,tt.ifa001 ifa001,tt.ifa002 ifa002,tt.ifa003 ifa003,tt.aae006 aae006,tt.aae007 aae007,tt.aae005 aae005,tt.eab009 eab009,tt.eab030 eab030,tt.ifa005 ifa005,tt.ifa006 ifa006,tt.ifa007 ifa007,tt.ifa008 ifa008 from Ac60 t,if01 tt,ac01 ttt Where t.aac001=ttt.aac001 and t.aac001=tt.aac001 ";
		if(aac001 != null && aac001 != ""){
	 	sql1 = sql1 + "And t.aac001="+aac001;
	 }  
	 if(eab009 != null && eab009 != ""){
	 	sql1 = sql1 + " And t.aac001 In (Select aac001 From if01 Where eab009="+eab009+") ";
	 } 
	 if(aae116 != null && aae116 != ""){
	 	sql1 = sql1 + " And t.aae116="+aae116;
	 }   
	 sql1 = sql1+" and t.eae003 in ('10','11','13','16') and t.eae003 not in (select b.eae003 from Acd7 b where b.aac001=t.aac001 and b.eae003='10' and b.eac059='1003' and b.eac060='100305')";
//	 odin.alert(sql1);
	 var params = {};
	 params.querySQL = sql1;
	 params.sqlType = "SQL";
	 odin.loadPageGridWithQueryParams('grid2', params);
}

function getPersonnelPropertys(record){
	document.all.aac001.value = record.aac001;
}

