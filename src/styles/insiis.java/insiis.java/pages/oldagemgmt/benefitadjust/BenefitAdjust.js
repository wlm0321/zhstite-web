/**
 * 类说明：待遇调整(补发)，调整项目金额,开始时间,终止时间以及发放信息
 * @author 郭文峰
 */

/**
获取项目列表
*/  var aac001;
	var canSave = false;

function retriveInfo(response){
	aac001=response.aac001;	   
	odin.formClear(document.BenefitAdjustForm);
	document.all.aac001.value=aac001;
	if(aac001!=""){ 
		retrievePayInfo(aac001,MDParam.param1,retrivePayInfoSuccess,doFail);
	}
} 	
/*
获取项目列表成功
*/
function retrivePayInfoSuccess(response){
	document.all.aaz001.value=response.data.aaz001;
	odin.setSelectValue("eae003",response.data.eae003);
	eae003Change();
	
	odin.setSelectValue("aae145",response.data.aae145);
	divChange();
	odin.setSelectValue("aae008",response.data.aae008);
	document.all.aae010.value=response.data.aae010;
	document.all.eac014.value=response.data.eac014;
	document.all.eac015.value=response.data.eac015;
	document.all.eac016.value=response.data.eac016;
	document.all.eaz049.value=response.data.eaz049;
	document.all.aae009.value=response.data.aae009;
	
	document.all.aab001.value=response.data.aab001;
	document.all.aab004.value=response.data.aab004;
	document.all.eae007.value=response.data.eae007;
	odin.setSelectValue("eae060","1");
	
	odin.setSelectValue("aac013",response.data.aac013);	
	odin.setSelectValue("aae116",response.data.aae116);	
	
	if(response.data.flag1==0){			
	  	if(!confirm("该人在本业务期已经有调资!  " +"\n" +" 继续操作点 “确定” ")){  		
	      				odin.reset();
	      				return;
		 }	  			
	}
	
	
	
	basicVerify(aac001,basicVerifySucc,doFail);
	
	
}

	function basicVerifySucc(response){
			if(response.data.length>0){
				for(var i=0;i<response.data.length;i++){	//显示待遇
	  				if(!confirm("该人享受:"+response.data[i].eae003+"待遇,发放状态为:"+response.data[i].aae116+",待遇开始时间为:"+response.data[i].eae007+ "\n" +"继续操作点 “确定”")){
	      				odin.reset();
	      				return;
					 }	
	  			}
			}
			
		
				 			
	}


function eae003Change(){
	var aac001=document.all.aac001.value;
	if(aac001==null || aac001==""){
		odin.setSelectValue("eae003","");
		odin.alert("必须先选定人员！");
    	return;
	}
	
	var eae003=document.all.eae003.value;
	if(eae003==null || eae003==""){
    	return;
	}
	
	retrieveProjectItems(aac001,eae003,retrieveProjectItemsSucc,doFail);
}

function retrieveProjectItemsSucc(response){
	if(response.data.flag){
		odin.alert("你没权限调整终止险种的补发,请授权后操作!");
		odin.setSelectValue("eae003",null);
		return;
	}
	var oldLst=response.data.oldLst;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(); 		
  	for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.aaa036=oldLst[i].aaa036;
  		gridItemData[i].data.aaa037=oldLst[i].aaa037; 
  		gridItemData[i].data.eae019=oldLst[i].aae019; 
  		gridItemData[i].data.aae019=oldLst[i].aae019;
 		gridItemData[i].data.eac062=0;
 		gridItemData[i].data.eac063=0;
  		gridItemData[i].data.tzje=0;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);	
}
/*
根据支付方式显示支付信息
*/
function divChange(){
	if(document.all.aae145.value=="12"){
		clearAll();
		document.getElementById("div_table1").style.display="block";
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("div_table3").style.display="none";
	}
	if(document.all.aae145.value=="11"){
		clearAll();
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("div_table3").style.display="none";
	}
	if(document.all.aae145.value=="21"){
		clearAll();
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="block";
		document.getElementById("div_table3").style.display="block";
	
		var aaz001 = document.all.aaz001.value;
		var eae003 = document.all.eae003.value;
		if(aaz001 == null || aaz001 == "" || eae003 == null || eae003 == ""){
    		return;
    	}
		getBankAccountInfo(aaz001,eae003,getInfoSucc,getInfoFail); 
	}
}

	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
	}
	
	function getInfoFail(response){
		odin.showErrorMessage(response);
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}

/*
校验失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
/*
保存

*/
function save(){
	
	

	var gridItemStore=Ext.getCmp("gridItem").store;
	var j =0;
	for(var i=0;i<gridItemStore.data.length;i++){	
			//勾选框不勾不能计算
		if(gridItemStore.data.itemAt(i).get('flag')){
			j++;
		}		
	}	
	if(j==0){
		alert("请先选中勾选框");
		return;
	}
		
		
  if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		}	
		
		
		
		
		
	if(document.all.eae013.checked){
		document.all.eae013.value=1;
	}else{
		document.all.eae013.value=0;
	}
	var data=odin.getGridJsonData("gridItem");
 	odin.submit(document.BenefitAdjustForm,doSuccess,null);
}
/*
提交数据并保存,审批成功

*/
function doSuccess(response)
{
	odin.alert("待遇调整成功",other);
	
}

function other(){
	odin.reset();
}
    
/*
增加待遇项目,已经存在的类型不能在增加,链接到项目列表JSP
*/
function addProject() 
{
	var aac001=document.all.aac001.value;
	if(aac001 != null && aac001 != ""){
		var eae003=document.all.eae003.value;
		var eae060=document.all.eae060.value;
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/benefitadjust/BenefitQuery.jsp?eae003="+eae003+"&eae060="+eae060,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");

		if(rs){
    		var arrayStore = rs;
    		for(var i=0;i<arrayStore.length;i++){
    			var line=Ext.getCmp("gridItem").store.find("aaa036",arrayStore[i].data.aaa036);
    			if(line!=-1){
					alert("项目列表中已经存在“"+arrayStore[i].data.aaa036+"”项目了!");
				}else{
					if(eae060=="3"){
						var tmp = Date.parseDate(new String(SysParam.pyym),'Ym');
						odin.addGridRowData('gridItem',{aaa036:arrayStore[i].data.aaa036,aaa037:arrayStore[i].data.aaa037,eae019:0,tzje:0,aae019:0,aae041:tmp,aae042:tmp,eac062:0,eac063:0});
					}else{
						odin.addGridRowData('gridItem',{aaa036:arrayStore[i].data.aaa036,aaa037:arrayStore[i].data.aaa037,eae019:0,tzje:0,aae019:0,eac062:0,eac063:0});
					}	
				}
    		}
    	}
	}
}
/*
减少待遇项目,选中一条删除一条
*/
function reduceProject() 
{
	var aac001=document.all.aac001.value;
	if(aac001 != null && aac001 != ""){
		var grid=Ext.getCmp('gridItem').store;
		var records = odin.ext.getCmp('gridItem').getSelectionModel().getSelections();
		var count = records.length;
		for(var i=0;i<count;i++){
			grid.remove(records[i]);
		}
	}
}
/*
计算补发月数,补发金额
*/
function cal()
{
	var aac001=document.all.aac001.value;
	var gridItemStore=Ext.getCmp("gridItem").store;
	var records = new Array();
	var j =0;
	for(var i=0;i<gridItemStore.data.length;i++){		
		
		//勾选框不勾不能计算
		if(gridItemStore.data.itemAt(i).get('flag')){
			j++;
		}
		
		if(gridItemStore.data.itemAt(i).get('flag')){	 
			var record={};		
			record.aaa036=gridItemStore.data.itemAt(i).get('aaa036');
			record.aae019=gridItemStore.data.itemAt(i).get('aae019');
			
			if(parseInt(gridItemStore.data.itemAt(i).get('aae041'))>0){
				record.aae041=gridItemStore.data.itemAt(i).get('aae041');
			}else{
				if(gridItemStore.data.itemAt(i).get('aae041')==null ||gridItemStore.data.itemAt(i).get('aae041')==""){
					odin.alert("开始年月不能为空");
					return;
				}
				record.aae041=Ext.util.Format.date(gridItemStore.data.itemAt(i).get('aae041'),"Ym");
				
			}
			if(parseInt(gridItemStore.data.itemAt(i).get('aae042'))>0){
				record.aae042=gridItemStore.data.itemAt(i).get('aae042');
			}else{
				record.aae042=Ext.util.Format.date(gridItemStore.data.itemAt(i).get('aae042'),"Ym");
			}
			records[i]=record;
		}		
	} 
	
	
	if(j==0){
		odin.alert("请先选中勾选框");
		return;
	}

	retrieveItemInfo(aac001,records,retrieveItemInfoSucc,calFail); 
	
}
/*
计算成功
*/
function retrieveItemInfoSucc(response){
	var items=response.data;
	for(var i=0;i<items.length;i++){
		var line=Ext.getCmp("gridItem").store.find("aaa036",items[i].aaa036);
		if(line!=-1){ 
			odin.ext.getCmp('gridItem').store.data.itemAt(line).set('eac062',items[i].eac062);
			odin.ext.getCmp('gridItem').store.data.itemAt(line).set('eac063',items[i].eac063);
		}
		
	}
	
	canSave = true;
	/*var gridItemStore=Ext.getCmp("gridItem").store; 
  	var gridItemData=new Array(); 		
  	for(var i=0;i<items.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.aaa036=items[i].aaa036;
  		gridItemData[i].data.aaa037=gridItemStore.data.itemAt(i).get('aaa037'); 
  		gridItemData[i].data.eae019=gridItemStore.data.itemAt(i).get('eae019');
  		gridItemData[i].data.aae019=items[i].aae019;
  		if(items[i].aae042==0){
  			gridItemData[i].data.aae042="";
  		}else{
  			gridItemData[i].data.aae042=items[i].aae042;
  		}
  		gridItemData[i].data.aae041=items[i].aae041;
  		gridItemData[i].data.eac062=items[i].eac062;
  		gridItemData[i].data.eac063=items[i].eac063;
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);*/
}
/*
计算失败
*/
function calFail(){
	alert("计算失败");
	odin.reset();
}
/*
所有待遇项目起始年月跟选择的一样
*/
function beginYM(){
	var beginDate=document.all.beginym.value;	
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(gridItemStore.data.length); 		
  	for(var i=0;i<gridItemStore.data.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.flag=gridItemStore.data.itemAt(i).get('flag');
  		gridItemData[i].data.aaa036=gridItemStore.data.itemAt(i).get('aaa036');
  		gridItemData[i].data.aaa037=gridItemStore.data.itemAt(i).get('aaa037'); 
  		gridItemData[i].data.eae019=gridItemStore.data.itemAt(i).get('eae019');
  		gridItemData[i].data.aae019=gridItemStore.data.itemAt(i).get('aae019');
  		gridItemData[i].data.aae041=beginDate;
  		gridItemData[i].data.aae042=gridItemStore.data.itemAt(i).get('aae042');
  		gridItemData[i].data.eac062=gridItemStore.data.itemAt(i).get('eac062');
  		gridItemData[i].data.eac063=gridItemStore.data.itemAt(i).get('eac063');
  		gridItemData[i].data.tzje=gridItemStore.data.itemAt(i).get('tzje');
  	}
  	
 	
  	if(beginDate<document.all.eae007.value){
  		odin.alert("待遇开始时间小于调资开始时间，请重新选择！");		
  		return;
  		
  	}

  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
}
/*
所有终止年月和选择的一样
*/
function endYM(){
	var endDate=document.all.endym.value;
	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridItemData=new Array(gridItemStore.data.length); 		
  	for(var i=0;i<gridItemStore.data.length;i++){	//显示待遇项目列表
  		gridItemData[i]=new Ext.data.Record({});
  		gridItemData[i].data.flag=gridItemStore.data.itemAt(i).get('flag');
  		gridItemData[i].data.aaa036=gridItemStore.data.itemAt(i).get('aaa036');
  		gridItemData[i].data.aaa037=gridItemStore.data.itemAt(i).get('aaa037'); 
  		gridItemData[i].data.eae019=gridItemStore.data.itemAt(i).get('eae019');
  		gridItemData[i].data.aae019=gridItemStore.data.itemAt(i).get('aae019');
  		gridItemData[i].data.aae041=gridItemStore.data.itemAt(i).get('aae041');
  		gridItemData[i].data.aae042=endDate;
  		gridItemData[i].data.eac062=gridItemStore.data.itemAt(i).get('eac062');
  		gridItemData[i].data.eac063=gridItemStore.data.itemAt(i).get('eac063');
  		gridItemData[i].data.tzje=gridItemStore.data.itemAt(i).get('tzje');
  	}
  	gridItemStore.removeAll();
  	gridItemStore.add(gridItemData);
}



	function doEdit(e){
		var grid = e.grid;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var rowData = grid.store.getAt(row);
        var benefitListStore=Ext.getCmp("gridItem").store;
 		
        if(column == 5){
        	var eae019 = benefitListStore.data.itemAt(row).get("eae019");		
  			var tzje = benefitListStore.data.itemAt(row).get("tzje");
  			var aae019 = Math.round(parseFloat(eae019 + tzje)*100)/100;
        	benefitListStore.data.itemAt(row).set("aae019",aae019);
        }
	}   
        

function query(){}
function clear(){}
function compute(){
	cal();
}
function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}


