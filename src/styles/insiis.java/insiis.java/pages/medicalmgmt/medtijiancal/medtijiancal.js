 var canSave = true;
 var fileNameSim = " 年度医疗体检信息打印";
 var sheetNameSim =" 年度医疗体检信息打印";
 var querySQLSim = "";
	
	function allprint(){
		
		  odin.reportPrint("JX03030023","Q001","KSSJ "+document.all.eke054.value+" XZ 1 ZT 11 "   ); 
}
	
	function expPersonInfo(){
	//	if(!canSave){
		//	odin.alert("请先查询，再导出数据！");
	//		return;
	//	}		
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}	
		
		
		
		
function onQuery(){
	 
	var eke054 = document.all.eke054.value;
	//alert(eke054);

	var systime = SysParam.sysdate.format('Y');
	if(eke054==null||eke054==""){
		alert("请输入年度！");
	}else if(eke054 > systime){
		alert("年份不能超过本年度！");
	}else{
		querySQLSim="  select a.eac001 人员编码 ,a.aac003 姓名 ,b.aab004 单位, sbp_public.f_Get_Codeview('AKC021', k.akc021) 档次,  sbp_public.f_Get_Codeview('EKE083',k.eke083)  应发体检费 ,sbp_public.f_Get_Codeview('EKE084',k.eke084) 发放方式   ,sbp_public.f_Get_Codeview('EAZ002',k.eaz002) 审核状态  " +
				" from Ac01 a,Ae10 b,kcid k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%'  and eaz002 is null     ";
		querySQLSim=querySQLSim+"  and k.eke054 = '"+eke054+"'";
		 var MedtijiancalBSDTO	={};
	 MedtijiancalBSDTO.eke084=document.all.eke084.value;	 
		if (MedtijiancalBSDTO.eke084.replace(/(^\s*)|(\s*$)/g, "").length>0 ){
	querySQLSim=querySQLSim+" and k.eke084="+" MedtijiancalBSDTO.eke084 " ;
}

	
	 MedtijiancalBSDTO.eke054=eke054;
	 MedtijiancalBSDTO.aac001=document.all.aac001.value;
	 MedtijiancalBSDTO.akc021=document.all.akc021.value;
//	 alert(MedtijiancalBSDTO.akc021);
		queryByYear(MedtijiancalBSDTO,success,null,null,null);
	//	document.all.eke054.value=querySQLSim;
	var   eke054 = document.all.eke054.value;
	var   eke084=document.all.eke084.value;

	var sql="select a.eac001 eac001,a.aac003 aac003,b.aab004 aab004,k.akc021 akc021,k.eke083 eke083,k.eke084 eke084,k.aaz308 aaz308,k.eaz002 eaz002 " +
		"from Ac01 a,Ae10 b,Kcid k where a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 like '4%' and eaz002 is null  and k.eke054 = '"+eke054+"'" ;
if (eke084.replace(/(^\s*)|(\s*$)/g, "").length>0 ){
	sql=sql+" and k.eke084="+  eke084   ;
}
	if(document.all.aac001.value){
	
		sql=sql+" and k.aac001="+document.all.aac001.value;
	}
	if(document.all.akc021.value){
	
		sql=sql+" and k.akc021="+document.all.akc021.value;
	}
//document.all.eke054.value=sql;

	var params = {};  
	params.querySQL = sql;
	params.sqlType = "SQL";
	odin.loadPageGridWithQueryParams('grid1', params); 
	
	}
}
function success(response){

	
	
	var sum = 0;
    var summ = 0;
    var count = 0;
    var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		sum = (response.data[i])[4];
		summ += sum;
		count = response.data.length;
		document.all.sum.value = summ +" 元";
		document.all.count.value = count + " 人"
	}
}

//function queryInfoSuccess(response){
//    var sum = 0;
//    var summ = 0;
//    var count = 0;
//	var grid1Store=Ext.getCmp("grid1").store;
//	var grid1Data=new Array(response.data.length);
//	for(var i=0;i<response.data.length;i++){
//		grid1Data[i]=new Ext.data.Record({});
//		grid1Data[i].data.check=false;
//		grid1Data[i].data.eac001=(response.data[i])[0];
//		grid1Data[i].data.aac003=(response.data[i])[1];
//		grid1Data[i].data.akc021=(response.data[i])[2];
//		grid1Data[i].data.eke083=(response.data[i])[3];
//		grid1Data[i].data.eke084=(response.data[i])[4];
//		grid1Data[i].data.aaz308=(response.data[i])[5];
//		grid1Data[i].data.eaz002=(response.data[i])[6];
////		if((response.data[i])[6]==1){
////			odin.ext.getCmp('eke083').disable();
////		}
//		sum = grid1Data[i].data.eke083;
//		summ += sum;
//		count = response.data.length;
//	} 
//	document.all.sum.value = summ +" 元";
//	document.all.count.value = count + " 人";		
//	grid1Store.removeAll();
//	grid1Store.add(grid1Data);
// }
function doChange(e){
	var grid = e.grid;
    var value = e.value;
    var row = e.row;
    var column = e.column;
    var rowData = grid.store.getAt(row);
    rowData.set('check','1');
    //e.cancel = true;
}  

//function checkBoxClick(check,record,rowIndex){
//	 alert(   check);
//  alert(   record);
//	 
//}
   

function failfun(){
	
}

function onSave(){
	//document.all.flag.value="1";
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据!");
  	}else{
		odin.getGridJsonData("grid1");	 
        odin.submit(document.MedtijiancalForm,doSuccess,fail);  
	   } 
	
}
	 function fail(response){
	 	odin.showErrorMessage(response);
	 }	
	 
	 
function doSuccess(){
	alert("保存成功!");
	onQuery();
}

