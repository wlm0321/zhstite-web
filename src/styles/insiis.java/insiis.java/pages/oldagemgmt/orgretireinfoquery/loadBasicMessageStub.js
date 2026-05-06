//ODA Generated JavaScript Stub for OrgRetireInfoQueryVS.java.loadBasicMessage
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadBasicMessageStub.js"></script>
function loadBasicMessage(aaz001,eae003,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/orgretireinfoquery/LoadBasicMessageAction.do?method=loadBasicMessage',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

