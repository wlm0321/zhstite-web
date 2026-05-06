/**
 * 类说明：退休综合查询，检索个人历史缴费明细
 * @author 郭文峰
 */
 /*
 获取个人历史缴费明细
 */
function retrieveHistoryInfo(aac001,eaz047){
	//retrieveHisPayInfo(aac001,eaz047,retrieveHistoryInfoSucc,doFail);
	var sql="select a.eac064,a.aaa036,b.aaa037,a.aae019,'明细' hz from ac83 a,aa17 b" +
			" where a.eaz047="+eaz047+" and a.aaa036=b.aaa036";
	odin.loadPageGridWithQueryParams("gridItem",{querySQL:sql,sqlType:"SQL"});
}
 function defaultSumRender(v, params, data){
		return odin.round(v,2);
}


