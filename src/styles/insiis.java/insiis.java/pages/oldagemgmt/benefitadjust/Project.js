/**
 * 类说明：待遇调整(补发)，调整项目金额,开始时间,终止时间以及发放信息
 * @author 郭文峰
 */
 /*
 根据待遇类型检索待遇项目
 */
function retrieveProjllkkInfo(){
	addProj(eae003,addProjSucc,doFail);
}
/*  
成功获取个人待遇项目
*/
function addProjSucc(response){
	var BenefitProjectLst=response.data;	
	var gridItemStore=Ext.getCmp("gridItemProject").store;
	var itemData = new Array(BenefitProjectLst.length);		
	   for(var i=0;i<BenefitProjectLst.length;i++){
		itemData[i] = new Ext.data.Record({});
		itemData[i].data.aaa036 = BenefitProjectLst[i].aaa036;
		itemData[i].data.aaa037 = BenefitProjectLst[i].aaa037;
		itemData[i].data.aae140 = BenefitProjectLst[i].aae140;
		itemData[i].data.eae003 = BenefitProjectLst[i].eae003;
		itemData[i].data.eae004 = BenefitProjectLst[i].eae004;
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



