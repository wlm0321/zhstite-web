/**
 * 类说明：供养综合查询，检索个人历史缴费明细
 * @author 郭文峰
 */
 /*
 获取个人历史缴费明细
 */
function retrieveHistoryInfo(){
	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010,a.eaz999 from ac82 t,acda a where t.aac001="+aac001+" and t.eae003 in ('90','91','92','93') and t.eaz047=a.eaz047(+) order by t.aae002 desc";
	var params = {};
    params.querySQL = querySQL;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('gridItemInfo', params);
}

function doDbClick(grid,rowIndex,event){
    var ds=grid.store.data;
	var eaz047=ds.itemAt(rowIndex).get("eaz047");
	var aac001=document.all.aac001.value;
	window.showModalDialog(contextPath+"/pages/dependantmgmt/archivesquery/HistoryPayInfoDetail.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
}


/*
成功获取个人历史缴费明细
*/
/*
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
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}*/
/*
检索失败
*/
/*
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}*/

