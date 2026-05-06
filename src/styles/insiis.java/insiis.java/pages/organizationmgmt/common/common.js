/**
 * 单位公共模块
 * @author 周兆巍
 * <script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
 */

    //////////////////////调用智能获取单位信息的接口/////////////////////////////////
    var searchText;
    function OrgIntelligentSearch(){
    	searchText=document.all.aab001.value;
    	var response=checkTheInfoNumberIsOne(searchText,null,null);
    	var rs=checkTheInfoNumberIsOneSuccess(response);
    	return rs;
    	
    }
    ////////////////////智能获取单位信息////////////////////
    function intelligentSearch(searchText){
		if(searchText!=""){	    
			 odin.loadPageGridWithQueryParams("queryList",{searchText:searchText});	 
		}	  	
  	}
  	/////////////////////校验是否需要分页///////////////////////////
    function checkTheInfoNumberIsOne(searchText,succfun,failfun){
	    var ODA_TRANSMIT_OBJECT = {};
	    ODA_TRANSMIT_OBJECT.searchText = searchText;
	    var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/CheckTheInfoNumberIsOneAction.do?method=checkTheInfoNumberIsOne',
		  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);
		return odin.ext.decode(req.responseText).data;
	}
  	/////////////////////根据税号获取单位信息////////////////////////
  	function getOrgInfoByAab030(aab030,succfun,failfun){
        var ODA_TRANSMIT_OBJECT = {};
        ODA_TRANSMIT_OBJECT.aab030 = aab030;
        var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByAab030Action.do?method=getOrgInfoByAab030',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);			
		return odin.ext.decode(req.responseText);	  			
    }
 	/////////////////////根据单位名称获取单位信息////////////////////////
	function getOrgInfoByAab004(aab004,succfun,failfun){
		var ODA_TRANSMIT_OBJECT = {};
		ODA_TRANSMIT_OBJECT.aab004 = aab004;
		var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByAae044Action.do?method=getOrgInfoByAae044',
			  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);		
		return odin.ext.decode(req.responseText);			  			
	}
	/////////////////////根据单位编码获取单位信息////////////////////////
	function getOrgInfoByAab001(aab001,succfun,failfun){
	    var ODA_TRANSMIT_OBJECT = {};
	    ODA_TRANSMIT_OBJECT.aab001 = aab001;
	    var req=odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/organizationmgmt/common/GetOrgInfoByEab001Action.do?method=getOrgInfoByEab001',
		  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},odin.ajaxSuccessFunc,null,false);		
		return odin.ext.decode(req.responseText);
	} 
	/////////////////////校验是否分页回调成功////////////////////////
	function checkTheInfoNumberIsOneSuccess(response){
		var numFalg=response.orgIntelligentSearchPara.numFalg;
		var doFalg=response.orgIntelligentSearchPara.doFalg;
     	if(numFalg==true){
	    	if(searchText!=""){
	    	  var rs=window.showModalDialog(contextPath+"/pages/organizationmgmt/common/OrgIntelligentSearch.jsp?searchText="+encodeURIComponent(encodeURIComponent(searchText))+"",null,"scroll:no;help:no;status:no;dialogWidth:34;dialogHeight:23");
	    	  if(rs!=null){
		    	  document.all.aab004.value=rs.data.aab004;
		    	  document.all.aab001.value=rs.data.aab001;
		    	  document.all.aaz001.value=rs.data.aaz001;
	    	  }
	    	  return rs; 
	    	} 	 		
    	}else{
    		if(doFalg=='aab001'){
    			var rs=getOrgInfoByAab001(searchText,null,null);
    			successFun(rs);
    			return rs;
    		}
    		if(doFalg=='aab030'){
    			var rs=getOrgInfoByAab030(searchText,null,null); 
    			successFun(rs);
    			return rs;	
    		}
    		if(doFalg=='aab004'){
    			var rs=getOrgInfoByAab004(searchText,null,null);
    			successFun(rs);
    			return rs;			
    		}
    	}
	}
	/////////////////////回调成功////////////////////////
	function successFun(response){
    	document.all.aab004.value=response.data.aab004;
    	document.all.aab001.value=response.data.aab001;
    	document.all.aaz001.value=response.data.aaz001;	
	}
	/////////////////////回调失败////////////////////////	
	function failFun(response){
		odin.showErrorMessage(response);
	}	

