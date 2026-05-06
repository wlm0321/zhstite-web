	
	var aaz001;
	function getOrgInfo(response){
		aaz001=response.data.aaz001;
		if(aaz001!=""){
	    	checkOrgArrearsOrNot(aaz001,checkSucc,null);
		}
	}
	function getOrgInf(response){
		var rs=OrgIntelligentSearch();
		var gridStore = Ext.getCmp('grid').store;
		gridStore.removeAll();
	    if(rs == null || rs.data.aaz001 == null || rs.data.aaz001 == ""){
	     	alert("无此单位");
	    }
	    else{
	    	var aaz001 = rs.data.aaz001;
	    	checkOrgArrearsOrNot(aaz001,checkSucc,null);
	    }
	}
	function checkSucc(response)
	{
		var flag = document.all.flag.value;
		if((response.data=='0'&&flag=='2')||(response.data==null&&flag=='2'))
		{
			alert("该单位存在欠费，不能恢复医疗待遇");
			clear();
			return false;
		}
		getAllPerson(aaz001,querySucc, null);
	}
	function querySucc(response){
		var gridStore = Ext.getCmp('grid').store;
		var gridData = new Array(response.data.length);
		for(var i = 0; i < response.data.length; i++){
			gridData[i] = new Ext.data.Record({});
			gridData[i].data.aaz157 = response.data[i].aaz157;
			gridData[i].data.aaz159 = response.data[i].aaz159;
			gridData[i].data.aac001 = response.data[i].aac001;
			gridData[i].data.eac001 = response.data[i].eac001;
			gridData[i].data.aac003 = response.data[i].aac003;
			gridData[i].data.aae140 = response.data[i].aae140;
			gridData[i].data.aae030 = response.data[i].aae030;
			gridData[i].data.eac066 = response.data[i].eac066;
			gridData[i].data.aac031 = response.data[i].aac031;
		}
		gridStore.removeAll();
	  	gridStore.add(gridData);
	}
	function save()
	{
		odin.getGridJsonData("grid");
		odin.submit(MedicalPauseRestoreForm, saveSucc, null);
	}
	function saveSucc()
	{
		alert("保存成功");
		odin.reset();
	}
	function clear()
	{
		odin.reset();
	}
	function checkEaz027()
	{
    	var eaz027=document.all.eaz027.value;
		eaz027=eaz027.replace(/\s|\-/g, "");//去掉所有空格及“-”
    	var date=SysParam.opym.toString();
        if(eaz027!=""&&eaz027!=null){
	       if(eaz027.length<6){
	          alert("执行时间格式过短，手动输时正确的格式为『198410』！");
	          document.all.eaz027.value=date.substr(0,4)+"-"+date.substr(4,2);
	          return false;
	       }
	       /*
	       if((eaz027-dateValue<0)==true){
	          alert("执行时间不能小于业务年月！");
	          document.all.eaz027.value=date.substr(0,4)+"-"+date.substr(4,2);
	          return;
	       }
	       * */
       }
       document.all.eaz027.value=eaz027.substr(0,4)+"-"+eaz027.substr(4,2);
    }
	
	
	
	

