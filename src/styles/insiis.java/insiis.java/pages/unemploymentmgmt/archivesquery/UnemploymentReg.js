
function retrieveUnemployRegInfo(){
	retrieveRegInfo(aac001,retrieveRegInfoSucc,doFail);
}

function retrieveRegInfoSucc(response){
			var hisPayInfoLst=response.data;
			var gridItemStore=Ext.getCmp("gridItem").store;
			var itemData = new Array(hisPayInfoLst.length);	
	    	for(var i=0;i<hisPayInfoLst.length;i++){
				itemData[i] = new Ext.data.Record({});
				itemData[i].data.aae002 = hisPayInfoLst[i].aae002;
				itemData[i].data.ejc004 = hisPayInfoLst[i].ejc004;
				itemData[i].data.ejc001 = hisPayInfoLst[i].ejc001;
				itemData[i].data.ajc093 = hisPayInfoLst[i].ajc093;
				itemData[i].data.ejc006 = hisPayInfoLst[i].ejc006;
				itemData[i].data.ajc092 = hisPayInfoLst[i].ajc092;
				itemData[i].data.ajc090 = odin.Ajax.formatDate(hisPayInfoLst[i].ajc090);
				itemData[i].data.eac053 = hisPayInfoLst[i].eac053;
				itemData[i].data.aae005 = hisPayInfoLst[i].aae005;
				itemData[i].data.eac101 = hisPayInfoLst[i].eac101;
				itemData[i].data.aae006 = hisPayInfoLst[i].aae006;
				itemData[i].data.aae013 = hisPayInfoLst[i].aae013;
				if(hisPayInfoLst[i].ejc009 !=null && hisPayInfoLst[i].ejc009 != ""){
					itemData[i].data.ejc009 = odin.Ajax.formatDate(hisPayInfoLst[i].ejc009);
				}
				itemData[i].data.ejc005 = hisPayInfoLst[i].ejc005;
			}
			gridItemStore.removeAll();
  			gridItemStore.add(itemData);
			
}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

