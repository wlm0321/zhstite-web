function query(){
	var sql="";
	var gap010 = document.all.gap010.value;
 	if (gap010!=null&&gap010!="") {
		sql += " and gap010 like '%" + gap010 + "%'";
	}
	var gap011 = document.all.gap011.value;
	if (gap011!=null&&gap011!="") {
		sql += " and gap011 like '%" + gap011 + "%'";
	}
   
	var querySQL=" select * from Gb24 where 1=1 " +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 
 

