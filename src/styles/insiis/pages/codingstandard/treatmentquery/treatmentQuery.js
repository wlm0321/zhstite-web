function query(){
	var sql="";
	var gao001 = document.all.gao001.value;
 	if (gao001!=null&&gao001!="") {
		sql += " and gao001 like '%" + gao001 + "%'";
	}
	var gao002 = document.all.gao002.value;
	if (gao002!=null&&gao002!="") {
		sql += " and gao002 like '%" + gao002 + "%'";
	}
   
	var querySQL=" select * from Gb23 where 1=1" +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 
 

