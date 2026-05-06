function query(){
	var sql="";
	var gaq009 = document.all.gaq009.value;
 	if (gaq009!=null&&gaq009!="") {
		sql += " and gaq009 like '%" + gaq009 + "%'";
	}
	var gaq010 = document.all.gaq010.value;
	if (gaq010!=null&&gaq010!="") {
		sql += " and gaq010 like '%" + gaq010 + "%'";
	}
   
	var querySQL=" select * from Gb25 where 1=1 " +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 
 

