function onQuery(){
		var aae002_bg = document.all.aae002_bg.value;
	var aae002_ed = document.all.aae002_ed.value;
	if(aae002_bg == null || aae002_bg == ""){
		alert("请输入查询的开始年月");
		return false;
	}
	if(aae002_ed == null || aae002_ed == ""){
		alert("请输入查询的结束年月");
		return false;
	}
	
var aae135=document.all.aae135.value;
	
	aae002_bg = aae002_bg.replace("-","");
	aae002_ed = aae002_ed.replace("-","");
	aae002_bg = aae002_bg.replace("-","");
	aae002_ed = aae002_ed.replace("-","");
//	alert(aae002_bg);
//	alert(aae002_ed);
	
	var querySQL="Select Max(a.Aae002) Aae002, Null Xx,Max(e.Aac003) Aac003,max(e.aae135) Aae135,'中断' Aaa121, Max(a.Aae011) Aae011, Max(To_Date(To_Char(a.Aae216), 'yyyy-mm-dd')) Aae216 "
 +" From Ae02 a Right Join Aa50 b On a.Aaz002 = b.Aaz002,ac20 c,ac01 e"
 +" Where a.Aaa121 In ('A40010')"
 +"  And a.Aae216 >= "+aae002_bg
 +"  And a.Aae216 <= "+aae002_ed
 +"  And b.aaz309='AC05'"
 +"  And b.aaz308=c.aaz308"
 +"  And c.aac001=e.aac001";
//    alert(aae135);
    if(aae135 != null && aae135 != ""){
//    	alert("aaaa");
        querySQL = querySQL+"   And e.aae135 = '"+aae135+"'";
    }
    querySQL = querySQL + " Group By c.aac001 ";
//   odin.alert(querySQL);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}	

