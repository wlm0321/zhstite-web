
function query2(hkc001){
	var sql="select a.hkc001,a.aac001,b.aac003,b.aae135,a.opseno,a.functionid,a.title," +
			"a.hkc184,a.hkc052,a.aae011,to_char(a.aae217,'yyyy-mm-dd') aae217,a.aae012  " +
			" from hk25 a,ac01 b " +
			" where a.aac001=b.aac001 and a.hkc001="+hkc001+" order by a.aae217 desc";
			//alert(sql);
	odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});
}

