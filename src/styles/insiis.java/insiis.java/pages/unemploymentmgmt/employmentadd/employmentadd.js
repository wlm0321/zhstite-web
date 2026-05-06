	

function retrivePersonInfo(){
	if(!document.all.search.value){
		odin.reset();
	}
	retriveAac001(document.all.search.value,retriveEab001Succ,doFail);
}
function retriveEab001Succ(response){
	/*var aac001=response.data;
	if(aac001 != aac001_old){
		flag1 = true;
		flag2 = true;
		flag3 = true;
	}	  
	aac001_old=aac001;
	retrieveArchives(aac001,retrieveArchivesSucc,doFail);*/
	
	var aac001=response.data;
	Ext.getCmp('intelligentSearchBox').collapse();
	//intelligentSearch_clear();					
	Ext.getCmp('intelligentSearchBox').clearValue();
	intelligentSearch_collapseDetails();
	setTimeout(function(){odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
	                   {'personId':aac001},
	                   intelligentSearch_setPersonDetails,
	                   null);},200);
}

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}  
	

	
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		
		var aac001 = document.all.aac001.value;
		var aae002 = parseInt(new String(document.all.aae002.value).substr(0,4)+new String(document.all.aae002.value).substr(4,2));
 
		checkCanReg(aac001,aae002,checkCanRegSuccess,checkCanRegFail);
	}
	
	function checkCanRegSuccess(response){
		odin.setSelectValue("ejc004",response.data.ejc004);
		document.all.ejc001.value=document.all.search.value;	
		document.all.ajc090.value=odin.Ajax.formatDate(response.data.ajc090);	
		document.all.ajc151.value=response.data.ajc151;
		document.all.ajc076.value=response.data.ajc076;	
		document.all.aaz159.value=response.data.aaz159;
		document.all.aaz001.value=response.data.aaz001;
		document.all.eae007.value=response.data.eae007;
		document.all.eae008.value=response.data.eae008;
		
		document.all.ejc001.value=response.data.ejc001;
		
		
		
		
		odin.setSelectValue("ajc093",response.data.ajc093);	
	}
	
	function checkCanRegFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

	function save(){
			if(document.all.aac001.value ==null || document.all.aac001.value ==''){
				odin.alert("请先点击查找人员信息！");
				return;
			}	
			//去杠		
		document.all.aae002.value=parseInt(new String(document.all.aae002.value).substr(0,4)+new String(document.all.aae002.value).substr(5,2));

	    odin.submit(document.employmentAddForm,doSuccess,checkCanRegFail);
	
	}
	
  function doSuccess(response){
  	
        alert("保存成功");
		odin.reset();

    }
    function dother(){
    	odin.reset();
    }
    
  function doChangeDate(obj){
		var date=obj.value;
		
		if(date!=null && date!=""){
			date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
			obj.value=date.substr(0,4)+"-"+date.substr(4,2);
			
		}

    }
	

