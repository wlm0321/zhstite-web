function query(){
	var sql="";
	var gah001 = document.all.gah001.value;
 	if (gah001!=null&&gah001!="") {
		sql += " and gah001 = '" + gah001 + "'";
	}
	var gah002 = document.all.gah002.value;
	if (gah002!=null&&gah002!="") {
		sql += " and gah002 like '%" + gah002 + "%'";
	}
	var gah003 = document.all.gah003.value;
	if (gah003!=null&&gah003!="") {
		sql += " and gah003 like '%" + gah003 + "%'";
	}
   
	var querySQL=" select gah001,gah002,gah003,substr(gah004,1,150) gah004,gah005," +
			" gah006,gah007,gah008,gah009,gah010,gah011,gah012 from Gb08 where 1=1 " +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }
 
 
 

