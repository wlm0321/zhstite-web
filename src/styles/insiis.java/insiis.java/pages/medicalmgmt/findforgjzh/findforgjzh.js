
 function onQuery(){
  	var aae135 = document.all.aae13501.value;
  	var yxbz = document.all.yxbz.value;
  	
	var sql = "select a.aac003 aac003, a.eac001 eac001,a.aae135,c.aac003 aac003_1, " +
	" c.eac001 eac001_1 ,c.aae135 aae135_1,'本地' dz,b.aae100 aae100  "+ 
	" from ac01 a,kd01 b,ac01 c where a.aac001=b.aac002 and c.aac001=b.aac001 " +
	" and a.aae135='"+aae135+"'" ;

	if (yxbz !=""&&yxbz!=null){
		sql += " and b.aae100='"+yxbz+"'";
	}
	
	sql +=" union all select a.aac003 aac003,a.eac001 eac001,a.aae135,b.aac003 aac003_1," +
			"'' eac001_1,b.aae135 aae135_1,'异地' dz,b.aae100 aae100 from ac01 a, kd02 b " +
			"where a.aac001 = b.aac002 and a.aae135 ='"+aae135+"'" ;
			
   if (yxbz !=""&&yxbz!=null){
		sql += " and b.aae100='"+yxbz+"'";
	}
   
   
 	var params = {};
    params.querySQL = sql ;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('grid1', params);
		
	}

	

