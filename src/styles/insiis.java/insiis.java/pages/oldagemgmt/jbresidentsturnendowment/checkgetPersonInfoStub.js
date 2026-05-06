//ODA Generated JavaScript Stub for JBresidentsTurnEndowmentVS.java.checkgetPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkgetPersonInfoStub.js"></script>
function checkgetPersonInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/jbresidentsturnendowment/CheckgetPersonInfoAction.do?method=checkgetPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

