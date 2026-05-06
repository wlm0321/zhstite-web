//ODA Generated JavaScript Stub for enterprisesteacheradjustwagesVS.java.getEnterprisesTeacher
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEnterprisesTeacherStub.js"></script>
function getEnterprisesTeacher(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisesteacheradjustwages/GetEnterprisesTeacherAction.do?method=getEnterprisesTeacher',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

