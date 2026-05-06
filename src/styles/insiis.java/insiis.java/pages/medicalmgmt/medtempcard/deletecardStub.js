//ODA Generated JavaScript Stub for medtempcardVS.java.deletecard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="deletecardStub.js"></script>
function deletecard(aac001,eac051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac051 = eac051;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtempcard/DeletecardAction.do?method=deletecard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

