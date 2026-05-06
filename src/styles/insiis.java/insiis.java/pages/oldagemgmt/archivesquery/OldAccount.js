/**
 * 类说明：退休综合查询，检索个人养老账户信息
 * @author 郭文峰
 */
 /*
 获取个人养老账户信息
 */
function retrievehhhOldInfo(){
	retrieveOldAccountInfo(aac001,retrieveOldAccountInfoSucc,doFail);
}
/*
成功获取个人养老账户信息 
*/
function retrieveOldAccountInfoSucc(response){

			var oldAccountLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(oldAccountLst.length);		
	    	for(var i=0;i<oldAccountLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae001 = oldAccountLst[i].aae001;
				itemData[i].data.aae140 = oldAccountLst[i].aae140;
				itemData[i].data.aic200 = oldAccountLst[i].aic200;
				itemData[i].data.aic201 = oldAccountLst[i].aic201;
				itemData[i].data.aic340 = oldAccountLst[i].aic340;
				itemData[i].data.aic202 = oldAccountLst[i].aic202;
				var total=oldAccountLst[i].aic200+oldAccountLst[i].aic201-oldAccountLst[i].aic340- oldAccountLst[i].aic202;
				itemData[i].data.total =total;
				itemData[i].data.eia001 = oldAccountLst[i].eia001;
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


function defaultSumRender(v, params, data){
	return odin.round(v,2);
}

