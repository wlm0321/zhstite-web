	
	var aaz002=null;
//	function orgSearch(){
//	    var rs=OrgIntelligentSearch();
//	   	getOrgInf(rs);
//	}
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
//	function getOrgInf(response){
//		getOrgEab014();
//	}
	function getOrgFail(response)
	{
		odin.showErrorMessage(response);
		document.all.aaz001.value='';
		document.all.aab001.value='';
		document.all.aab004.value='';
	}
//	function getOrgEab014(){
//		var aaz001=document.all.aaz001.value;
//		var aac001=document.all.aac001.value;
//		getInsureType(aaz001,aac001,getInsureTypeSucess,null);
//		//getEab014(aaz001,getEab014Success,null);
//	}
//	function getInsureTypeSucess(response)
//	{
//		odin.reSetSelectData('aae140',response.data);
//		if(response.data.length>0)
//			odin.setSelectValue('aae140',response.data[0].key);
//		else
//			odin.setSelectValue('aae140','');
//	}
//	function getEab014Success(response){
//		if(response.data='0'){
//			odin.setSelectValue('eaz133',"1");
//		}else{
//			odin.setSelectValue('eaz133',"2");
//		}
//	}
	function getInsStateSuccess(response){
		var aac008 = response.data;
		odin.setSelectValue("aac008", aac008);
		if(aac008 != 1){
			alert("非正常参保状态不可退费!");
		}
	}
	
	function getAc43Information(grid,rowIndex,e){
//		alert("getAc43Information");
	 	var record = grid.store.data.itemAt(rowIndex);
	    var eaz035 = record.data.eaz035;
//	    alert("eaz035 "+eaz035 );
	    var rs=window.showModalDialog(contextPath+"/pages/fundcollection/doublelowback/getAC43Infor.jsp?eaz035="+eaz035,null,"help:no;status:no;dialogWidth:45;dialogHeight:29");	
	 
	}
//	//获取应缴明细查询条件信息
//	function getAc43(){
//		var aac001 = document.all.aac001.value;
//		if(aac001==''||aac001==null)
//		{
//			alert("必须选择一个人员");
//			return false;
//		}
//		var aae041 = document.all.aae041.value;
//		var aae042 = document.all.aae042.value;
//		var ezd001 = document.all.ezd001.value;
//		var aaz001 = document.all.aaz001.value;
//		var aae140 = document.all.aae140.value;
//		if(aaz001==''||aaz001==null)
//			aaz001=0;
//		if(aae041 == null || aae041 == ""){
//			aae041 = "0";	//如果开始时间为空，则设为0
//		}
//		if(aae042 == null || aae042 == ""){
//			aae042 = "999999";	//如果结束时间为空，则设为最大值999999
//		}
//
//		getAc43Info(aac001,aae041,aae042,ezd001,aaz001,aae140,getAc43InfoSuccess,null);
//	}
//	//显示应缴明细
//	function getAc43InfoSuccess(response){
//		var ac43Store = Ext.getCmp("ac43").store;
//		//alert(response.data.ac43Lst.length);
//		var aab001=document.all.aab001.value;
//		var aab004=document.all.aab004.value;
//		var ac43Data=new Array(response.data.ac43Lst.length);
//		for(var i=0; i<response.data.ac43Lst.length; i++){
//			ac43Data[i]=new Ext.data.Record({});
//			ac43Data[i].data.check = false;
//			ac43Data[i].data.year = response.data.ac43Lst[i].year;
//			ac43Data[i].data.aab001 = aab001;
//			ac43Data[i].data.aab004 = aab004;
//			ac43Data[i].data.aaz223=response.data.ac43Lst[i].aaz223;
//			ac43Data[i].data.eaz058=response.data.ac43Lst[i].eaz058;
//			ac43Data[i].data.eaz035=response.data.ac43Lst[i].eaz035;
//			ac43Data[i].data.aaa027=response.data.ac43Lst[i].aaa027;
//			ac43Data[i].data.aab001=response.data.ac43Lst[i].aab001;
//			ac43Data[i].data.aab004=response.data.ac43Lst[i].aab004;
//			ac43Data[i].data.aae002=response.data.ac43Lst[i].aae002;
//			ac43Data[i].data.aae003=response.data.ac43Lst[i].aae003;
//			ac43Data[i].data.aaa115=response.data.ac43Lst[i].aaa115;
//			ac43Data[i].data.aab033=response.data.ac43Lst[i].aab033;
//			ac43Data[i].data.aac001=response.data.ac43Lst[i].aac001;
//			ac43Data[i].data.aaz001=response.data.ac43Lst[i].aaz001;
//			ac43Data[i].data.aae140=response.data.ac43Lst[i].aae140;
//			ac43Data[i].data.eac002=response.data.ac43Lst[i].eac002;
//			ac43Data[i].data.eac003=response.data.ac43Lst[i].eac003;
//			ac43Data[i].data.aic020=response.data.ac43Lst[i].aic020;
//			ac43Data[i].data.aae020=response.data.ac43Lst[i].aae020;
//			ac43Data[i].data.aae021=response.data.ac43Lst[i].aae021;
//			ac43Data[i].data.aae022=response.data.ac43Lst[i].aae022;
//			ac43Data[i].data.aae023=response.data.ac43Lst[i].aae023;
//			ac43Data[i].data.aae024=response.data.ac43Lst[i].aae024;
//			ac43Data[i].data.aae025=response.data.ac43Lst[i].aae025;
//			ac43Data[i].data.aae026=response.data.ac43Lst[i].aae026;
//			ac43Data[i].data.aae027=response.data.ac43Lst[i].aae027;
//			ac43Data[i].data.aae028=response.data.ac43Lst[i].aae028;
//			ac43Data[i].data.aae029=response.data.ac43Lst[i].aae029;
//			ac43Data[i].data.aae058=response.data.ac43Lst[i].aae058;
//			ac43Data[i].data.eac066=response.data.ac43Lst[i].eac066;
//			ac43Data[i].data.aac013=response.data.ac43Lst[i].aac013;
//			ac43Data[i].data.aaz157=response.data.ac43Lst[i].aaz157;
//			ac43Data[i].data.aaz159=response.data.ac43Lst[i].aaz159;
//			ac43Data[i].data.aaz289=response.data.ac43Lst[i].aaz289;
//			ac43Data[i].data.aae017=response.data.ac43Lst[i].aae017;
//			ac43Data[i].data.ezd001=response.data.ac43Lst[i].ezd001;
//			ac43Data[i].data.aae300=response.data.ac43Lst[i].aae300;
//			ac43Data[i].data.aaz308=response.data.ac43Lst[i].aaz308;
//			ac43Data[i].data.aae078=response.data.ac43Lst[i].aae078;
//			ac43Data[i].data.aae079=response.data.ac43Lst[i].aae079;
//		}
//		ac43Store.removeAll();
//	  	ac43Store.add(ac43Data);
//	}
	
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

		if(isSelectedOrNot()==true)
		{
			doRemoveAll();//过滤不选择的
			odin.getGridJsonData("ab10");
			odin.submit(document.DoubleLowBackForm,saveSuccess, null);
		}
		else
		{
			alert('请选择退费记录再保存');
			return false;
		}
	}
	function clear(){
		odin.reset();
	}
	
	function compute(){
		
	}		
	function saveSuccess(rm){
		aaz002=rm.data;
		odin.confirm("退费成功，是否打印双低补缴退费凭证",doOther,"提示");		
	}
	function doOther(btn)
    {
    	 if(btn=="ok"){
    	 	odin.billPrint("JX01010085","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010086","","aaz002 "+aaz002,true);
    	 	odin.billPrint("JX01010087","","aaz002 "+aaz002,true);
    	 }
         odin.reset();
    }
//	function doOtherSucc(btn)
//	{
//		var aac001=document.all.aac001.value;
//		if(btn=="ok"){
//    		odin.billPrint("JX01010019","","aaz002 "+sno+" aac001 "+aac001,true);//养老
//    		odin.billPrint("JX01010020","","aaz002 "+sno+" aac001 "+aac001,true);//养老
//    		odin.billPrint("JX01010021","","aaz002 "+sno+" aac001 "+aac001,true);//养老
//		}
//		odin.reset();
//	}
	function query(){
//		getAc43();
		getAb10();
	}
	
	
		//获取应缴明细查询条件信息
	function getAb10(){
//		alert("aaaaaaaaaaa");
		var aac001 = document.all.aac001.value;
		if(aac001==''||aac001==null)
		{
			alert("必须选择一个人员");
			return false;
		}
		var aae041 = null;
		var aae042 = null;
		var ezd001 = "";
		var aaz001 = null;
		var aae140 = '10';
		if(aaz001==''||aaz001==null)
			aaz001=0;
		if(aae041 == null || aae041 == ""){
			aae041 = "0";	//如果开始时间为空，则设为0
		}
		if(aae042 == null || aae042 == ""){
			aae042 = "999999";	//如果结束时间为空，则设为最大值999999
		}
//alert("bbbbbbbbbbbb");
		getAb10Info(aac001,aae041,aae042,ezd001,aaz001,aae140,getAb10InfoSuccess,null);
	}
	//显示应缴明细
	function getAb10InfoSuccess(response){
//		alert("ccccccccccc");
		var ab10Store = Ext.getCmp("ab10").store;
		//alert(response.data.ac43Lst.length);
//		var aab001=document.all.aab001.value;
//		var aab004=document.all.aab004.value;
		var ab10Data=new Array(response.data.ab10List.length);
//		alert(response.data.ab10List.length);
		for(var i=0; i<response.data.itemList.length; i++){
//			alert("ddddddddddddd");
			ab10Data[i]=new Ext.data.Record({});
			ab10Data[i].data.check = false;
//			ab10Data[i].data.year = response.data.ab10Data[i].year;
//			ab10Data[i].data.aab001 = aab001;
//			ab10Data[i].data.aab004 = aab004;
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
	}
	
	///////////检验开始年月////////////
//	function checkAae041()
//	{
//		var aae041=document.all.aae041.value;
//		if(aae041!=""&&aae041!=null){
//			 if(aae041.length<6){
//	          alert("开始年月格式不对，手动输时正确的格式为『198410』！");
//	          document.all.aae041.value="";
//			  document.all.aae041.focus();
//	          return false;
//			 }
//			 if(aae041.indexOf("-")>-1){
//	           aae041=aae041.substr(0,4)+""+aae041.substr(5,2);
//			 }
//			 else
//			   aae041=aae041.substr(0,4)+""+aae041.substr(4,2);
//	     document.all.aae041.value = aae041;
//		}
//		checkAae042();
//	}
	///////////检验结束年月////////////
//	function checkAae042()
//	{
//		var aae041=document.all.aae041.value;
//		if(aae041==""||aae041==null){
//			alert("先输入开始年月");
//			document.all.aae041.focus();
//			return false;
//		}
//		var aae042=document.all.aae042.value;
//		if(aae042!=""&&aae042!=null){
//			if(aae042.length<6){
//	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
//	            document.all.aae042.value="";
//				document.all.aae042.focus();
//	            return false;
//			 }
//			if(aae042.indexOf("-")>-1){
//	           aae042=aae042.substr(0,4)+""+aae042.substr(5,2);
//			 }
//			else
//			   aae042=aae042.substr(0,4)+""+aae042.substr(4,2);
//			if((aae041-aae042>0)==true)
//			{
//				alert("结束年月不能小于开始年月");
//	            document.all.aae042.value="";
//				document.all.aae042.focus();
//				return false;
//			}
//	     document.all.aae042.value=aae042;
//		}
//	}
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
	

