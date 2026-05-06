
function checkRetrieAdminAudit(response){
	odin.ext.getCmp('grid1').store.removeAll();
	document.all.aac001.value=response.aac001;
	document.all.aac003.value=response.aac003;
	query();
}
function query(){
	var sql="select eke100,aac001,eaz050,aae145,eae020,akc021,aae008,aae010," +
			" decode(aae008,null,eaz049,(select eaz073 from ab52 where aae008=k.aae008)) eaz049," +
			" aae009,eac014,eac015,eac016 " +
			" from Kc54 k where aac001= "+document.all.aac001.value  ;
		sql += " and aae100='1'";
	var params = {};
		params.querySQL = sql;
		params.sqlType = "sql";
	odin.loadPageGridWithQueryParams('grid1',params);
	window.returnValue=null;
}

function clear(){

}




