	///////////获取单位信息///////////////
	function getOrgInfo(){
	  var aaz001=document.all.aaz001.value;
	  if(aaz001!="")
	  	findOrgInfo(aaz001,getOrgInfoSuccess,failfun);
	}
	function  getOrgInfoSuccess(response){
		document.all.aab030.value=response.data.aab030;  //税号
		document.all.aae006.value=response.data.aae006;  //单位地址
		if(response.data.aab020!=null&&response.data.aab020!='')//经济类型
		{
			var f2="aaa102 = '"+response.data.aab020+"'";
		    odin.loadDataForSelectStore('aab020','AAB020',null,f2,true);
		    odin.setSelectValue("aab020",response.data.aab020);
		}
	    odin.reSetSelectData('aab020','');
		if(response.data.aab023!=null&&response.data.aab023!='')//主管部门
		{
			var f4="aaa102 = '"+response.data.aab023+"'";
		    odin.loadDataForSelectStore('aab023','AAB023',null,f4,true);
		    odin.setSelectValue("aab023",response.data.aab023);
		}
	    odin.reSetSelectData('aab023','');
		if(response.data.aab022!=null&&response.data.aab022!='')//所属行业
		{
			var f5="aaa102 = '"+response.data.aab022+"'";
		    odin.loadDataForSelectStore('aab022','AAB022',null,f5,true);
		    odin.setSelectValue("aab022",response.data.aab022);
		}
	    odin.reSetSelectData('aab022','');
		if(response.data.aab021!=null&&response.data.aab021!='')//隶属关系
		{
			var f6="aaa102 = '"+response.data.aab021+"'";
		    odin.loadDataForSelectStore('aab021','AAB021',null,f6,true);
		    odin.setSelectValue("aab021",response.data.aab021);
		}
	    odin.reSetSelectData('aab021','');
		if(response.data.aab019!=null&&response.data.aab019!='')//单位类型
		{
			var f1="aaa102 = '"+response.data.aab019+"'";
			odin.loadDataForSelectStore('aab019','AAB019',null,f1,true);
		    odin.setSelectValue("aab019",response.data.aab019);
		}
		odin.reSetSelectData('aab019','');
		document.all.aab003.value=response.data.aab003;//组织机构代码
		document.all.aaz001.value=response.data.aaz001;//组织ID
		var aaz001=document.all.aaz001.value;
		/*
		var ODA_TRANSMIT_OBJECT = {};
  		ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
		odin.loadPageGridWithQueryParams("ab02",{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)});	
		* */ 
		getAb02Info(aaz001,getAb02InfoSuccess,null);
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
		
	    odin.ext.getCmp('ab02').stopEditing();
	    odin.getGridJsonData("ab02"); 
	    checkOrgPerson();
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
	function saveSuccess(){
	   alert("保存成功");
	   odin.reset();
	}
	function failfun(response){
		odin.showErrorMessage(response);
		odin.reset();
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

