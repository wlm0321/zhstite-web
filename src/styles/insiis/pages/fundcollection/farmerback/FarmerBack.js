	
	var aaz002=null;

	//////////人员搜索成功后
	function getPerInfo(response){
		var aac001=response.aac001;
		document.all.aac001.value = aac001;
		if(aac001 == null || aac001==""){
			alert('请输入人员.....');
			return false;
		}
		check(aac001,checkSucc,null);
		query();
	}
	
	function checkSucc(response){
		var num = response.data;
		if(num>0){
			odin.alert("该人员已有"+num+"笔双低退费记录，请核实！");
		}
		
	}


	
	function getAc43Information(grid,rowIndex,e){

	 	var record = grid.store.data.itemAt(rowIndex);
	    var eaz035 = record.data.eaz035;

	    var rs=window.showModalDialog(contextPath+"/pages/fundcollection/doublelowback/getAC43Infor.jsp?eaz035="+eaz035,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");	
	 
	}
	
	function isSelectedOrNot()
	{
		var ab10Data=Ext.getCmp('ab10').store.data;
		var k=0;
		for(var i=0;i<ab10Data.length;i++)
		{
			if(ab10Data.itemAt(i).get('check')==true)
				k++;
		}
		if(k==0)
			return false;
		else 
			return true;
	}
	//保存
	function save(){

			odin.getGridJsonData("ab10");
			odin.submit(document.farmerbackform,saveSuccess, null);
	}
	function clear(){
		odin.reset();
	}
		
	function saveSuccess(rm){
		aaz002=rm.data;
		odin.confirm("退费成功，是否打印退费凭证",doOther,"提示");		
	}
	function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	odin.billPrint("JX01010088","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010089","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010090","","aaz002 "+aaz002,true);
    	 }
         odin.reset();
    }

	function query(){

		getAb10();
	}
	
	
		//获取应缴明细查询条件信息
	function getAb10(){
		var aac001 = document.all.aac001.value;
		if(aac001==''||aac001==null)
		{
			alert("必须选择一个人员");
			return false;
		}

		getAb10Info(aac001,getAb10InfoSuccess,null);
	}
	//显示应缴明细
	function getAb10InfoSuccess(response){
		document.all.month.value = response.data.month;
		document.all.ybjje1.value = response.data.ybjje1;
		document.all.ytje1.value = response.data.ytje1;
		document.all.ybjje2.value = response.data.ybjje2;
		document.all.ytje2.value = response.data.ytje2;
		var ab10Store = Ext.getCmp("ab10").store;
		var ab10Data=new Array(response.data.ab10List.length);
		for(var i=0; i<response.data.itemList.length; i++){
			ab10Data[i]=new Ext.data.Record({});
			ab10Data[i].data.check = true;
			ab10Data[i].data.aae002 = response.data.itemList[i].aae002;
			ab10Data[i].data.aae140 = response.data.itemList[i].aae140;
			ab10Data[i].data.aae020 = response.data.itemList[i].aae020;
			ab10Data[i].data.aae022 = response.data.itemList[i].aae022;
			ab10Data[i].data.aae024 = response.data.itemList[i].aae024;
			ab10Data[i].data.ezd001 = response.data.itemList[i].ezd001;
			ab10Data[i].data.aae078 = response.data.itemList[i].aae078;
			ab10Data[i].data.eaz035 = response.data.itemList[i].eaz035;
			ab10Data[i].data.eaz058 = response.data.itemList[i].eaz058;
			ab10Data[i].data.aab001 = response.data.itemList[i].aab001;
			ab10Data[i].data.aab004 = response.data.itemList[i].aab004;
			
			ab10Data[i].data.aae058 = response.data.itemList[i].aae020 + response.data.itemList[i].aae022 + response.data.itemList[i].aae024;
			
		}
		ab10Store.removeAll();
	  	ab10Store.add(ab10Data);
	  	
	  	var ac39Store = Ext.getCmp("ac39").store;
		var ac39Data=new Array(response.data.ac39List.length);
		for(var i=0; i<response.data.ac39List.length; i++){
			ac39Data[i]=new Ext.data.Record({});
			ac39Data[i].data.aic002 = response.data.ac39List[i].aic002;
			ac39Data[i].data.aic010 = response.data.ac39List[i].aic010;
			ac39Data[i].data.aic003 = response.data.ac39List[i].aic003;
			ac39Data[i].data.aic011 = response.data.ac39List[i].aic011;
			ac39Data[i].data.aic004 = response.data.ac39List[i].aic004;
			ac39Data[i].data.aic012 = response.data.ac39List[i].aic012;

		}
		ac39Store.removeAll();
	  	ac39Store.add(ac39Data);
	}
	
	///根据征收方式获取缴费方式
	function getEaa035()
	{
		var aab033 = document.all.aab033.value;
		var eaa035 = null;
		if(aab033=='2'||aab033=='6'||aab033=='7'){
			odin.setSelectValue('eaa035','1');
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaa035','2');
			odin.setSelectValue('eaz133',"2");
		}
	}

	function clear()
	{
		odin.reset();
	}
	function doRemoveAll(){
	odin.doFilterGridCueData(Ext.getCmp('ab10'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('ab10'));
	}
	
	function compute(){
		
	}

