/**
 * 类说明：供养综合查询，检索个人历史缴费明细
 * @author 郭文峰
 */
 /*
 获取个人历史缴费明细
 */
function retrieveGridHistory(){
	//retrieveHisPayInfo(aac001,retrieveHistoryInfoSucc,doFail);
	odin.loadPageGridWithQueryParams("gridUnEMPItem",{aac001:aac001});
}
/*
成功获取个人历史缴费明细
*/
/*function retrieveHistoryInfoSucc(response){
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
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}
/*
检索失败
*//*
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}*/

