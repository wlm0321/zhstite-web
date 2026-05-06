	
	//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
	    var rs=OrgIntelligentSearch();
	   	getOrgInf(rs);
	}
	function getOrgInf(response){
		var aaz001=response.data.aaz001;
		var aab001=response.data.aab001;
		if(aab001!=""){
			document.all.aaz001_.value=aaz001;
         	getAab030(aab001,getAab030Success,null);//单位银行账户信息
		}
	}
	function getAab030Success(response)
	{
		document.all.aab030.value=response.data;
	}
  	////////////////////////////////////////
  	function submit()
  	{
  		odin.submit(document.findOrgInfoRtnForm,findOrgInfoRtnFormSuccess,null); 
  	}
  	function findOrgInfoRtnFormSuccess(response)
  	{
  		alert('很好');
  	}
	function clear()
	{
		odin.reset();
	}

