//ODA Generated JavaScript Stub for BenefitOnlinePayAgainVS.java.getCheckPerson
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCheckPersonStub.js"></script>
function getCheckPerson(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitonlinepayagain/GetCheckPersonAction.do?method=getCheckPerson',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

