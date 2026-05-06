
   
    function openPersonInfoQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eac001.value=rs.eac001;
			eac001Change();
		}
	}    
	
	function eac001Change(){
		
		var eac001 = document.all.eac001.value;
		personInfoSearch(eac001,personInfoSearchSucc,personInfoSearchFail);
		
	}
   
	function personInfoSearchSucc(response){
		//人员ID
		document.all.aac001.value = response.data.aac001;
		//单位名称
		document.all.aae044s.value = response.data.aae135;
		//人员姓名
		document.all.aac003.value = response.data.aac003;
		document.all.aac003_n.value = response.data.aac003;
		//出生日期
		document.all.aac006s.value = response.data.aac006s;
		document.all.aac006.value = response.data.aac006;
		document.all.aac006_n.value = response.data.aac006s;
		//性别
		odin.setSelectValue("aac004",response.data.aac004);
		odin.setSelectValue("aac004_n",response.data.aac004);
		
		//身份证
		//document.all.aae135_n.value = response.data.aaa029;
		//地址
		document.all.aae006_n.value = response.data.aae006;
		//备注
		document.all.aae013_n.value = response.data.eac101;
		
	}
	
	function personInfoSearchFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
		odin.submit(ruralBasicArchivesAlterForm,doSuccess,doFail);
	}
	
	function doSuccess(){
  		alert("修改成功！");
  		odin.reset();
  	}
  	
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
	
		  

