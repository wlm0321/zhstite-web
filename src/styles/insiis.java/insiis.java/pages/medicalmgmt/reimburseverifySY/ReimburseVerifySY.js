function query(){
	var querySQL="select k.ekc001,a.eac001,k.aae030,k.aae031,k.akc264,k.aka130,decode(k.ekz001,'1','是','否') ekz001," +
			" b.aae044,k.aaz107,a.aac003,a.aae135,a.aac004,k.aae036,k.aae004,k.aae005,k.aae006,k.aae007," +
			" k.ake020,k.ake021,k.ake022,k.ake023,k.ake024,k.ake025,k.ake026,k.ake027,k.aae145,k.eke100," +
			" (select decode(eaz050,'1',SBP_Public.f_Get_CodeView('AAE008',aae008),eaz049)||'; '||aae009||'; '||aae010 from kc54 where aac001(+)=k.aac001 and aae145='51' and eke100(+)=k.eke100) xgxx,k.aae013 " +
			" from kc01 k,ac01 a,kb01 b" +
			" where k.aac001=a.aac001 and b.aaz107=k.aaz107 and k.aae100='1' and k.aae016='0' and k.aka130='53'";
	var sql="";
	var aac001=document.all.aac001.value;
	if(aac001!=""&&aac001!=null){
		sql += " and k.aac001="+aac001;
	}
	var eac001=document.all.eac001.value;
	if(eac001!=""&&eac001!=null){
		sql += " and a.eac001='"+eac001+"'";
	}
	var aac003=document.all.aac003.value;
	if(aac003!=""&&aac003!=null){
		sql += " and a.aac003='"+aac003+"'";
	}
	var aae135=document.all.aae135.value;
	if(aae135!=""&&aae135!=null){
		sql += " and a.aae135='"+aae135+"'";
	}
	var ake010_str=document.all.ake010_str.value;
	if(ake010_str!=""&&ake010_str!=null){
	 sql+=" and k.eke007<="+ake010_str; 
	}
	var ake010_end=document.all.ake010_end.value;
	if(ake010_end!=null&&ake010_end!=""){
	 sql+=" and k.eke007>="+ake010_end;
	}
	var eaz002=document.all.eaz002.value;
	if(eaz002!=null&&eaz002!=""){
	 sql+=" and k.aae016='"+eaz002+"'";
	}
	var eaz004_str=document.all.eaz004_str.value;
	if(eaz004_str!=null&&eaz004_str!=""){
	 sql+=" and to_char(k.aae015,'yyyymmdd')>="+eaz004_str;
	}
	var eaz004_end=document.all.eaz004_end.value;
	if(eaz004_end!=null&&eaz004_end!=""){
		sql+=" and to_char(k.aae015,'yyyymmdd')<="+eaz004_end;
	}
	var eaz003id=document.all.eaz003id.value;
	if(eaz003id!=null&&eaz003id!=""){
	 sql+=" and k.aae014='"+eaz003id+"'";
	}
	var aae011id=document.all.aae011id.value;
	if(aae011id!=null&&aae011id!=""){
	 sql+=" and k.aae011='"+aae011id+"'";
	}
	querySQL += sql;
	odin.loadPageGridWithQueryParams("kc01grid",{querySQL:querySQL,sqlType:"SQL"});
}

function save(){
	document.all.biaoji.value="1";
	var store = odin.ext.getCmp('kc01grid').store;
	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(k=0){
	  		alert("请选择数据");
	  	}
	odin.getGridJsonData("kc01grid");
	odin.submit(document.ReimburseVerifySYForm,doSuccess,null);  
}
function update(){
	document.all.biaoji.value="2";
	var store = odin.ext.getCmp('kc01grid').store;
	var isCheck = false;
	  	var k=0;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	       k+=1;
	  	    }
	  	}
	  	if(k=0){
	  		alert("请选择数据");
	  	}
	odin.getGridJsonData("kc01grid");
	odin.submit(document.ReimburseVerifySYForm,doSuccess,null);  
}
function doSuccess(){
	alert("操作成功");
}


