function query(){
	var sql="";
	var gam001 = document.all.gam001.value;
 	if (gam001!=null&&gam001!="") {
		sql += " and gam001 like '%" + gam001 + "%'";
	}
	var gam002 = document.all.gam002.value;
	if (gam002!=null&&gam002!="") {
		sql += " and gam002 like '%" + gam002 + "%'";
	}
   
	var querySQL=" select * from Gb21 where 1=1 " +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 
 

