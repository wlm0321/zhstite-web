/**
 * 类说明：退休综合查询，检索个人历史缴费明细
 * @author 郭文峰
 */
 /*
 获取个人历史缴费明细
 */
function retrieveHistoryInfo(aac001,eaz047){
	retrieveHisPayInfo(aac001,eaz047,retrieveHistoryInfoSucc,doFail);
	//odin.loadPageGridWithQueryParams("gridItem",{aac001:aac001});
}
function retrieveHistoryInfoSucc(response){
			
			var hisPayInfoLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(hisPayInfoLst.length);		
	    	for(var i=0;i<hisPayInfoLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = hisPayInfoLst[i].aae002;
				itemData[i].data.aae145 = hisPayInfoLst[i].aae145;
				itemData[i].data.eac064 = hisPayInfoLst[i].eac064;
				itemData[i].data.aaa036 = hisPayInfoLst[i].aaa036;
				itemData[i].data.aaa037 = hisPayInfoLst[i].aaa037;
				itemData[i].data.aae019 = hisPayInfoLst[i].aae019;
				itemData[i].data.flag = hisPayInfoLst[i].flag;
				itemData[i].data.hz="明细"; 
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

 function defaultSumRender(v, params, data){
		return odin.round(v,2);
}


