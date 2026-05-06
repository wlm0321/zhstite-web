	
	function onSave(){
	}
	
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInfo(rs);
	}
	function getOrgInfo(rs)
	{
		var aaz001=rs.data.aaz001;
		var aab030=rs.data.aab030;
		//alert(aab030);
		document.all.sbbm.value = aab030;
	}
	function onSave(){
		odin.submit(document.SbNotifyForm,saveSuccess,null);
	}
	function saveSuccess(){
		alert("保存成功！");
		odin.reset();
	}

