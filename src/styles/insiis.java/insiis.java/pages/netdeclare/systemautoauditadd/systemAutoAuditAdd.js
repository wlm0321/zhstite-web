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
	
	var querySQL="Select max(a.Aae002) aae002, Null xx, max(d.Aac003) aac003, d.Aae135 aae135, (Case When Max(Decode(c.aae140,'10',c.aae030)) < Max(a.Aae002) Then '1' Else '0' End)  bz, decode(max(a.Aaa121),'A40011','续保','A40009','新参保') aaa121, max(a.Aae011) aae011,max(to_Date(to_char(a.aae216),'yyyy-mm-dd')) aae216 "
   +"  From Ae02 a Right Join Aa50 b On a.Aaz002 = b.Aaz002, Ac22 c, Ac01 d "
  +"   Where b.Aaz308 = c.Aaz308 "
    +"   And c.Aac001 = d.Aac001 "
    +"   And a.Aaa121 in( 'A40011','A40009') "
    +"   And b.Aaz309 = 'AC22' "
    +"   And a.aae216 >= "+aae002_bg
    +"   And a.aae216 <= "+aae002_ed;
//    alert(aae135);
    if(aae135 != null && aae135 != ""){
//    	alert("aaaa");
        querySQL = querySQL+"   And d.aae135 = '"+aae135+"'";
    }
    querySQL = querySQL + " Group By d.aae135 ";

//odin.alert(querySQL);

	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}

