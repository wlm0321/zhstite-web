

function query(){
	var sql="";
	var gan009 = document.all.gan009.value;
 	if (gan009!=null&&gan009!="") {
		sql += " and gan009 like '%" + gan009 + "%'";
	}
	var gan015 = document.all.gan015.value;
	if (gan015!=null&&gan015!="") {
		sql += " and gan015 like '%" + gan015 + "%'";
	}
   
	var querySQL=" select * from Gb22 where 1=1 " +sql;
	
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});

 }


