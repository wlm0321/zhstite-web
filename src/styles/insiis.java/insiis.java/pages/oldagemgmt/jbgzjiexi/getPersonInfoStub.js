//ODA Generated JavaScript Stub for JBgzjiexiVS.java.getPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoStub.js"></script>
function getPersonInfo(aac001,aaz001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbgzjiexi/GetPersonInfoAction.do?method=getPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

