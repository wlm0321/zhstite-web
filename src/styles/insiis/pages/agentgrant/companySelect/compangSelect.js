	///////////获取单位信息///////////////
		///////////获取单位信息///////////////
	function getOrgInf(){
	 getAllInfo();
	//var flag=document.all.flag.value;
	//document.all.aab001.value=aab001;
	//aaz001=response.data.aaz001;
	
	}
	function getAllInfo(){
		 var aab001=document.all.aab001.value;
		 var aae002=document.all.aae002.value;
		 if(aab001&&aae002){
         	canChange(aab001,aae002,canChangeSuccess,canChangeFail);
         }
	}
	
	function  canChangeSuccess(response){
		var grid=Ext.getCmp("grid").store;
	var pp_list=new Array(response.data.ppData.length);
//	alert(response.data.ppData.length);
	for(var i=0;i<response.data.ppData.length;i++){
		pp_list[i]=new Ext.data.Record({});
  		pp_list[i].data.eac001=response.data.ppData[i].eac001;
  		pp_list[i].data.aac003=response.data.ppData[i].aac003;
  		pp_list[i].data.aae135=response.data.ppData[i].aae135;
  		//alert(response.data.hkc2Data[i]);
  		pp_list[i].data.eae003=response.data.ppData[i].eae003;
  		pp_list[i].data.eae007=response.data.ppData[i].eae007;
  		pp_list[i].data.eae008=response.data.ppData[i].eae008;
  		pp_list[i].data.aae116=response.data.ppData[i].aae116;
	}
	grid.removeAll();
	grid.add(pp_list);
	
	var grid1=Ext.getCmp("grid1").store;
	var mx_list=new Array(response.data.mxData.length);
//	alert(response.data.ppData.length);
	for(var i=0;i<response.data.mxData.length;i++){    
		mx_list[i]=new Ext.data.Record({});
  		mx_list[i].data.aae002=response.data.mxData[i].aae002;
  		mx_list[i].data.aaa037=response.data.mxData[i].aaa037;
  		mx_list[i].data.eae003=response.data.mxData[i].eae003;
  		//alert(response.data.hkc2Data[i]);
  		mx_list[i].data.eae014=response.data.mxData[i].eae014;
  		mx_list[i].data.eac046=response.data.mxData[i].eac046;
  		mx_list[i].data.aae008=response.data.mxData[i].aae008;
  		mx_list[i].data.aae010=response.data.mxData[i].aae010;
  		mx_list[i].data.aae019=response.data.mxData[i].aae019;
	}
	grid1.removeAll();
	grid1.add(mx_list);
		
	}
	function  canChangeFail(response){
		alert("获取信息失败！");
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

