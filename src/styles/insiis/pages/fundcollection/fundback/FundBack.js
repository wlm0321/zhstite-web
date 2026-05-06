	
	
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInf(rs);
	}
	//////////人员搜索成功后
	function getPerInfo(response){
		var aac001=response.aac001;
		document.all.aac001.value = aac001;
		if(aac001 == null || aac001==""){
			alert('请输入人员.....');
			return false;
		}
	}
	function getOrgInf(response){
		getOrgEab014();
	}
	function getOrgFail(response)
	{
		odin.showErrorMessage(response);
		document.all.aaz001.value='';
		document.all.aab001.value='';
		document.all.aab004.value='';
	}
	function getOrgEab014(){
		var aaz001=document.all.aaz001.value;
		var aac001=document.all.aac001.value;
		getInsureType(aaz001,aac001,getInsureTypeSucess,null);
		//getEab014(aaz001,getEab014Success,null);
	}
	function getInsureTypeSucess(response)
	{
		odin.reSetSelectData('aae140',response.data);
		if(response.data.length>0)
			odin.setSelectValue('aae140',response.data[0].key);
		else
			odin.setSelectValue('aae140','');
	}
	function getEab014Success(response){
		if(response.data='0'){
			odin.setSelectValue('eaz133',"1");
		}else{
			odin.setSelectValue('eaz133',"2");
		}
	}
	function getInsStateSuccess(response){
		var aac008 = response.data;
		odin.setSelectValue("aac008", aac008);
		if(aac008 != 1){
			alert("非正常参保状态不可退费!");
		}
	}
	//获取应缴明细查询条件信息
	function getAc43(){
		var aac001 = document.all.aac001.value;
		if(aac001==''||aac001==null)
		{
			alert("必须选择一个人员");
			return false;
		}
		var aae041 = document.all.aae041.value;
		var aae042 = document.all.aae042.value;
		var ezd001 = document.all.ezd001.value;
		var aaz001 = document.all.aaz001.value;
		var aae140 = document.all.aae140.value;
		if(aaz001==''||aaz001==null)
			aaz001=0;
		if(aae041 == null || aae041 == ""){
			aae041 = "0";	//如果开始时间为空，则设为0
		}
		if(aae042 == null || aae042 == ""){
			aae042 = "999999";	//如果结束时间为空，则设为最大值999999
		}
		/*
		if(aaz001 == null || aaz001 == ""){
			alert("单位名称不能为空！");
		}
//		else if(aab033 == null || aab033 == ""){
//			alert("征收方式不能为空！");
//		}
		else
		* */
		getAc43Info(aac001,aae041,aae042,ezd001,aaz001,aae140,getAc43InfoSuccess,null);
	}
	//显示应缴明细
	function getAc43InfoSuccess(response){
		var ac43Store = Ext.getCmp("ac43").store;
		//alert(response.data.ac43Lst.length);
		var aab001=document.all.aab001.value;
		var aab004=document.all.aab004.value;
		var ac43Data=new Array(response.data.ac43Lst.length);
		for(var i=0; i<response.data.ac43Lst.length; i++){
			ac43Data[i]=new Ext.data.Record({});
			ac43Data[i].data.check = false;
			ac43Data[i].data.year = response.data.ac43Lst[i].year;
			ac43Data[i].data.aab001 = aab001;
			ac43Data[i].data.aab004 = aab004;
			ac43Data[i].data.aaz223=response.data.ac43Lst[i].aaz223;
			ac43Data[i].data.eaz058=response.data.ac43Lst[i].eaz058;
			ac43Data[i].data.eaz035=response.data.ac43Lst[i].eaz035;
			ac43Data[i].data.aaa027=response.data.ac43Lst[i].aaa027;
			ac43Data[i].data.aab001=response.data.ac43Lst[i].aab001;
			ac43Data[i].data.aab004=response.data.ac43Lst[i].aab004;
			ac43Data[i].data.aae002=response.data.ac43Lst[i].aae002;
			ac43Data[i].data.aae003=response.data.ac43Lst[i].aae003;
			ac43Data[i].data.aaa115=response.data.ac43Lst[i].aaa115;
			ac43Data[i].data.aab033=response.data.ac43Lst[i].aab033;
			ac43Data[i].data.aac001=response.data.ac43Lst[i].aac001;
			ac43Data[i].data.aaz001=response.data.ac43Lst[i].aaz001;
			ac43Data[i].data.aae140=response.data.ac43Lst[i].aae140;
			ac43Data[i].data.eac002=response.data.ac43Lst[i].eac002;
			ac43Data[i].data.eac003=response.data.ac43Lst[i].eac003;
			ac43Data[i].data.aic020=response.data.ac43Lst[i].aic020;
			ac43Data[i].data.aae020=response.data.ac43Lst[i].aae020;
			ac43Data[i].data.aae021=response.data.ac43Lst[i].aae021;
			ac43Data[i].data.aae022=response.data.ac43Lst[i].aae022;
			ac43Data[i].data.aae023=response.data.ac43Lst[i].aae023;
			ac43Data[i].data.aae024=response.data.ac43Lst[i].aae024;
			ac43Data[i].data.aae025=response.data.ac43Lst[i].aae025;
			ac43Data[i].data.aae026=response.data.ac43Lst[i].aae026;
			ac43Data[i].data.aae027=response.data.ac43Lst[i].aae027;
			ac43Data[i].data.aae028=response.data.ac43Lst[i].aae028;
			ac43Data[i].data.aae029=response.data.ac43Lst[i].aae029;
			ac43Data[i].data.aae058=response.data.ac43Lst[i].aae058;
			ac43Data[i].data.eac066=response.data.ac43Lst[i].eac066;
			ac43Data[i].data.aac013=response.data.ac43Lst[i].aac013;
			ac43Data[i].data.aaz157=response.data.ac43Lst[i].aaz157;
			ac43Data[i].data.aaz159=response.data.ac43Lst[i].aaz159;
			ac43Data[i].data.aaz289=response.data.ac43Lst[i].aaz289;
			ac43Data[i].data.aae017=response.data.ac43Lst[i].aae017;
			ac43Data[i].data.ezd001=response.data.ac43Lst[i].ezd001;
			ac43Data[i].data.aae300=response.data.ac43Lst[i].aae300;
			ac43Data[i].data.aaz308=response.data.ac43Lst[i].aaz308;
			ac43Data[i].data.aae078=response.data.ac43Lst[i].aae078;
			ac43Data[i].data.aae079=response.data.ac43Lst[i].aae079;
		}
		ac43Store.removeAll();
	  	ac43Store.add(ac43Data);
	}
	
	function isSelectedOrNot()
	{
		var ac43Data=Ext.getCmp('ac43').store.data;
		var k=0;
		for(var i=0;i<ac43Data.length;i++)
		{
			if(ac43Data.itemAt(i).get('check')==true)
				k++;
		}
		if(k==0)
			return false;
		else 
			return true;
	}
	//保存
	function save(){
		/*
		var ac43data = Ext.getCmp("ac43").store.data;
		var aab033 = document.all.aab033.value;
		var eae048 = document.all.eae048.value;
		if(eae048 != "0" && aab033 != "3"){
			alert("退还现金时征收方式请选择为经办机构自收！");
			return false;
		}
		for(var i = 0; i < ac43data.length; i++){
			if(ac43data.itemAt(i).get('check') == true){
				if(ac43data.itemAt(i).get('aae078') == "0" && eae048 != "0"){
					alert("未到账不能退还现金!");
					return false;
				}
				if(ac43data.itemAt(i).get('aae140') != "10" && ac43data.itemAt(i).get('aae140') != "11" && eae048 == "2"){
					alert("只有养老才能退还部分现金!");
					return false;
				}
				if(eae048 == '1' && ac43data.itemAt(i).get('aae140') != "10" && ac43data.itemAt(i).get('aae140') != "11"
					&& ac43data.itemAt(i).get('aae140') != "20" && ac43data.itemAt(i).get('aae140') != "21"){
					alert("不是养老或医保不允许退还现金！");
					return false;
				}
			}
		}
		* */
		if(isSelectedOrNot()==true)
		{
			doRemoveAll();//过滤不选择的
			odin.getGridJsonData("ac43");
			odin.submit(document.FundBackForm,saveSuccess, null);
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
	var sno=null;		
	function saveSuccess(rm){
		sno=rm.data;
		alert("退费成功");
		odin.reset();
		/*
		var aab033=document.all.aab033.value;
		if(aab033=='3'){
			odin.confirm("退费成功，,是否打印凭证",doOtherSucc,"提示");
		}
		else
			odin.alert('退费成功');
		/*var eae048 = document.all.eae048.value;
		var ac43data = Ext.getCmp("ac43").store.data;
		var flag1 = 0;
		var flag2 = 0;
		for(var i = 0; i < ac43data.length; i++){
			if(ac43data.itemAt(i).get('check') == true && ac43data.itemAt(i).get('aae140') == '20'){
				flag1 = '1';
				//break;
			}
			if(ac43data.itemAt(i).get('check') == true && ac43data.itemAt(i).get('aae140') < '13' ){
				flag2 = '1';
				//break;
			}
		}
		if(flag1 == '1'){
			if(confirm("是否打印医保退费单？")){
				odin.billPrint("YW01010022","","sno "+rm.data,true);
			}
		}
		if(flag2 == '1'){
			if(confirm("是否打印社保退费单？")){
				odin.billPrint("YW01039077","","sno "+rm.data,true);
			}
		}
		* */
	}
	function doOtherSucc(btn)
	{
		var aac001=document.all.aac001.value;
		if(btn=="ok"){
    		odin.billPrint("JX01010019","","aaz002 "+sno+" aac001 "+aac001,true);//养老
    		odin.billPrint("JX01010020","","aaz002 "+sno+" aac001 "+aac001,true);//养老
    		odin.billPrint("JX01010021","","aaz002 "+sno+" aac001 "+aac001,true);//养老
		}
		odin.reset();
	}
	function query(){
		getAc43();
	}
	/*
	function get_Aab033(){
		//var aaz001 = document.all.aaz001.value;
		//getAab033(aaz001, getAab033Succ, null);
	}
	
	function getAab033Succ(response){
		if(response.data = "2"){
			odin.reSetSelectData('aab033',[{key:'2',value:'税务征收(全部社保发送)'},{key:'3',value:'经办机构自收'}]);
		}
		else{
			odin.reSetSelectData('aab033',[{key:'4',value:'税务征收(只发个人部分)'},{key:'3',value:'经办机构自收'}]);
		}
	}
	* */
	///////////检验开始年月////////////
	function checkAae041()
	{
		var aae041=document.all.aae041.value;
		if(aae041!=""&&aae041!=null){
			 if(aae041.length<6){
	          alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	          document.all.aae041.value="";
			  document.all.aae041.focus();
	          return false;
			 }
			 if(aae041.indexOf("-")>-1){
	           aae041=aae041.substr(0,4)+""+aae041.substr(5,2);
			 }
			 else
			   aae041=aae041.substr(0,4)+""+aae041.substr(4,2);
	     document.all.aae041.value = aae041;
		}
		checkAae042();
	}
	///////////检验结束年月////////////
	function checkAae042()
	{
		var aae041=document.all.aae041.value;
		if(aae041==""||aae041==null){
			alert("先输入开始年月");
			document.all.aae041.focus();
			return false;
		}
		var aae042=document.all.aae042.value;
		if(aae042!=""&&aae042!=null){
			if(aae042.length<6){
	            alert("开始年月格式不对，手动输时正确的格式为『198410』！");
	            document.all.aae042.value="";
				document.all.aae042.focus();
	            return false;
			 }
			if(aae042.indexOf("-")>-1){
	           aae042=aae042.substr(0,4)+""+aae042.substr(5,2);
			 }
			else
			   aae042=aae042.substr(0,4)+""+aae042.substr(4,2);
			if((aae041-aae042>0)==true)
			{
				alert("结束年月不能小于开始年月");
	            document.all.aae042.value="";
				document.all.aae042.focus();
				return false;
			}
	     document.all.aae042.value=aae042;
		}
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
	/*
	function setEae048(){
		var aab033 = document.all.aab033.value;
		if(aab033 == "3"){
			odin.setSelectValue('eae048','1');
		}
		else{
			odin.setSelectValue('eae048','0');
		}
	}
	*/
	
	function clear()
	{
		odin.reset();
	}
	function doRemoveAll(){
	odin.doFilterGridCueData(Ext.getCmp('ac43'),doFilterCheck);	
	}
	
	function doFilterCheck(record,id){
		var check = record.get('check');
    	return check;
	}
	
	function doAddAll(){
		odin.doClearFilter(Ext.getCmp('ac43'));
	}
	

