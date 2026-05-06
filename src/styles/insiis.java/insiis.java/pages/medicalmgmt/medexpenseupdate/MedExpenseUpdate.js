function checkRetrieAdminAudit(response){
    	document.all.aac001.value=response.aac001;
    	document.all.eac001.value=response.eac001; 
    	document.all.aac003.value=response.aac003; 
    	query();
	}
 
function query(){
	var aac001=document.all.aac001.value;
	var aka078=document.all.aka078.value;
	var aae030=document.all.aae030.value;
	var aae031=document.all.aae031.value;
	var aaz216=document.all.aaz216.value;
	if (aac001==null || aac001 ==""){
		alert("请选择人员");
		return ;
	} 
	var merDTO={}; 
	merDTO.aac001=document.all.aac001.value;
	merDTO.aka078=document.all.aka078.value;
	merDTO.aae030=document.all.aae030.value;
	merDTO.aae031=document.all.aae031.value;
	merDTO.aaz216=document.all.aaz216.value;
 	getExpInfo(merDTO,getInfoSuccess,doFail,true,true);
}
function getInfoSuccess(response){
	var gridStore=Ext.getCmp("grid1").store;
  	var gridData=new Array(response.data.list.length);
	for(var i=0;i<response.data.list.length;i++){	
		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.check=false;
		gridData[i].data.aaz216=(response.data.list[i])[0].aaz216;
		gridData[i].data.aaz217=(response.data.list[i])[0].aaz217;
		gridData[i].data.aaz107=(response.data.list[i])[2].aaz107;
		gridData[i].data.aae283=(response.data.list[i])[0].aae283;
		gridData[i].data.aae044=(response.data.list[i])[2].aae044;
		gridData[i].data.eac001=(response.data.list[i])[3].eac001;
		gridData[i].data.aac001=(response.data.list[i])[3].aac001; 
		gridData[i].data.aac003=(response.data.list[i])[3].aac003;
		gridData[i].data.eae020=(response.data.list[i])[0].eae020; 
		gridData[i].data.aka078=(response.data.list[i])[1].aka078;
		gridData[i].data.ake010=(response.data.list[i])[0].ake010;
	    gridData[i].data.aka077=(response.data.list[i])[0].aka077; 
		gridData[i].data.aae011=(response.data.list[i])[2].aae011;
		gridData[i].data.aae036=odin.Ajax.formatDateTime((response.data.list[i])[2].aae036);
		
		gridData[i].data.akc264=(response.data.list[i])[0].akc264; //费用总额
		gridData[i].data.elc007=(response.data.list[i])[0].elc007; //报销金额
		gridData[i].data.akb081=(response.data.list[i])[0].akb081; //社保支付
		gridData[i].data.akb067=(response.data.list[i])[0].akb067; //现金支付
		gridData[i].data.ake039=(response.data.list[i])[0].ake039; //统筹基金
		gridData[i].data.ake035=(response.data.list[i])[0].ake035; //公务员补助
		gridData[i].data.ake026=(response.data.list[i])[0].ake026; //企事业补助
		gridData[i].data.ake034=(response.data.list[i])[0].ake034; //当年账户
		gridData[i].data.eke024=(response.data.list[i])[0].eke024; //劳模补助支出
		gridData[i].data.ake043=(response.data.list[i])[0].ake043; //离休专项基金
		gridData[i].data.ake032=(response.data.list[i])[0].ake032; //二乙专项基金
		gridData[i].data.ake036=(response.data.list[i])[0].ake036; //历年账户
		gridData[i].data.dbzf = (response.data.list[i])[0].eke133+(response.data.list[i])[0].eke134+(response.data.list[i])[0].eke135;//大病支付
		gridData[i].data.ake029=(response.data.list[i])[0].ake029; //补充大病
		gridData[i].data.eke048=(response.data.list[i])[0].eke048; //残联基金支出
		gridData[i].data.ake046=(response.data.list[i])[0].ake046; //共济账户
		gridData[i].data.eke045=(response.data.list[i])[0].eke045; //医疗救助支出
		gridData[i].data.eke046=(response.data.list[i])[0].eke046; //优抚基金支出
		gridData[i].data.aae013=(response.data.list[i])[0].aae013; //备注 
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}
function doFail(){
}
function save(){
	var aaz216_1 = document.all.aaz216_1.value;
	var aae013  = document.all.aae013.value;
	if(null == aaz216_1 || "" == aaz216_1){
		alert("请双击需要操作的数据");
		return ;
	}
    if(aae013 == null || ""==aae013){
    	alert("备注信息不能为空");
    	return;
    }	
	odin.submit(document.all.MedExpenseUpdateForm,doSuccess,null);
}
function doSuccess(){
	alert("更新成功!");
    odin.reset();
  	} 	
function doDbClick(grid,rowIndex,event){ 
	var ds=grid.store.data;
	document.all.aaz216_1.value = ds.itemAt(rowIndex).get("aaz216");
	document.all.aae283.value = ds.itemAt(rowIndex).get("aae283");
	document.all.aae044.value = ds.itemAt(rowIndex).get("aae044");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.elc007.value = ds.itemAt(rowIndex).get("elc007");
	document.all.akb081.value = ds.itemAt(rowIndex).get("akb081");
	document.all.akb067.value = ds.itemAt(rowIndex).get("akb067");
	document.all.ake039.value = ds.itemAt(rowIndex).get("ake039");
	document.all.ake035.value = ds.itemAt(rowIndex).get("ake035");
	document.all.ake026.value = ds.itemAt(rowIndex).get("ake026");
	document.all.ake034.value = ds.itemAt(rowIndex).get("ake034");
	document.all.eke024.value = ds.itemAt(rowIndex).get("eke024");
	document.all.ake043.value = ds.itemAt(rowIndex).get("ake043");
	document.all.ake032.value = ds.itemAt(rowIndex).get("ake032");
	document.all.ake036.value = ds.itemAt(rowIndex).get("ake036");
	document.all.dbzf.value   = ds.itemAt(rowIndex).get("dbzf");
	document.all.ake029.value = ds.itemAt(rowIndex).get("ake029");
	document.all.eke048.value = ds.itemAt(rowIndex).get("eke048");
	document.all.ake046.value = ds.itemAt(rowIndex).get("ake046");
	document.all.eke045.value = ds.itemAt(rowIndex).get("eke045");
	document.all.eke046.value = ds.itemAt(rowIndex).get("eke046");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
} 

