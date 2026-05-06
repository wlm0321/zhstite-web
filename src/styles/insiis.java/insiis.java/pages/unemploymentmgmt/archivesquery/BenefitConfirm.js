/**
 * 类说明：失业综合查询，检索核定明细
 * @author 郭文峰
 */
 /*
 获取核定明细
 */
function retrieveItemsInfo(){
	retriveConfirmInfo(aac001,retriveConfirmInfoSucc,doFail);
}
/*
成功获取核定明细
*/
function retriveConfirmInfoSucc(response){
			var hisPayInfoLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(hisPayInfoLst.length);		
	    	for(var i=0;i<hisPayInfoLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = hisPayInfoLst[i].aae002;
				itemData[i].data.aab001 = hisPayInfoLst[i].aab001;
				itemData[i].data.ejc006 = hisPayInfoLst[i].ejc006;
				itemData[i].data.ajc092 = hisPayInfoLst[i].ajc092;
				itemData[i].data.ajc151 = hisPayInfoLst[i].ajc151;
				itemData[i].data.ajc076 = hisPayInfoLst[i].ajc076;
				itemData[i].data.ajc097 = hisPayInfoLst[i].ajc097;
				
//				
//				itemData[i].data.eae007 = hisPayInfoLst[i].eae007;
//				itemData[i].data.eae008 = hisPayInfoLst[i].eae008;
				
				itemData[i].data.eae007=new String(parseInt(new String(hisPayInfoLst[i].eae007).substr(0,4)))+"-"+(new String(hisPayInfoLst[i].eae007)).substr(4,2);
				itemData[i].data.eae008=new String(parseInt(new String(hisPayInfoLst[i].eae008).substr(0,4)))+"-"+(new String(hisPayInfoLst[i].eae008)).substr(4,2);
			
				itemData[i].data.aae145 = hisPayInfoLst[i].aae145;
				itemData[i].data.aae008 = hisPayInfoLst[i].aae008;
				itemData[i].data.aae010 = hisPayInfoLst[i].aae010;
				itemData[i].data.eac014 = hisPayInfoLst[i].eac014;
				itemData[i].data.eac015 = hisPayInfoLst[i].eac015;
				itemData[i].data.eac016 = hisPayInfoLst[i].eac016;
				itemData[i].data.aae005 = hisPayInfoLst[i].aae005;
				itemData[i].data.eac101 = hisPayInfoLst[i].eac101;
				itemData[i].data.aae006 = hisPayInfoLst[i].aae006;
				itemData[i].data.aae013 = hisPayInfoLst[i].aae013;
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}
/*
检索失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

