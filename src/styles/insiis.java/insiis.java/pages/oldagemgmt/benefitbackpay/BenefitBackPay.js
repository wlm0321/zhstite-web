	var aaz001;
	var aaz159;
	var aac001;
	var canSave = false;
	function doSelect(record){		
		aac001 = record.aac001;
		var param1 = MDParam.param1;
		document.all.param1.value=param1;
		loadBasicMessage(aac001,param1,loadBasicMessageSucc,failfun);		
	}
	
	function loadBasicMessageSucc(response){
		 aaz159=response.data.aaz159;
		 aaz001=response.data.aaz001;
		 document.all.aab001.value=response.data.aab001;
		 document.all.eae003.value=response.data.eae003;
		 odin.setSelectValue("aae145","21");
		 aab001Change();
		 canSave = true;
		 getItemsDetails(aac001,getItemsSucc,getItemsFail);
	}
	function getItemsSucc(response)
	{

			var gridStore = Ext.getCmp('gridItem').store;
			var gridData =new Array(response.data.length);
			for (var i = 0; i < response.data.length; i++) 
			{
				gridData[i] = new Ext.data.Record({});
				gridData[i].data.aaa036 = response.data[i].aaa036;
				gridData[i].data.aaa037 = response.data[i].aaa037;
				gridData[i].data.aae019 = response.data[i].aae019;
				gridData[i].data.aae041 = response.data[i].aae041;
				gridData[i].data.aae042 = response.data[i].aae042;
				gridData[i].data.flag = false;
			}
			gridStore.removeAll();
			gridStore.add(gridData);
	}
	function getItemsFail()
	{
		odin.alert("查询待遇明细失败！");
	}
	function save(){
		
		if(!canSave){
			odin.alert("请先查找人员信息！");
			return;
		}
		
		document.all.aac001.value=aac001;
		document.all.aaz159.value=aaz159;
		document.all.aaz001.value=aaz001;
		var data=odin.getGridJsonData("gridItem");
		odin.submit(benefitBackPayForm,saveSuccess,failfun);
	
	}
	
	function saveSuccess(response){
		
		var	aaz002 = response.data;
  		
  		if(confirm("是否打印企事业养老收回表？")){
  			odin.billPrint("JX02010136",""," sno "+aaz002,false);
  			odin.billPrint("JX02010137",""," sno "+aaz002,false);
  			odin.billPrint("JX02010138",""," sno "+aaz002,false);
  			odin.billPrint("JX02010139",""," sno "+aaz002,false);
  		}
  		odin.alert("保存成功",doOther);
	}
		
		
		
	function doOther(){
		odin.reset();
	}
	
	function clear(){
  		odin.reset();
	}
	
	function failfun(response){	 
		odin.showErrorMessage(response);
		odin.reset();
		return false;
	}	
   
     function doCount(){
     	
     }
     
		
	function doReset(){
    	odin.reset();
    }

/*
增加待遇项目,已经存在的类型不能在增加,链接到项目列表JSP
*/
function addProject() 
{
		var eae003=document.all.eae003.value;
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/benefitadjust/BenefitQuery.jsp?eae003="+eae003+"&eae060="+'3',null,"help:no;status:no;dialogWidth:32;dialogHeight:22");

		if(rs){
    		var arrayStore = rs;
    		for(var i=0;i<arrayStore.length;i++){
    			var line=Ext.getCmp("gridItem").store.find("aaa036",arrayStore[i].data.aaa036);
    			if(line!=-1){
					alert("项目列表中已经存在“"+arrayStore[i].data.aaa036+"”项目了!");
				}else{
					odin.addGridRowData('gridItem',{flag:false,aaa036:arrayStore[i].data.aaa036,aaa037:arrayStore[i].data.aaa037,eae019:0,tzje:0,aae019:0,aae041:null,aae042:null,eac062:0,eac063:0});
					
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

	function calculate1()
	{
		var eac046=0;
		var gridItemStore=Ext.getCmp("gridItem").store;
		var aae041_a=document.all.aae041_a.value;
		var aae042_a=document.all.aae042_a.value;
		if(aae042_a==null||aae042_a=="")
		{
			alert("计算之前请填写终止年月");
			return;
		}
		var gridData =new Array(gridItemStore.data.length);
		for(var i=0;i<gridItemStore.data.length;i++)
		{	
			var aaa036=gridItemStore.data.itemAt(i).get('aaa036');			
			var aae019=gridItemStore.data.itemAt(i).get('aae019');
			var aae042=gridItemStore.data.itemAt(i).get('aae042');
			var aae041=gridItemStore.data.itemAt(i).get('aae041');
			var flag1=gridItemStore.data.itemAt(i).get('flag');
			if(flag1 == true){
			  if(aae042==null||aae042==''||aae042==0){
				odin.alert('请填写'+aaa036+'项目的终止年月！');
				return;
			  }
			  else{
				var hz=parseFloat((100*aae019*((Math.floor(aae042/100)-Math.floor(aae041/100))*12+aae042%100-aae041%100+1)/100).toFixed(2));
				//alert(eac046);
				gridItemStore.data.itemAt(i).set('eae046s',hz);
				eac046+=hz;
			  }
			}
			
		}	
		document.all.eac046.value=eac046.toFixed(2);
	}
	
  function changeAae042()
  {
  	var aae041=document.all.aae041_a.value;
  	var aae042=document.all.aae042_a.value;
  	if(aae041==null||aae041=="")
  	{
  		alert("请先填开始年月，再填终止年月！");
  	}
  	var gridItemStore=Ext.getCmp("gridItem").store;
  	var gridData =new Array(gridItemStore.data.length);
	for(var i=0;i<gridItemStore.data.length;i++)
	{	
		gridItemStore.data.itemAt(i).set('aae042',aae042);
		gridItemStore.data.itemAt(i).set('aae041',aae041);
	}
  }
  
 	

