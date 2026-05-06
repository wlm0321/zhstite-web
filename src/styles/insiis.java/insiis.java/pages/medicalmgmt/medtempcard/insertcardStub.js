//ODA Generated JavaScript Stub for medtempcardVS.java.insertcard
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="insertcardStub.js"></script>
function insertcard(aac001,eac051,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eac051 = eac051;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/medtempcard/InsertcardAction.do?method=insertcard',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

