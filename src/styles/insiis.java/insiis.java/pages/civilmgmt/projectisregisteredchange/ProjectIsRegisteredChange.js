	///////////获取单位信息///////////////
		///////////获取单位信息///////////////
	function getOrgInf(){
	 var aab001=document.all.aab001.value;
	//var flag=document.all.flag.value;
	//document.all.aab001.value=aab001;
	//aaz001=response.data.aaz001;
	if(aab001!=""){
         getAllOrginfo(aab001,getOrgInfoSuccess,getOrgInfoFail);
	}
	}
	
	function  getOrgInfoSuccess(response){
		document.all.aab001.value=response.data.aab001;  //税号
		document.all.aab004.value=response.data.aab004;  //单位地址
		document.all.aab004_1.value=response.data.aab004;
		document.all.aab007.value=response.data.aab007;
		document.all.aae005.value=response.data.aae005;
		document.all.aab005.value=response.data.aab005;
		document.all.eae278.value=response.data.eae278;
		document.all.aab034.value=response.data.aab034;
		document.all.aae006.value=response.data.aae006;
		document.all.eae285.value=response.data.eae285;
		document.all.eae286.value=response.data.eae286;
		//document.all.eae286b.value=response.data.eae286b;
		document.all.eae287.value=response.data.eae287;
		document.all.aaz001.value=response.data.aaz001;
		document.all.aae011.value=response.data.aae011;
		document.all.aae007.value=response.data.aae007;
		document.all.aae058.value=response.data.aae058;
		document.all.aae009.value=response.data.aae009;
		//document.all.eaz049.value=response.data.eaz049;
		document.all.aae010.value=response.data.aae010;
		document.all.aae004.value=response.data.aae004;
		
		document.all.aae045.value=response.data.aae045;
		document.all.aae046.value=response.data.aae046;
		odin.setSelectValue("aab033",response.data.aab033);
		odin.setSelectValue("aae008",response.data.aae008);
		
	}
	function  getOrgInfoFail(response){
		alert("获取信息失败！");
	}
	
	
	function saveSuccess(){
	   alert("修改成功");
	   odin.reset();
	}
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	 
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	function orgSearch(){
    	var rs=OrgIntelligentSearch();
   		getOrgInf(rs);
	}
	
	function getAb02InfoSuccess(response){
	     	var ab02Store=Ext.getCmp("ab02").store;
	  		var ab02Data=new Array(response.data.length);
	  		var aaz001=document.all.aaz001.value; 
	  		for(var i=0;i<response.data.length;i++){
	  			ab02Data[i]=new Ext.data.Record({});
	  			ab02Data[i].data.aaz308=response.data[i].aaz308;
	  			ab02Data[i].data.aaz040=response.data[i].aaz040;
	  			ab02Data[i].data.aaa027=response.data[i].aaa027;
	  			ab02Data[i].data.eaz132=response.data[i].eaz132;
	  			ab02Data[i].data.aaz001=aaz001;
	  			ab02Data[i].data.aae140=response.data[i].aae140;
	  			ab02Data[i].data.aab033=response.data[i].aab033;
	  			ab02Data[i].data.aab050=response.data[i].aab050;
	  			ab02Data[i].data.aae030=response.data[i].aae030;
	  			ab02Data[i].data.aab051=response.data[i].aab051;
	  			ab02Data[i].data.aaz289=response.data[i].aaz289;
	  			ab02Data[i].data.ezd001=response.data[i].ezd001;
	  			ab02Data[i].data.eaa018=response.data[i].eaa018;
	  			ab02Data[i].data.eac086=response.data[i].eac086;
	  			
	  			ab02Data[i].data.aae035=document.all.aae035.value;
	  			ab02Data[i].data.aae160="单位注销";
	  		}
	  		ab02Store.removeAll();
	  		ab02Store.add(ab02Data);
	} 
	////////////保存////////////
	function save(){
		
	   odin.submit(ProjectIsRegisteredChangeForm,saveSuccess,failfun);
	}
	//校验单位是否存在正常缴费的职工或退休职工
	function checkOrgPerson(){
		var aaz001=document.all.aaz001.value;
		checkOrgPersonType(aaz001,checkOrgIns,checkOrgPersonTypeFail);
	}
	//////////////调用根据组织ID查询单位人员缴费状态回调失败///////////////////////
	function checkOrgPersonTypeFail(response){
		odin.confirm('该单位还存在正常缴费的人员，是否跳到人员批量减少？',showResult2,'提示');
	}
	showResult2 = function(btn){
		if(btn=="ok"){
	       var aab001=document.all.aab001.value;
	       odin.loadPageInTab("69be85a1c3b43a0957cc6c25a8362e10","/pages/insuredmgmt/batchterminate/OpenbatchcutinsureAction.do?aab001="+aab001+"",false,"");
		}
		else
			checkOrgIns();
	}
	////检验单位是否在保
	function checkOrgIns()
	{
		var aaz001=document.all.aaz001.value;
	    checkOrgInsType(aaz001,checkOrgInsTypeSuccess,failfun);	
	}
	////检验单位是否处于缴费状态
	function checkOrgInsTypeSuccess(response){
		var aaz001=document.all.aaz001.value;
	    checkOrgFund(aaz001,checkOrgPersonTypeSuccess,failfun);
	}
	
	
	function checkOrgPersonTypeSuccess(response){
		var flag = response.data;
		if(flag == true){
			odin.confirm('该单位还存在欠费信息，是否继续？',showResult3,'提示');
		}else{
			odin.submit(document.orgTerminateRegForm,saveSuccess,failfun);
		}
	}
	
	showResult3 = function(btn){
		if(btn=="ok"){
	       odin.submit(document.orgTerminateRegForm,saveSuccess,failfun);
		}
		
	}
	
	
	 function clear(){
		odin.reset();
	 }
	////////////检验注销时间///////////
	function checkAae035(obj)
	{
	    var date=SysParam.opym;;
		var aae035 = obj.value;
		aae035=aae035.replace(/\s|\-/g, "");//去掉所有空格及"-"
		if(aae035.length<6)
		{
	      alert("注销日期格式过短，手动输时正确的格式为『198410』！");
	      document.all.aae035.value=date.substr(0,4)+"-"+date.substr(4,2);
	      return false;
		}
		aae035=aae035.toString().substr(0,6);
		if(aae035>date)
		{
			alert("注销时间不能大于业务年月");
			document.all.aae035.value=date.substr(0,4)+"-"+date.substr(4,2);
			return false;
		}
		obj.value=aae035.substr(0,4)+"-"+aae035.substr(4,2);
	}
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	    if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!="")
		   getOrgInfo(rs);
	}
	function query(){}
	function compute(){}

